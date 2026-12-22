package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * A recording reused a <code>recordingName</code> already in use; the <code>onFailure</code>
 * commands were executed.
 *
 * <p>Log level: <code>WARNING</code>. Default message: "Duplicate recordingName, executing
 * onFailure commands".
 */
@JsonDeserialize(builder = CallLogEntryDuplicateRecordingNameImpl.Builder.class)
public interface CallLogEntryDuplicateRecordingName extends CallLogEntry {

  /**
   * A name in the SVAML that collides with one already in use in the call.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogDuplicateRecordingNamePayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryDuplicateRecordingNameImpl.Builder();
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
    Builder setPayload(CallLogDuplicateRecordingNamePayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryDuplicateRecordingName build();
  }
}
