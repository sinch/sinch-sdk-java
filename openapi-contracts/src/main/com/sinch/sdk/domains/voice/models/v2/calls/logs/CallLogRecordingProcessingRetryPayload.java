package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A retried attempt to process or deliver a recording. */
@JsonDeserialize(builder = CallLogRecordingProcessingRetryPayloadImpl.Builder.class)
public interface CallLogRecordingProcessingRetryPayload {

  /**
   * The name identifying the recording within the call (<code>recordingName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return recordingName
   */
  String getRecordingName();

  /**
   * The destination the recording is delivered to.
   *
   * <p>Field is required
   *
   * @return destinationUrl
   */
  String getDestinationUrl();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogRecordingProcessingRetryPayloadImpl.Builder();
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
     * see getter
     *
     * @param destinationUrl see getter
     * @return Current builder
     * @see #getDestinationUrl
     */
    Builder setDestinationUrl(String destinationUrl);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogRecordingProcessingRetryPayload build();
  }
}
