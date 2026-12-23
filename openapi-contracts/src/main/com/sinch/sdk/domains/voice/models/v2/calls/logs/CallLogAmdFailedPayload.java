package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** Answering machine detection that failed. */
@JsonDeserialize(builder = CallLogAmdFailedPayloadImpl.Builder.class)
public interface CallLogAmdFailedPayload {

  /**
   * The time answering machine detection ran before it failed, in milliseconds. <code>0</code> when
   * it could not be started.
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
    return new CallLogAmdFailedPayloadImpl.Builder();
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
    CallLogAmdFailedPayload build();
  }
}
