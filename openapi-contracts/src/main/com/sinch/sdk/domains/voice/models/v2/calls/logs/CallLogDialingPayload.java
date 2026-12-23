package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * The time limits applied while a call leg is dialed (mirrors the <code>dial</code> SVAML command).
 */
@JsonDeserialize(builder = CallLogDialingPayloadImpl.Builder.class)
public interface CallLogDialingPayload {

  /**
   * The maximum time to wait for the call to be answered, in seconds.
   *
   * <p>Field is required
   *
   * @return dialTimeoutDurationSeconds
   */
  Integer getDialTimeoutDurationSeconds();

  /**
   * The maximum duration allowed for the call once answered, in seconds.
   *
   * <p>Field is required
   *
   * @return maxCallDurationSeconds
   */
  Integer getMaxCallDurationSeconds();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogDialingPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param dialTimeoutDurationSeconds see getter
     * @return Current builder
     * @see #getDialTimeoutDurationSeconds
     */
    Builder setDialTimeoutDurationSeconds(Integer dialTimeoutDurationSeconds);

    /**
     * see getter
     *
     * @param maxCallDurationSeconds see getter
     * @return Current builder
     * @see #getMaxCallDurationSeconds
     */
    Builder setMaxCallDurationSeconds(Integer maxCallDurationSeconds);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogDialingPayload build();
  }
}
