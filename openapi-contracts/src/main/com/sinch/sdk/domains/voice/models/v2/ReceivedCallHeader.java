package com.sinch.sdk.domains.voice.models.v2;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A custom SIP header received with an inbound SIP call. */
@JsonDeserialize(builder = ReceivedCallHeaderImpl.Builder.class)
public interface ReceivedCallHeader {

  /**
   * Name of the header, as received.
   *
   * <p>Field is required
   *
   * @return key
   */
  String getKey();

  /**
   * Value of the header, as received.
   *
   * <p>Field is required
   *
   * @return value
   */
  String getValue();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new ReceivedCallHeaderImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param key see getter
     * @return Current builder
     * @see #getKey
     */
    Builder setKey(String key);

    /**
     * see getter
     *
     * @param value see getter
     * @return Current builder
     * @see #getValue
     */
    Builder setValue(String value);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    ReceivedCallHeader build();
  }
}
