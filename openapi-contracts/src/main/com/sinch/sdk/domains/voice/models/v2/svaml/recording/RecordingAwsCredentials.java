package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Credentials authorizing access to the Amazon S3 bucket.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAwsCredentialsImpl.Builder.class)
public interface RecordingAwsCredentials {

  /**
   * AWS access key pair of an IAM user that is allowed to upload objects to the bucket. Access keys
   * are created in the AWS Management Console under <b>IAM</b> &gt; <b>Users</b> &gt; <b>Security
   * credentials</b>.
   *
   * <p>Field is required
   *
   * @return accessKeyPair
   */
  RecordingAccessKeyPair getAccessKeyPair();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingAwsCredentialsImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param accessKeyPair see getter
     * @return Current builder
     * @see #getAccessKeyPair
     */
    Builder setAccessKeyPair(RecordingAccessKeyPair accessKeyPair);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingAwsCredentials build();
  }
}
