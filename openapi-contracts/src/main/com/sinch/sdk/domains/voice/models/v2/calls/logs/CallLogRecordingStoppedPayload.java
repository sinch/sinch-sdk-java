package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A recording stopped by a <code>stopRecording</code> command. */
@JsonDeserialize(builder = CallLogRecordingStoppedPayloadImpl.Builder.class)
public interface CallLogRecordingStoppedPayload {

  /**
   * The name identifying the recording within the call (<code>recordingName</code> in the SVAML).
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
    return new CallLogRecordingStoppedPayloadImpl.Builder();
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
    CallLogRecordingStoppedPayload build();
  }
}
