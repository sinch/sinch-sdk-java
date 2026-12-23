package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A stop request for a recording that was not running. */
@JsonDeserialize(builder = CallLogRecordingNotFoundPayloadImpl.Builder.class)
public interface CallLogRecordingNotFoundPayload {

  /**
   * The <code>recordingName</code> the stop request referred to.
   *
   * <p>Field is required
   *
   * @return recordingName
   */
  String getRecordingName();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogRecordingNotFoundPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param recordingName see getter
     * @return Current builder
     * @see #getRecordingName
     */
    Builder setRecordingName(String recordingName);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogRecordingNotFoundPayload build();
  }
}
