package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The callout API request received by the platform. */
@JsonDeserialize(builder = CallLogCalloutApiRequestPayloadImpl.Builder.class)
public interface CallLogCalloutApiRequestPayload {

  /**
   * The body of the callout API request, as received. Values of <code>credentials</code> properties
   * are masked (<code>***</code>).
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
    return new CallLogCalloutApiRequestPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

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
    CallLogCalloutApiRequestPayload build();
  }
}
