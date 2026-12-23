package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * A pair of access key and secret key.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAccessKeyPairImpl.Builder.class)
public interface RecordingAccessKeyPair {

  /**
   * Access key ID.
   *
   * <p>Field is required
   *
   * @return accessKey
   */
  String getAccessKey();

  /**
   * Secret access key.
   *
   * <p>Field is required
   *
   * @return secretKey
   */
  String getSecretKey();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingAccessKeyPairImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param accessKey see getter
     * @return Current builder
     * @see #getAccessKey
     */
    Builder setAccessKey(String accessKey);

    /**
     * see getter
     *
     * @param secretKey see getter
     * @return Current builder
     * @see #getSecretKey
     */
    Builder setSecretKey(String secretKey);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingAccessKeyPair build();
  }
}
