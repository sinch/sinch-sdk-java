package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.CallReason;

/** A call that failed to connect. */
@JsonDeserialize(builder = CallLogCallFailedPayloadImpl.Builder.class)
public interface CallLogCallFailedPayload {

  /**
   * The underlying cause of the failure.
   *
   * <p>Field is required
   *
   * @return reason
   */
  CallReason getReason();

  /**
   * A description of the failure.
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
    return new CallLogCallFailedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param reason see getter
     * @return Current builder
     * @see #getReason
     */
    Builder setReason(CallReason reason);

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
    CallLogCallFailedPayload build();
  }
}
