package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/**
 * A patch API request received for the call. Exactly one of <code>callName</code> or <code>callId
 * </code> identifies the target.
 */
@JsonDeserialize(builder = CallLogPatchApiRequestPayloadImpl.Builder.class)
public interface CallLogPatchApiRequestPayload {

  /**
   * The name of the call leg the request applies to. Absent when the request targets a call by
   * identifier.
   *
   * @return callName
   */
  String getCallName();

  /**
   * The identifier of the call the request applies to. Absent when the request targets a call by
   * name.
   *
   * @return callId
   */
  String getCallId();

  /**
   * The body of the patch API request.
   *
   * <p>Field is required
   *
   * @return body
   */
  String getBody();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogPatchApiRequestPayloadImpl.Builder();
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
     * see getter
     *
     * @param callId see getter
     * @return Current builder
     * @see #getCallId
     */
    Builder setCallId(String callId);

    /**
     * see getter
     *
     * @param body see getter
     * @return Current builder
     * @see #getBody
     */
    Builder setBody(String body);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogPatchApiRequestPayload build();
  }
}
