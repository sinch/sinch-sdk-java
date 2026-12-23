package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A call leg initiated by the platform. */
@JsonDeserialize(builder = CallLogCallInitiatedPayloadImpl.Builder.class)
public interface CallLogCallInitiatedPayload {

  /**
   * The type of endpoint the call leg connects to.
   *
   * <p>Field is required
   *
   * @return callType
   */
  CallLogCallType getCallType();

  /**
   * The origin of the call, as a phone number, SIP URI or identity.
   *
   * <p>Field is required
   *
   * @return from
   */
  String getFrom();

  /**
   * The destination of the call, as a phone number, SIP URI or identity.
   *
   * <p>Field is required
   *
   * @return to
   */
  String getTo();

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
    return new CallLogCallInitiatedPayloadImpl.Builder();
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
    Builder setCallType(CallLogCallType callType);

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
    CallLogCallInitiatedPayload build();
  }
}
