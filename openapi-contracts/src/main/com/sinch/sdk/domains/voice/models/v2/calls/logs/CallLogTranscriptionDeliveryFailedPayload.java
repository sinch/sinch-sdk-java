package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A transcription that could not be delivered to its destination. */
@JsonDeserialize(builder = CallLogTranscriptionDeliveryFailedPayloadImpl.Builder.class)
public interface CallLogTranscriptionDeliveryFailedPayload {

  /**
   * A description of the delivery failure.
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
    return new CallLogTranscriptionDeliveryFailedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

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
    CallLogTranscriptionDeliveryFailedPayload build();
  }
}
