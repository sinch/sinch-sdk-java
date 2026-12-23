package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The Voice Relay connection that was closed, with its connection statistics. */
@JsonDeserialize(builder = CallLogVoiceRelayCallDisconnectedPayloadImpl.Builder.class)
public interface CallLogVoiceRelayCallDisconnectedPayload {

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
   * Connection statistics collected over the lifetime of the connection, as semicolon-separated
   * <code>key=value</code> pairs. The set of keys is informational and may change without notice.
   *
   * <p>Field is required
   *
   * @return stats
   */
  String getStats();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogVoiceRelayCallDisconnectedPayloadImpl.Builder();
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
     * @param stats see getter
     * @return Current builder
     * @see #getStats
     */
    Builder setStats(String stats);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogVoiceRelayCallDisconnectedPayload build();
  }
}
