package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** Answering machine detection finished without detecting the voicemail beep. */
@JsonDeserialize(builder = CallLogAmdNoBeepPayloadImpl.Builder.class)
public interface CallLogAmdNoBeepPayload {

  /**
   * The time spent listening for a beep, in milliseconds.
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
    return new CallLogAmdNoBeepPayloadImpl.Builder();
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
    CallLogAmdNoBeepPayload build();
  }
}
