package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.internal.CallLogEntryInternalImpl;
import java.time.Instant;

/**
 * A call log entry.
 *
 * <p>Each entry carries a fixed envelope (<code>callId</code>, <code>serviceId</code>, <code>
 * sessionId</code>, <code>eventTime</code>, <code>logLevel</code>, <code>code</code>, <code>message
 * </code>) and a <code>payload</code> whose schema is selected by <code>code</code>. Each code has
 * its own interface (for example {@link CallLogEntryCallEnded}): use <code>instanceof</code> to
 * read its payload.
 *
 * <p><code>code</code> values are append-only: an entry with a code this version of the SDK does
 * not know is returned as a {@link CallLogEntryUnknown}.
 *
 * @since 2.6
 */
@JsonDeserialize(using = CallLogEntryInternalImpl.Deserializer.class)
public interface CallLogEntry {

  /**
   * The ID of the call.
   *
   * <p>Field is required
   *
   * @return callId
   */
  String getCallId();

  /**
   * The ID of the service the call belongs to. Omitted when not recorded for the call.
   *
   * @return serviceId
   */
  String getServiceId();

  /**
   * The ID of the session the call belongs to. Omitted when not recorded for the call.
   *
   * @return sessionId
   */
  String getSessionId();

  /**
   * When the event occurred (UTC, RFC 3339), as stamped by the producing service.
   *
   * <p>Field is required
   *
   * @return eventTime
   */
  Instant getEventTime();

  /**
   * The severity of a log entry.
   *
   * <p>Field is required
   *
   * @return logLevel
   */
  CallLogLevel getLogLevel();

  /**
   * Identifies the event a log entry records. It selects the type of the entry and of its <code>
   * payload</code>.
   *
   * <p>Field is required
   *
   * @return code
   */
  CallLogCode getCode();

  /**
   * A short human-readable message describing the entry. Fixed per <code>code</code>; do not parse.
   *
   * <p>Field is required
   *
   * @return message
   */
  String getMessage();

  /**
   * Details specific to the entry; the schema is determined by <code>code</code>. Codes with no
   * details return an empty map.
   *
   * <p>Field is required
   *
   * @return payload
   */
  Object getPayload();
}
