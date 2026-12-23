package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Google Cloud Storage bucket.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingGcpDestinationImpl.Builder.class)
public interface RecordingGcpDestination {

  /**
   * Location of the file in the bucket, in the form <code>gs://{bucketName}/{path}</code>.
   *
   * <p>Field is required
   *
   * @return url
   */
  String getUrl();

  /**
   * Credentials authorizing access to the Google Cloud Storage bucket. <code>type</code> selects
   * which of the other properties is set.
   *
   * <p>Field is required
   *
   * @return credentials
   */
  RecordingGcpCredentials getCredentials();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingGcpDestinationImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param url see getter
     * @return Current builder
     * @see #getUrl
     */
    Builder setUrl(String url);

    /**
     * see getter
     *
     * @param credentials see getter
     * @return Current builder
     * @see #getCredentials
     */
    Builder setCredentials(RecordingGcpCredentials credentials);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingGcpDestination build();
  }
}
