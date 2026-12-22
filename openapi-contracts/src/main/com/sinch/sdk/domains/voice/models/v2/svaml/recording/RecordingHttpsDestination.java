package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * Pre-signed URL the file is uploaded to with an HTTP <code>PUT</code> request.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = RecordingHttpsDestinationImpl.Builder.class)
public interface RecordingHttpsDestination {

  /**
   * Pre-signed URL that accepts an HTTP <code>PUT</code> upload. It is used exactly as given, so no
   * credentials are needed.
   *
   * <p>Field is required
   *
   * @return url
   */
  String getUrl();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new RecordingHttpsDestinationImpl.Builder();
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
     * Create instance
     *
     * @return The instance build with current builder values
     */
    RecordingHttpsDestination build();
  }
}
