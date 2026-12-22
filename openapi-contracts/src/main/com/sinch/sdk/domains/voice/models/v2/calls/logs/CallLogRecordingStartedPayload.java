package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingFormatType;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingType;

/** The configuration of a recording that started. */
@JsonDeserialize(builder = CallLogRecordingStartedPayloadImpl.Builder.class)
public interface CallLogRecordingStartedPayload {

  /**
   * The name identifying the recording within the call (<code>recordingName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return recordingName
   */
  String getRecordingName();

  /**
   * The audio format of the recording.
   *
   * <p>Field is required
   *
   * @return format
   */
  RecordingFormatType getFormat();

  /**
   * The voice streams included in the recording.
   *
   * <p>Field is required
   *
   * @return recordingType
   */
  RecordingType getRecordingType();

  /**
   * The destination the recording is delivered to.
   *
   * <p>Field is required
   *
   * @return destinationUrl
   */
  String getDestinationUrl();

  /**
   * Indicates whether transcription was requested for the recording.
   *
   * <p>Field is required
   *
   * @return transcriptionEnabled
   */
  Boolean getTranscriptionEnabled();

  /**
   * The BCP-47 language code used for transcription. Empty when transcription is not enabled.
   *
   * <p>Field is required
   *
   * @return transcriptionLocale
   */
  String getTranscriptionLocale();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogRecordingStartedPayloadImpl.Builder();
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
     * @param format see getter
     * @return Current builder
     * @see #getFormat
     */
    Builder setFormat(RecordingFormatType format);

    /**
     * see getter
     *
     * @param recordingType see getter
     * @return Current builder
     * @see #getRecordingType
     */
    Builder setRecordingType(RecordingType recordingType);

    /**
     * see getter
     *
     * @param destinationUrl see getter
     * @return Current builder
     * @see #getDestinationUrl
     */
    Builder setDestinationUrl(String destinationUrl);

    /**
     * see getter
     *
     * @param transcriptionEnabled see getter
     * @return Current builder
     * @see #getTranscriptionEnabled
     */
    Builder setTranscriptionEnabled(Boolean transcriptionEnabled);

    /**
     * see getter
     *
     * @param transcriptionLocale see getter
     * @return Current builder
     * @see #getTranscriptionLocale
     */
    Builder setTranscriptionLocale(String transcriptionLocale);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogRecordingStartedPayload build();
  }
}
