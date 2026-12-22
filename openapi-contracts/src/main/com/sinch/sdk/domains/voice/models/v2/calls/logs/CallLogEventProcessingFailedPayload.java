package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A webhook that could not be delivered or whose response could not be processed. */
@JsonDeserialize(builder = CallLogEventProcessingFailedPayloadImpl.Builder.class)
public interface CallLogEventProcessingFailedPayload {

  /**
   * The name of the webhook event that was triggered.
   *
   * <p>Field is required
   *
   * @return eventName
   */
  String getEventName();

  /**
   * A description of the processing failure.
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
    return new CallLogEventProcessingFailedPayloadImpl.Builder();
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
    CallLogEventProcessingFailedPayload build();
  }
}
