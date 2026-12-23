package com.sinch.sdk.domains.voice.api.v2;

import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.domains.voice.models.v2.SessionState;
import com.sinch.sdk.domains.voice.models.v2.batches.request.StartBatchQueryParameters;
import com.sinch.sdk.domains.voice.models.v2.batches.request.StartBatchRequest;
import com.sinch.sdk.domains.voice.models.v2.batches.response.BatchDetails;
import com.sinch.sdk.domains.voice.models.v2.batches.response.BatchStopResponse;
import com.sinch.sdk.domains.voice.models.v2.batches.response.BatchSummary;
import com.sinch.sdk.domains.voice.models.v2.batches.response.StartBatchResponse;

/** Batches Service */
public interface BatchesService {

  /**
   * Create and initiate a batch of outbound call sessions, associated to the project's default
   * service
   *
   * <p>One call session is queued for each entry in {@link StartBatchRequest#getParameters()}.
   *
   * @param startBatchRequest The batch of call sessions to start (required)
   * @return StartBatchResponse
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  StartBatchResponse start(StartBatchRequest startBatchRequest) throws ApiException;

  /**
   * Create and initiate a batch of outbound call sessions
   *
   * <p>Create a batch of outbound call sessions associated to the project's default service or to
   * the service specified by {@link StartBatchQueryParameters#getServiceId()}.
   *
   * <p>The request contains a single set of SVAML commands describing the call flow, together with
   * one {@link StartBatchRequest#getParameters() parameters} entry per call session to queue.
   * Placeholders in the commands (prefixed with <code>@</code>) are substituted with the values of
   * the matching entry, so each session can be personalized without changing the command structure.
   *
   * <p>Each parameter set is applied to the commands and the resulting commands are validated. If
   * no parameter set produces valid commands, the request is rejected with <code>400</code>.
   * Otherwise the batch is accepted and only the sessions with valid commands are queued. Each
   * parameter set that produced invalid commands (for example a placeholder that resolves to an
   * invalid phone number) is recorded as a session in the {@link SessionState#FAILED} state, with
   * its parameters and no calls. <code>FAILED</code> sessions are counted in {@link
   * BatchSummary#getFailed()} and listed in the batch details.
   *
   * <p>Queued sessions are initiated asynchronously, paced according to {@link
   * StartBatchRequest#getBatchOptions()}. A successful response means the batch was accepted and
   * its sessions are queued, not that any call was placed: follow its progress with {@link #get}
   * and {@link #getDetails}. The IDs of the individual call sessions are not part of the response:
   * retrieve them with {@link #getDetails}.
   *
   * @param queryParameter (optional)
   * @param startBatchRequest The batch of call sessions to start (required)
   * @return StartBatchResponse
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  StartBatchResponse start(
      StartBatchQueryParameters queryParameter, StartBatchRequest startBatchRequest)
      throws ApiException;

  /**
   * Get a batch summary
   *
   * <p>Retrieve a summary of a batch: how many of its call sessions are queued, in progress,
   * completed, expired and failed. For the state of each session, use {@link #getDetails}.
   *
   * @param batchId The ID of the batch, as returned by {@link #start} (required)
   * @return BatchSummary
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  BatchSummary get(String batchId) throws ApiException;

  /**
   * Get batch details
   *
   * <p>Retrieve per-session details for a batch, including the current state of each call session
   * in the batch and the parameters used to initiate it.
   *
   * <p>Use this operation when individual session-level visibility is needed (for example, to
   * inspect which sessions are <code>QUEUED</code>, <code>IN_PROGRESS</code>, <code>COMPLETED
   * </code>, <code>EXPIRED</code> or <code>FAILED</code>). Every session in the batch is returned,
   * including <code>EXPIRED</code> sessions, which were never initiated because the batch TTL
   * elapsed or the batch was stopped, and <code>FAILED</code> sessions, whose parameter set
   * produced invalid commands.
   *
   * @param batchId The ID of the batch, as returned by {@link #start} (required)
   * @return BatchDetails
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  BatchDetails getDetails(String batchId) throws ApiException;

  /**
   * Stop processing a batch of call sessions
   *
   * <p>Despite its name, the batch isn't deleted: its summary and details stay available.
   *
   * <p>Sessions that are still queued are never initiated. They become <code>EXPIRED</code> and are
   * counted in the summary's <code>expired</code> count, the same way as sessions that reach the
   * batch TTL. The summary has no separate flag for a stopped batch. Calls that are already in
   * progress aren't affected and continue until they end.
   *
   * @param batchId The ID of the batch, as returned by {@link #start} (required)
   * @return BatchStopResponse
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  BatchStopResponse stop(String batchId) throws ApiException;
}
