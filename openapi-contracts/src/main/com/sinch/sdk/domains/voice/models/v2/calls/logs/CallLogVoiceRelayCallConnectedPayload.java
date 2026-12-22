package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The Voice Relay connection that was established and the settings it was opened with. */
@JsonDeserialize(builder = CallLogVoiceRelayCallConnectedPayloadImpl.Builder.class)
public interface CallLogVoiceRelayCallConnectedPayload {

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
   * The default text-to-speech voice used on the connection (<code>voiceRelay.ttsVoice</code> in
   * the request).
   *
   * <p>Field is required
   *
   * @return ttsVoice
   */
  String getTtsVoice();

  /**
   * The BCP-47 language tag used for speech-to-text transcription (<code>voiceRelay.sttLanguage
   * </code> in the request).
   *
   * <p>Field is required
   *
   * @return sttLanguage
   */
  String getSttLanguage();

  /**
   * Whether text-to-speech playback is interrupted when inbound speech is detected (<code>
   * voiceRelay.enableInterruptions</code> in the request).
   *
   * <p>Field is required
   *
   * @return enableInterruptions
   */
  Boolean getEnableInterruptions();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogVoiceRelayCallConnectedPayloadImpl.Builder();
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
     * see getter
     *
     * @param sttLanguage see getter
     * @return Current builder
     * @see #getSttLanguage
     */
    Builder setSttLanguage(String sttLanguage);

    /**
     * see getter
     *
     * @param enableInterruptions see getter
     * @return Current builder
     * @see #getEnableInterruptions
     */
    Builder setEnableInterruptions(Boolean enableInterruptions);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogVoiceRelayCallConnectedPayload build();
  }
}
