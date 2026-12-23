package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A beep detected by answering machine detection. */
@JsonDeserialize(builder = CallLogAmdBeepPayloadImpl.Builder.class)
public interface CallLogAmdBeepPayload {

  /**
   * The time from the start of detection until the beep was detected, in milliseconds.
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
    return new CallLogAmdBeepPayloadImpl.Builder();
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
    CallLogAmdBeepPayload build();
  }
}
