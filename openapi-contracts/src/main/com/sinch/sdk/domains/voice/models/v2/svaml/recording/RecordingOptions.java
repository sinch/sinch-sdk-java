package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Recording options for this recording.
 *
 * <p>Exactly one of <code>destination</code> and the deprecated <code>destinationUrl</code> must be
 * set. <code>credentials</code> can only be used together with <code>destinationUrl</code>.
 */
@JsonDeserialize(builder = RecordingOptionsImpl.Builder.class)
public interface RecordingOptions {

  /**
   * Audio format for this recording.
   *
   * @return format
   */
  RecordingFormatType getFormat();

  /**
   * The type of recording to perform.
   *
   * @return recordingType
   */
  RecordingType getRecordingType();

  /**
   * The storage the recording is delivered to. The credentials are set inside the selected storage.
   *
   * <p>Returns <code>null</code> when the destination was set with the deprecated {@link
   * Builder#setDestination(RecordingDestinationType)}, or received in that form.
   *
   * <p>Before 2.6, this method returned a {@link RecordingDestinationType}.
   *
   * @return destination
   */
  RecordingDestination getDestination();

  /**
   * Destination URL for the recording.
   *
   * @return destinationUrl
   * @deprecated Use {@link #getDestination()} instead. Cannot be combined with <code>destination
   *     </code>.
   */
  @Deprecated
  String getDestinationUrl();

  /**
   * Credentials to third party storage. The format depends on the scheme of <code>destinationUrl
   * </code>: <code>accessKeyId:secretAccessKey:region</code> for <code>s3</code>, <code>
   * accessKey:secret</code> for <code>gs</code>, <code>accountKey</code> for <code>azure</code>.
   *
   * @return credentials
   * @deprecated Use the credentials of the selected {@link #getDestination()} storage instead. Can
   *     only be set together with <code>destinationUrl</code>.
   */
  @Deprecated
  String getCredentials();

  /**
   * Configuration for automatic speech-to-text transcription of the recording.
   *
   * @return transcriptionOptions
   */
  TranscriptionOptions getTranscriptionOptions();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingOptionsImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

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
     * @param destination see getter
     * @return Current builder
     * @see #getDestination
     * @since 2.6
     */
    Builder setDestination(RecordingDestination destination);

    /**
     * Set the destination with the former string form, to be used with {@link
     * #setDestinationUrl(String)} and {@link #setCredentials(String)}.
     *
     * @param destination The storage service
     * @return Current builder
     * @deprecated The API no longer accepts a string <code>destination</code>: use {@link
     *     #setDestination(RecordingDestination)} instead.
     */
    @Deprecated
    Builder setDestination(RecordingDestinationType destination);

    /**
     * see getter
     *
     * @param destinationUrl see getter
     * @return Current builder
     * @see #getDestinationUrl
     * @deprecated Use {@link #setDestination(RecordingDestination)} instead.
     */
    @Deprecated
    Builder setDestinationUrl(String destinationUrl);

    /**
     * see getter
     *
     * @param credentials see getter
     * @return Current builder
     * @see #getCredentials
     * @deprecated Use the credentials of the selected {@link #setDestination(RecordingDestination)}
     *     storage instead.
     */
    @Deprecated
    Builder setCredentials(String credentials);

    /**
     * see getter
     *
     * @param transcriptionOptions see getter
     * @return Current builder
     * @see #getTranscriptionOptions
     */
    Builder setTranscriptionOptions(TranscriptionOptions transcriptionOptions);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingOptions build();
  }
}
