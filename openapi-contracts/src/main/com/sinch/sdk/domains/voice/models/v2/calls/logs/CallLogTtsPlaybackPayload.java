package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A text-to-speech message whose playback started. */
@JsonDeserialize(builder = CallLogTtsPlaybackPayloadImpl.Builder.class)
public interface CallLogTtsPlaybackPayload {

  /**
   * The name identifying the message within the call (<code>messageName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return messageName
   */
  String getMessageName();

  /**
   * The text synthesized into speech.
   *
   * <p>Field is required
   *
   * @return text
   */
  String getText();

  /**
   * The name of the voice used for synthesis.
   *
   * <p>Field is required
   *
   * @return voiceName
   */
  String getVoiceName();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogTtsPlaybackPayloadImpl.Builder();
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
     * @param text see getter
     * @return Current builder
     * @see #getText
     */
    Builder setText(String text);

    /**
     * see getter
     *
     * @param voiceName see getter
     * @return Current builder
     * @see #getVoiceName
     */
    Builder setVoiceName(String voiceName);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogTtsPlaybackPayload build();
  }
}
