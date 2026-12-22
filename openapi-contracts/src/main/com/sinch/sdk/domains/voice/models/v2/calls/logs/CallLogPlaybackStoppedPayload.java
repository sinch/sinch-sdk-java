package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** Message playback that was stopped. */
@JsonDeserialize(builder = CallLogPlaybackStoppedPayloadImpl.Builder.class)
public interface CallLogPlaybackStoppedPayload {

  /**
   * The names of the messages whose playback was stopped, comma-separated.
   *
   * <p>Field is required
   *
   * @return messageNames
   */
  String getMessageNames();

  /**
   * The options applied when stopping playback. Empty when no options were applied.
   *
   * <p>Field is required
   *
   * @return flags
   */
  String getFlags();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogPlaybackStoppedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param messageNames see getter
     * @return Current builder
     * @see #getMessageNames
     */
    Builder setMessageNames(String messageNames);

    /**
     * see getter
     *
     * @param flags see getter
     * @return Current builder
     * @see #getFlags
     */
    Builder setFlags(String flags);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogPlaybackStoppedPayload build();
  }
}
