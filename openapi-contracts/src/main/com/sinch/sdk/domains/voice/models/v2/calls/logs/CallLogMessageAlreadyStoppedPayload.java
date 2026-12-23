package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A stop request for a message that had already stopped. */
@JsonDeserialize(builder = CallLogMessageAlreadyStoppedPayloadImpl.Builder.class)
public interface CallLogMessageAlreadyStoppedPayload {

  /**
   * The name identifying the message within the call (<code>messageName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return messageName
   */
  String getMessageName();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogMessageAlreadyStoppedPayloadImpl.Builder();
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
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogMessageAlreadyStoppedPayload build();
  }
}
