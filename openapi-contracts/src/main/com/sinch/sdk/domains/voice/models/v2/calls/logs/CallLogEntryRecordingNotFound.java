package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * Stop requested for a recording that was never started or has already finished, for example
 * because the <code>recordingName</code> does not match a started recording, the recording was
 * already stopped, or it ended when the call was hung up. Nothing was stopped and the call flow
 * continued.
 *
 * <p>Log level: <code>WARNING</code>. Default message: "Recording not found".
 */
@JsonDeserialize(builder = CallLogEntryRecordingNotFoundImpl.Builder.class)
public interface CallLogEntryRecordingNotFound extends CallLogEntry {

  /**
   * A stop request for a recording that was not running.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogRecordingNotFoundPayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryRecordingNotFoundImpl.Builder();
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
    Builder setPayload(CallLogRecordingNotFoundPayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryRecordingNotFound build();
  }
}
