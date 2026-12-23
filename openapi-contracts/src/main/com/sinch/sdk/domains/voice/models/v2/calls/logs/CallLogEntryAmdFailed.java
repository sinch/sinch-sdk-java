package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * Answering machine detection could not be started, or its session ended without a result.
 *
 * <p>Log level: <code>ERROR</code>. Default message: "AMD failed".
 */
@JsonDeserialize(builder = CallLogEntryAmdFailedImpl.Builder.class)
public interface CallLogEntryAmdFailed extends CallLogEntry {

  /**
   * Answering machine detection that failed.
   *
   * <p>Field is required
   *
   * @return payload
   */
  CallLogAmdFailedPayload getPayload();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogEntryAmdFailedImpl.Builder();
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
    Builder setPayload(CallLogAmdFailedPayload payload);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogEntryAmdFailed build();
  }
}
