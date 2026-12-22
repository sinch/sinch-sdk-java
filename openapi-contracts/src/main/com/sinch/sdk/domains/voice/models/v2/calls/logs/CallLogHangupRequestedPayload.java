package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A requested hangup. */
@JsonDeserialize(builder = CallLogHangupRequestedPayloadImpl.Builder.class)
public interface CallLogHangupRequestedPayload {

  /**
   * The name of the call leg (<code>callName</code> in the SVAML). When the producing service only
   * knew an internal routing identifier it is resolved from the call's own name at read time, so
   * clients always see the customer-facing name.
   *
   * <p>Field is required
   *
   * @return callName
   */
  String getCallName();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogHangupRequestedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param callName see getter
     * @return Current builder
     * @see #getCallName
     */
    Builder setCallName(String callName);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogHangupRequestedPayload build();
  }
}
