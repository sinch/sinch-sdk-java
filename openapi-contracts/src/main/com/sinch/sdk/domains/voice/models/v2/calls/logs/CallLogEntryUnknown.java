package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;
import java.util.Map;

/**
 * A call log entry whose &lt;code&gt;code&lt;/code&gt; is not known to this version of the SDK. New
 * codes may be added to the API at any time: the entry is kept with its envelope and its raw
 * &lt;code&gt;payload&lt;/code&gt;, instead of failing the whole response.
 */
@JsonDeserialize(builder = CallLogEntryUnknownImpl.Builder.class)
public interface CallLogEntryUnknown extends CallLogEntry {

  /**
   * Details specific to the entry, as received.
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
    return new CallLogEntryUnknownImpl.Builder();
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
     * @param code see getter
     * @return Current builder
     * @see #getCode
     */
    Builder setCode(CallLogCode code);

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
    CallLogEntryUnknown build();
  }
}
