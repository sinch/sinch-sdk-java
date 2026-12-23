package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The response returned for a callout API request. */
@JsonDeserialize(builder = CallLogCalloutApiResponsePayloadImpl.Builder.class)
public interface CallLogCalloutApiResponsePayload {

  /**
   * The body of the callout API response. Values of <code>credentials</code> properties are masked
   * (<code>***</code>).
   *
   * <p>Field is required
   *
   * @return body
   */
  String getBody();

  /**
   * The HTTP status code of the response.
   *
   * <p>Field is required
   *
   * @return responseCode
   */
  Integer getResponseCode();

  /**
   * The time taken to produce the response, in milliseconds.
   *
   * <p>Field is required
   *
   * @return responseTimeMs
   */
  Integer getResponseTimeMs();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogCalloutApiResponsePayloadImpl.Builder();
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
     * see getter
     *
     * @param responseCode see getter
     * @return Current builder
     * @see #getResponseCode
     */
    Builder setResponseCode(Integer responseCode);

    /**
     * see getter
     *
     * @param responseTimeMs see getter
     * @return Current builder
     * @see #getResponseTimeMs
     */
    Builder setResponseTimeMs(Integer responseTimeMs);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogCalloutApiResponsePayload build();
  }
}
