package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Access key of the storage account named in the destination <code>url</code>. Account keys are
 * listed in the Azure portal under <b>Security + networking</b> &gt; <b>Access keys</b> of the
 * storage account. Shared access signature (SAS) tokens and connection strings are not supported.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAccountKeyImpl.Builder.class)
public interface RecordingAccountKey {

  /**
   * Storage account key.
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
    return new RecordingAccountKeyImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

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
    RecordingAccountKey build();
  }
}
