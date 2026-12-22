package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** An external media file that failed to play. */
@JsonDeserialize(builder = CallLogExternalMediaPlaybackFailedPayloadImpl.Builder.class)
public interface CallLogExternalMediaPlaybackFailedPayload {

  /**
   * The name identifying the message within the call (<code>messageName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return messageName
   */
  String getMessageName();

  /**
   * A description of the playback failure.
   *
   * <p>Field is required
   *
   * @return message
   */
  String getMessage();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogExternalMediaPlaybackFailedPayloadImpl.Builder();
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
     * @param message see getter
     * @return Current builder
     * @see #getMessage
     */
    Builder setMessage(String message);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogExternalMediaPlaybackFailedPayload build();
  }
}
