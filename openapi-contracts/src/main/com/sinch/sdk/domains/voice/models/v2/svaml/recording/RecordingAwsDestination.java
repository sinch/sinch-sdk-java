package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Amazon S3 bucket.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAwsDestinationImpl.Builder.class)
public interface RecordingAwsDestination {

  /**
   * Location of the file in the bucket, in the form <code>s3://{bucketName}/{path}</code>.
   *
   * <p>Field is required
   *
   * @return url
   */
  String getUrl();

  /**
   * Credentials authorizing access to the Amazon S3 bucket. <code>type</code> selects which of the
   * other properties is set.
   *
   * <p>Field is required
   *
   * @return credentials
   */
  RecordingAwsCredentials getCredentials();

  /**
   * AWS region code of the bucket.
   *
   * <p>Field is required
   *
   * @return region
   */
  String getRegion();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingAwsDestinationImpl.Builder();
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
    Builder setCredentials(RecordingAwsCredentials credentials);

    /**
     * see getter
     *
     * @param region see getter
     * @return Current builder
     * @see #getRegion
     */
    Builder setRegion(String region);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingAwsDestination build();
  }
}
