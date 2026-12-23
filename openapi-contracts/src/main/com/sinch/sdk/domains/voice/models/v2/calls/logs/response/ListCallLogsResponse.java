package com.sinch.sdk.domains.voice.models.v2.calls.logs.response;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntry;
import java.util.List;

/** The log entries of a call. */
@JsonDeserialize(builder = ListCallLogsResponseImpl.Builder.class)
public interface ListCallLogsResponse {

  /**
   * Call log entries, oldest first. Each entry matches the schema selected by its <code>code</code>
   * .
   *
   * <p>Field is required
   *
   * @return logs
   */
  List<CallLogEntry> getLogs();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new ListCallLogsResponseImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param logs see getter
     * @return Current builder
     * @see #getLogs
     */
    Builder setLogs(List<CallLogEntry> logs);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    ListCallLogsResponse build();
  }
}
