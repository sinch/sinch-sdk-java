package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The Voice Relay connection and the text-to-speech voice that could not be found. */
@JsonDeserialize(builder = CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl.Builder.class)
public interface CallLogVoiceRelayTtsVoiceNotFoundPayload {

  /**
   * The WebSocket endpoint of the application backend (<code>voiceRelay.endpoint</code> in the
   * request).
   *
   * <p>Field is required
   *
   * @return endpoint
   */
  String getEndpoint();

  /**
   * The requested text-to-speech voice name that was not found.
   *
   * <p>Field is required
   *
   * @return ttsVoice
   */
  String getTtsVoice();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param endpoint see getter
     * @return Current builder
     * @see #getEndpoint
     */
    Builder setEndpoint(String endpoint);

    /**
     * see getter
     *
     * @param ttsVoice see getter
     * @return Current builder
     * @see #getTtsVoice
     */
    Builder setTtsVoice(String ttsVoice);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogVoiceRelayTtsVoiceNotFoundPayload build();
  }
}
