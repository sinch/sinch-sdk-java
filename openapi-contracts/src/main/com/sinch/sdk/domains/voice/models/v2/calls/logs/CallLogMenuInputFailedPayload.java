package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** Input that did not match any configured menu option. */
@JsonDeserialize(builder = CallLogMenuInputFailedPayloadImpl.Builder.class)
public interface CallLogMenuInputFailedPayload {

  /**
   * The sequence of DTMF characters received.
   *
   * <p>Field is required
   *
   * @return inputSequence
   */
  String getInputSequence();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogMenuInputFailedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param inputSequence see getter
     * @return Current builder
     * @see #getInputSequence
     */
    Builder setInputSequence(String inputSequence);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogMenuInputFailedPayload build();
  }
}
