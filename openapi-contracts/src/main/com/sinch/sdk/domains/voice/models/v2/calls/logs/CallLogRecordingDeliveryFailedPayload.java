package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A recording that could not be delivered to its destination. */
@JsonDeserialize(builder = CallLogRecordingDeliveryFailedPayloadImpl.Builder.class)
public interface CallLogRecordingDeliveryFailedPayload {

  /**
   * The name identifying the recording within the call (<code>recordingName</code> in the SVAML).
   *
   * <p>Field is required
   *
   * @return recordingName
   */
  String getRecordingName();

  /**
   * The destination the recording is delivered to.
   *
   * <p>Field is required
   *
   * @return destinationUrl
   */
  String getDestinationUrl();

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
    return new CallLogRecordingDeliveryFailedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param recordingName see getter
     * @return Current builder
     * @see #getRecordingName
     */
    Builder setRecordingName(String recordingName);

    /**
     * see getter
     *
     * @param destinationUrl see getter
     * @return Current builder
     * @see #getDestinationUrl
     */
    Builder setDestinationUrl(String destinationUrl);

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
    CallLogRecordingDeliveryFailedPayload build();
  }
}
