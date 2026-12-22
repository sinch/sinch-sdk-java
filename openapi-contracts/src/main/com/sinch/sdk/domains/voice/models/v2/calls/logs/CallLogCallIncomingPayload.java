package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** An inbound call received by the platform. */
@JsonDeserialize(builder = CallLogCallIncomingPayloadImpl.Builder.class)
public interface CallLogCallIncomingPayload {

  /**
   * The type of endpoint the call originates from.
   *
   * <p>Field is required
   *
   * @return callType
   */
  CallLogIncomingCallType getCallType();

  /**
   * The origin of the call, as a phone number, SIP URI or in-app identity.
   *
   * <p>Field is required
   *
   * @return from
   */
  String getFrom();

  /**
   * The destination of the call, as a phone number, SIP URI or in-app identity.
   *
   * <p>Field is required
   *
   * @return to
   */
  String getTo();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogCallIncomingPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param callType see getter
     * @return Current builder
     * @see #getCallType
     */
    Builder setCallType(CallLogIncomingCallType callType);

    /**
     * see getter
     *
     * @param from see getter
     * @return Current builder
     * @see #getFrom
     */
    Builder setFrom(String from);

    /**
     * see getter
     *
     * @param to see getter
     * @return Current builder
     * @see #getTo
     */
    Builder setTo(String to);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogCallIncomingPayload build();
  }
}
