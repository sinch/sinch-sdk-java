package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * Call leg connected to a WebSocket stream endpoint (<code>STREAM</code> connect type).
 *
 * <p>Log level: <code>INFO</code>. Default message: "Stream call connected".
 */
@JsonDeserialize(builder = CallLogEntryStreamCallConnectedImpl.Builder.class)
public interface CallLogEntryStreamCallConnected extends CallLogEntry {

  /**
   * The stream connection that was established and the audio settings negotiated for it.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogStreamCallConnectedPayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryStreamCallConnectedImpl.Builder();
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
    Builder setPayload(CallLogStreamCallConnectedPayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryStreamCallConnected build();
  }
}
