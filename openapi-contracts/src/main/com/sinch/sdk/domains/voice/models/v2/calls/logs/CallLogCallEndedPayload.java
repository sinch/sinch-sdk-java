package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.CallReason;

/** The outcome recorded when a call ended. */
@JsonDeserialize(builder = CallLogCallEndedPayloadImpl.Builder.class)
public interface CallLogCallEndedPayload {

  /**
   * How the call terminated.
   *
   * <p>Field is required
   *
   * @return result
   */
  CallLogCallEndResult getResult();

  /**
   * The underlying cause of the outcome.
   *
   * <p>Field is required
   *
   * @return reason
   */
  CallReason getReason();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogCallEndedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param result see getter
     * @return Current builder
     * @see #getResult
     */
    Builder setResult(CallLogCallEndResult result);

    /**
     * see getter
     *
     * @param reason see getter
     * @return Current builder
     * @see #getReason
     */
    Builder setReason(CallReason reason);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogCallEndedPayload build();
  }
}
