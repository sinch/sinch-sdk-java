package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;
import java.util.Map;

/**
 * Transcription processing retried.
 *
 * <p>Log level: <code>INFO</code>. Default message: "Transcription processing retry".
 */
@JsonDeserialize(builder = CallLogEntryTranscriptionProcessingRetryImpl.Builder.class)
public interface CallLogEntryTranscriptionProcessingRetry extends CallLogEntry {

  /**
   * No details: always an empty object (<code>{}</code>).
   *
   * <p>Field is required
   *
   * @return payload
   */
  Map<String, Object> getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryTranscriptionProcessingRetryImpl.Builder();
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
    Builder setPayload(Map<String, Object> payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryTranscriptionProcessingRetry build();
  }
}
