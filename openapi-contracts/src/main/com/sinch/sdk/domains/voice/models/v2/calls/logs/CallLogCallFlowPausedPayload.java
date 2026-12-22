package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A pause applied to the call flow. */
@JsonDeserialize(builder = CallLogCallFlowPausedPayloadImpl.Builder.class)
public interface CallLogCallFlowPausedPayload {

  /**
   * The duration of the pause, in milliseconds.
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
    return new CallLogCallFlowPausedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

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
    CallLogCallFlowPausedPayload build();
  }
}
