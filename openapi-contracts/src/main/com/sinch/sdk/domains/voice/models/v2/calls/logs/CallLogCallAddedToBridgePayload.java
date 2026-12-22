package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A call that was added to a bridge. */
@JsonDeserialize(builder = CallLogCallAddedToBridgePayloadImpl.Builder.class)
public interface CallLogCallAddedToBridgePayload {

  /**
   * The name of the bridge the call was added to.
   *
   * <p>Field is required
   *
   * @return bridgeName
   */
  String getBridgeName();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogCallAddedToBridgePayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param bridgeName see getter
     * @return Current builder
     * @see #getBridgeName
     */
    Builder setBridgeName(String bridgeName);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogCallAddedToBridgePayload build();
  }
}
