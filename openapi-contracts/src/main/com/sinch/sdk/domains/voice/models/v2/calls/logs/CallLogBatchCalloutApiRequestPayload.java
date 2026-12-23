package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A batch callout API request received by the platform. */
@JsonDeserialize(builder = CallLogBatchCalloutApiRequestPayloadImpl.Builder.class)
public interface CallLogBatchCalloutApiRequestPayload {

  /**
   * The time-to-live requested for the batch, in seconds.
   *
   * <p>Field is required
   *
   * @return ttlSeconds
   */
  Integer getTtlSeconds();

  /**
   * The maximum call initiation rate requested for the batch, in calls per second.
   *
   * <p>Field is required
   *
   * @return requestedCps
   */
  Integer getRequestedCps();

  /**
   * The body of the batch callout API request.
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
    return new CallLogBatchCalloutApiRequestPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param ttlSeconds see getter
     * @return Current builder
     * @see #getTtlSeconds
     */
    Builder setTtlSeconds(Integer ttlSeconds);

    /**
     * see getter
     *
     * @param requestedCps see getter
     * @return Current builder
     * @see #getRequestedCps
     */
    Builder setRequestedCps(Integer requestedCps);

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
    CallLogBatchCalloutApiRequestPayload build();
  }
}
