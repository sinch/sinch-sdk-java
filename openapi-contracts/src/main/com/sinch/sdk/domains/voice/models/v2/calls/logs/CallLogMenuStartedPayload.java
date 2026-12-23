package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * The configuration of a menu that started collecting input (mirrors the <code>menu</code> SVAML
 * command).
 */
@JsonDeserialize(builder = CallLogMenuStartedPayloadImpl.Builder.class)
public interface CallLogMenuStartedPayload {

  /**
   * The minimum number of input characters accepted.
   *
   * <p>Field is required
   *
   * @return minimumInputLength
   */
  Integer getMinimumInputLength();

  /**
   * The maximum number of input characters accepted.
   *
   * <p>Field is required
   *
   * @return maximumInputLength
   */
  Integer getMaximumInputLength();

  /**
   * The sequence that ends input collection. Empty when none is configured.
   *
   * <p>Field is required
   *
   * @return terminatingSequence
   */
  String getTerminatingSequence();

  /**
   * The maximum time allowed to collect input, in seconds.
   *
   * <p>Field is required
   *
   * @return inputTimeoutDurationSeconds
   */
  Integer getInputTimeoutDurationSeconds();

  /**
   * The number of times the prompt is repeated when input is not matched.
   *
   * <p>Field is required
   *
   * @return repeatCount
   */
  Integer getRepeatCount();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogMenuStartedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param minimumInputLength see getter
     * @return Current builder
     * @see #getMinimumInputLength
     */
    Builder setMinimumInputLength(Integer minimumInputLength);

    /**
     * see getter
     *
     * @param maximumInputLength see getter
     * @return Current builder
     * @see #getMaximumInputLength
     */
    Builder setMaximumInputLength(Integer maximumInputLength);

    /**
     * see getter
     *
     * @param terminatingSequence see getter
     * @return Current builder
     * @see #getTerminatingSequence
     */
    Builder setTerminatingSequence(String terminatingSequence);

    /**
     * see getter
     *
     * @param inputTimeoutDurationSeconds see getter
     * @return Current builder
     * @see #getInputTimeoutDurationSeconds
     */
    Builder setInputTimeoutDurationSeconds(Integer inputTimeoutDurationSeconds);

    /**
     * see getter
     *
     * @param repeatCount see getter
     * @return Current builder
     * @see #getRepeatCount
     */
    Builder setRepeatCount(Integer repeatCount);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogMenuStartedPayload build();
  }
}
