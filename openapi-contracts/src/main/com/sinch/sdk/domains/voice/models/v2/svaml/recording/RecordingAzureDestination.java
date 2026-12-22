package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Azure Blob Storage container.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingAzureDestinationImpl.Builder.class)
public interface RecordingAzureDestination {

  /**
   * Location of the file in the container, in the form <code>
   * azure://{storageAccountName}/{containerName}/{path}</code>.
   *
   * <p>Field is required
   *
   * @return url
   */
  String getUrl();

  /**
   * Credentials authorizing access to the Azure storage account. <code>type</code> selects which of
   * the other properties is set.
   *
   * <p>Field is required
   *
   * @return credentials
   */
  RecordingAzureCredentials getCredentials();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingAzureDestinationImpl.Builder();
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
    Builder setCredentials(RecordingAzureCredentials credentials);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingAzureDestination build();
  }
}
