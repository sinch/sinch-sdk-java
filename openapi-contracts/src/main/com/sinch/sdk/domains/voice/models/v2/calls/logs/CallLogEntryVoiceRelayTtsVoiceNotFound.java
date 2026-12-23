package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * The Voice Relay service hung up the call because the requested text-to-speech voice does not
 * exist.
 *
 * <p>Log level: <code>ERROR</code>. Default message: "Voice relay hung up, TTS voice not found".
 */
@JsonDeserialize(builder = CallLogEntryVoiceRelayTtsVoiceNotFoundImpl.Builder.class)
public interface CallLogEntryVoiceRelayTtsVoiceNotFound extends CallLogEntry {

  /**
   * The Voice Relay connection and the text-to-speech voice that could not be found.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogVoiceRelayTtsVoiceNotFoundPayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryVoiceRelayTtsVoiceNotFoundImpl.Builder();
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
    Builder setPayload(CallLogVoiceRelayTtsVoiceNotFoundPayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryVoiceRelayTtsVoiceNotFound build();
  }
}
