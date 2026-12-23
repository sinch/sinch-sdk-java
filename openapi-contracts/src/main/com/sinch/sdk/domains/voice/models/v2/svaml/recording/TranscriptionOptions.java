package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** Configuration for automatic speech-to-text transcription of the recording. */
@JsonDeserialize(builder = TranscriptionOptionsImpl.Builder.class)
public interface TranscriptionOptions {

  /**
   * If true, the recording will be transcribed to text.
   *
   * <p>Field is required
   *
   * @return isEnabled
   */
  Boolean getIsEnabled();

  /**
   * Language code in BCP-47 format.
   *
   * @return locale
   */
  String getLocale();

  /**
   * The storage the transcript is delivered to. When omitted, the transcript is stored next to the
   * recording, unless the recording uses an <code>https</code> destination. A pre-signed URL points
   * to a single file, so the transcript has no location to be stored in; set this destination to
   * receive the transcript in that case.
   *
   * @return destination
   */
  RecordingDestination getDestination();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new TranscriptionOptionsImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param isEnabled see getter
     * @return Current builder
     * @see #getIsEnabled
     */
    Builder setIsEnabled(Boolean isEnabled);

    /**
     * see getter
     *
     * @param locale see getter
     * @return Current builder
     * @see #getLocale
     */
    Builder setLocale(String locale);

    /**
     * see getter
     *
     * @param destination see getter
     * @return Current builder
     * @see #getDestination
     */
    Builder setDestination(RecordingDestination destination);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    TranscriptionOptions build();
  }
}
