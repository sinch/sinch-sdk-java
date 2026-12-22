package com.sinch.sdk.domains.voice.api.v2;

import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.response.ListCallLogsResponse;

/**
 * Call Logs Service
 *
 * @since 2.6
 */
public interface CallLogsService {

  /**
   * List call logs by call ID
   *
   * <p>Retrieve the log entries recorded for a call, oldest first. Besides the entries of the call
   * itself, the list includes the entries of the API request that created the call (<code>
   * CALLOUT_API_REQUEST</code>, <code>CALLOUT_API_RESPONSE</code>) and, for a call created from a
   * batch, the batch entries (<code>BATCH_CALLOUT_*</code>).
   *
   * <p>Entries are written asynchronously, so a call that has just ended may not have all of its
   * entries yet. A call with no recorded logs returns an empty <code>logs</code> list.
   *
   * @param callId The ID of the call (required)
   * @return ListCallLogsResponse
   * @throws ApiException if fails to make API call
   * @since 2.6
   */
  ListCallLogsResponse list(String callId) throws ApiException;
}
