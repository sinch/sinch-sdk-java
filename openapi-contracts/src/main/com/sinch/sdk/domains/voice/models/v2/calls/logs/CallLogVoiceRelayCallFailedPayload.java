package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The Voice Relay connection that failed and the reason. */
@JsonDeserialize(builder = CallLogVoiceRelayCallFailedPayloadImpl.Builder.class)
public interface CallLogVoiceRelayCallFailedPayload {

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
   * A description of the failure.
   *
   * <p>Field is required
   *
   * @return message
   */
  String getMessage();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogVoiceRelayCallFailedPayloadImpl.Builder();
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
     * @param message see getter
     * @return Current builder
     * @see #getMessage
     */
    Builder setMessage(String message);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogVoiceRelayCallFailedPayload build();
  }
}
