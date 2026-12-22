package com.sinch.sdk.domains.voice.api.v2;

import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.domains.voice.models.v2.svaml.request.DescribeSvamlRequest;
import com.sinch.sdk.domains.voice.models.v2.svaml.request.ValidateSvamlBatchRequest;
import com.sinch.sdk.domains.voice.models.v2.svaml.request.ValidateSvamlRequest;
import com.sinch.sdk.domains.voice.models.v2.svaml.response.SvamlDescriptionResponse;
import com.sinch.sdk.domains.voice.models.v2.svaml.response.ValidateSvamlResponse;

/** Svaml Service */
public interface SvamlService {

  /**
   * Describe the call flow from the SVAML payload
   *
   * <p>This endpoint is useful for understanding the structure and flow of a SVAML payload without
   * executing it. It provides a detailed description of the commands, events, and messages defined
   * in the SVAML.
   *
   * @param describeSvamlRequest The SVAML payload to describe (required)
   * @return SvamlDescriptionResponse
   * @throws ApiException if fails to make API call
   * @since 2.3
   */
  SvamlDescriptionResponse describe(DescribeSvamlRequest describeSvamlRequest) throws ApiException;

  /**
   * Validate a SVAML payload
   *
   * <p>Checks the structure and content of the SVAML commands of a single call to ensure they
   * conform to the expected schema and rules. Use <code>validationType</code> to choose <code>
   * NORMAL</code> (default, same rules as initiating a call) or <code>STRICT</code> (errors for
   * unrecognised properties).
   *
   * <p>The payload is validated as it would be when placing a call with {@link
   * CallsService#start(com.sinch.sdk.domains.voice.models.v2.calls.request.StartCallRequest)}.
   *
   * @param validateSvamlRequest The SVAML payload to validate (required)
   * @return ValidateSvamlResponse
   * @throws ApiException if fails to make API call
   * @since 2.6
   */
  ValidateSvamlResponse validateCall(ValidateSvamlRequest validateSvamlRequest) throws ApiException;

  /**
   * Validate a SVAML Batch payload
   *
   * <p>Checks the structure and content of the SVAML commands of a batch of calls to ensure they
   * conform to the expected schema and rules. Use <code>validationType</code> to choose <code>
   * NORMAL</code> (default, same rules as creating a batch) or <code>STRICT</code> (errors for
   * unrecognised properties).
   *
   * <p>The payload is validated as it would be when creating a batch with {@link
   * BatchesService#start(com.sinch.sdk.domains.voice.models.v2.batches.request.StartBatchRequest)}:
   * each parameter set is applied to the commands and the resulting commands are validated.
   *
   * @param validateSvamlBatchRequest The SVAML Batch payload to validate (required)
   * @return ValidateSvamlResponse
   * @throws ApiException if fails to make API call
   * @since 2.6
   */
  ValidateSvamlResponse validateBatch(ValidateSvamlBatchRequest validateSvamlBatchRequest)
      throws ApiException;

  /**
   * Validate a call SVAML payload (deprecated)
   *
   * <p>Checks the structure and content of the SVAML commands of a single call, the same way as
   * {@link #validateCall(ValidateSvamlRequest)}, which it now calls.
   *
   * @param validateSvamlRequest The SVAML payload to validate (required)
   * @return ValidateSvamlResponse
   * @throws ApiException if fails to make API call
   * @since 2.3
   * @deprecated Use {@link #validateCall(ValidateSvamlRequest)} for the SVAML of a call, or {@link
   *     #validateBatch(ValidateSvamlBatchRequest)} for a SVAML Batch payload.
   */
  @Deprecated
  ValidateSvamlResponse validate(ValidateSvamlRequest validateSvamlRequest) throws ApiException;
}
