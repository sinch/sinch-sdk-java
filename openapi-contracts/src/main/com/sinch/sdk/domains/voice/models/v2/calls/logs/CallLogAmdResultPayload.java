package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The outcome of answering machine detection for the call. */
@JsonDeserialize(builder = CallLogAmdResultPayloadImpl.Builder.class)
public interface CallLogAmdResultPayload {

  /**
   * The detection outcome.
   *
   * <p>Field is required
   *
   * @return result
   */
  CallLogAmdResultType getResult();

  /**
   * The time taken to reach the detection outcome, in milliseconds.
   *
   * <p>Field is required
   *
   * @return durationMs
   */
  Integer getDurationMs();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogAmdResultPayloadImpl.Builder();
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
    Builder setResult(CallLogAmdResultType result);

    /**
     * see getter
     *
     * @param durationMs see getter
     * @return Current builder
     * @see #getDurationMs
     */
    Builder setDurationMs(Integer durationMs);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogAmdResultPayload build();
  }
}
