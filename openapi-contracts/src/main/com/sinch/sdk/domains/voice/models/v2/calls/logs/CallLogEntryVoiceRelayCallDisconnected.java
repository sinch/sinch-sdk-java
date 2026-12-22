package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * Call leg disconnected from the Voice Relay service.
 *
 * <p>Log level: <code>INFO</code>. Default message: "Voice relay call disconnected".
 */
@JsonDeserialize(builder = CallLogEntryVoiceRelayCallDisconnectedImpl.Builder.class)
public interface CallLogEntryVoiceRelayCallDisconnected extends CallLogEntry {

  /**
   * The Voice Relay connection that was closed, with its connection statistics.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogVoiceRelayCallDisconnectedPayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryVoiceRelayCallDisconnectedImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param callId see getter
     * @return Current builder
     * @see #getCallId
     */
    Builder setCallId(String callId);

    /**
     * see getter
     *
     * @param serviceId see getter
     * @return Current builder
     * @see #getServiceId
     */
    Builder setServiceId(String serviceId);

    /**
     * see getter
     *
     * @param sessionId see getter
     * @return Current builder
     * @see #getSessionId
     */
    Builder setSessionId(String sessionId);

    /**
     * see getter
     *
     * @param eventTime see getter
     * @return Current builder
     * @see #getEventTime
     */
    Builder setEventTime(Instant eventTime);

    /**
     * see getter
     *
     * @param logLevel see getter
     * @return Current builder
     * @see #getLogLevel
     */
    Builder setLogLevel(CallLogLevel logLevel);

    /**
     * see getter
     *
     * @param message see getter
     * @return Current builder
     * @see #getMessage
     */
    Builder setMessage(String message);

    /**
     * see getter
     *
     * @param payload see getter
     * @return Current builder
     * @see #getPayload
     */
    Builder setPayload(CallLogVoiceRelayCallDisconnectedPayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryVoiceRelayCallDisconnected build();
  }
}
