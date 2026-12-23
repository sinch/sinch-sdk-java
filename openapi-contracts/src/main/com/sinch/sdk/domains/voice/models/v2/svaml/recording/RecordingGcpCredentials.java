package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Credentials authorizing access to the Google Cloud Storage bucket.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingGcpCredentialsImpl.Builder.class)
public interface RecordingGcpCredentials {

  /**
   * Cloud Storage HMAC key of a service account that is allowed to create objects in the bucket.
   * HMAC keys are created in the Google Cloud console under <b>Cloud Storage</b> &gt;
   * <b>Settings</b> &gt; <b>Interoperability</b>.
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
    return new RecordingGcpCredentialsImpl.Builder();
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
    RecordingGcpCredentials build();
  }
}
