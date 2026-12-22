package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** An external media file whose playback started. */
@JsonDeserialize(builder = CallLogExternalMediaPlaybackPayloadImpl.Builder.class)
public interface CallLogExternalMediaPlaybackPayload {

  /**
   * The name identifying the message within the call (<code>messageName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return messageName
   */
  String getMessageName();

  /**
   * The location of the media file.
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
    return new CallLogExternalMediaPlaybackPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param messageName see getter
     * @return Current builder
     * @see #getMessageName
     */
    Builder setMessageName(String messageName);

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
    CallLogExternalMediaPlaybackPayload build();
  }
}
