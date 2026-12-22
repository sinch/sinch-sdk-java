package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * The storage a recording or a transcript is delivered to. Exactly one property must be set, and
 * its name selects the storage service.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingDestinationImpl.Builder.class)
public interface RecordingDestination {

  /**
   * Amazon S3 bucket.
   *
   * @return aws
   */
  RecordingAwsDestination getAws();

  /**
   * Google Cloud Storage bucket.
   *
   * @return gcp
   */
  RecordingGcpDestination getGcp();

  /**
   * Azure Blob Storage container.
   *
   * @return azure
   */
  RecordingAzureDestination getAzure();

  /**
   * Pre-signed URL the file is uploaded to with an HTTP <code>PUT</code> request.
   *
   * @return https
   */
  RecordingHttpsDestination getHttps();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingDestinationImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param aws see getter
     * @return Current builder
     * @see #getAws
     */
    Builder setAws(RecordingAwsDestination aws);

    /**
     * see getter
     *
     * @param gcp see getter
     * @return Current builder
     * @see #getGcp
     */
    Builder setGcp(RecordingGcpDestination gcp);

    /**
     * see getter
     *
     * @param azure see getter
     * @return Current builder
     * @see #getAzure
     */
    Builder setAzure(RecordingAzureDestination azure);

    /**
     * see getter
     *
     * @param https see getter
     * @return Current builder
     * @see #getHttps
     */
    Builder setHttps(RecordingHttpsDestination https);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingDestination build();
  }
}
