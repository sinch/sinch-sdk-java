package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Credentials authorizing access to the Azure storage account.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAzureCredentialsImpl.Builder.class)
public interface RecordingAzureCredentials {

  /**
   * Access key of the storage account named in the destination <code>url</code>. Account keys are
   * listed in the Azure portal under <b>Security + networking</b> &gt; <b>Access keys</b> of the
   * storage account. Shared access signature (SAS) tokens and connection strings are not supported.
   *
   * <p>Field is required
   *
   * @return accountKey
   */
  RecordingAccountKey getAccountKey();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingAzureCredentialsImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param accountKey see getter
     * @return Current builder
     * @see #getAccountKey
     */
    Builder setAccountKey(RecordingAccountKey accountKey);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingAzureCredentials build();
  }
}
