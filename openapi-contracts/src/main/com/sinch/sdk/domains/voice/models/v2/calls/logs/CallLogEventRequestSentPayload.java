package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A webhook request sent by the platform. */
@JsonDeserialize(builder = CallLogEventRequestSentPayloadImpl.Builder.class)
public interface CallLogEventRequestSentPayload {

  /**
   * The name of the webhook event that was triggered.
   *
   * <p>Field is required
   *
   * @return eventName
   */
  String getEventName();

  /**
   * The destination the webhook request was sent to.
   *
   * <p>Field is required
   *
   * @return url
   */
  String getUrl();

  /**
   * The body of the webhook request.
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
    return new CallLogEventRequestSentPayloadImpl.Builder();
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
     * @param url see getter
     * @return Current builder
     * @see #getUrl
     */
    Builder setUrl(String url);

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
    CallLogEventRequestSentPayload build();
  }
}
