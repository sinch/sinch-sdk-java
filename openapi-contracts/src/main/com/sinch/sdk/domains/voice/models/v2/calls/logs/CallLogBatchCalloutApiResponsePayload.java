package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The response returned for a batch callout API request. */
@JsonDeserialize(builder = CallLogBatchCalloutApiResponsePayloadImpl.Builder.class)
public interface CallLogBatchCalloutApiResponsePayload {

  /**
   * The body of the batch callout API response.
   *
   * <p>Field is required
   *
   * @return body
   */
  String getBody();

  /**
   * The time taken to produce the response, in milliseconds.
   *
   * <p>Field is required
   *
   * @return responseTimeMs
   */
  Integer getResponseTimeMs();

  /**
   * The HTTP status code of the response.
   *
   * <p>Field is required
   *
   * @return responseCode
   */
  Integer getResponseCode();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogBatchCalloutApiResponsePayloadImpl.Builder();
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
     * @param responseTimeMs see getter
     * @return Current builder
     * @see #getResponseTimeMs
     */
    Builder setResponseTimeMs(Integer responseTimeMs);

    /**
     * see getter
     *
     * @param responseCode see getter
     * @return Current builder
     * @see #getResponseCode
     */
    Builder setResponseCode(Integer responseCode);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogBatchCalloutApiResponsePayload build();
  }
}
