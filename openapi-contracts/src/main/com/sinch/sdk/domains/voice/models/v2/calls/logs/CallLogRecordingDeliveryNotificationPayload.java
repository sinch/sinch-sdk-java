package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A notification about a recording delivery. */
@JsonDeserialize(builder = CallLogRecordingDeliveryNotificationPayloadImpl.Builder.class)
public interface CallLogRecordingDeliveryNotificationPayload {

  /**
   * The content of the notification.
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
    return new CallLogRecordingDeliveryNotificationPayloadImpl.Builder();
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
    CallLogRecordingDeliveryNotificationPayload build();
  }
}
