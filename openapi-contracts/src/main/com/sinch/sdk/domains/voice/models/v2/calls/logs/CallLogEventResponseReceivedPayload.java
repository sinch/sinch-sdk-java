package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The response received for a webhook request. */
@JsonDeserialize(builder = CallLogEventResponseReceivedPayloadImpl.Builder.class)
public interface CallLogEventResponseReceivedPayload {

  /**
   * The name of the webhook event that was triggered.
   *
   * <p>Field is required
   *
   * @return eventName
   */
  String getEventName();

  /**
   * The body of the webhook response.
   *
   * <p>Field is required
   *
   * @return body
   */
  String getBody();

  /**
   * The time taken to receive the response, in milliseconds.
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
    return new CallLogEventResponseReceivedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param eventName see getter
     * @return Current builder
     * @see #getEventName
     */
    Builder setEventName(String eventName);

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
    CallLogEventResponseReceivedPayload build();
  }
}
