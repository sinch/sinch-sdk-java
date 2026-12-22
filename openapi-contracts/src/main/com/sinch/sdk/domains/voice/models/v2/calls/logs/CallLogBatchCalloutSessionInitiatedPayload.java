package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A call session initiated from a batch. */
@JsonDeserialize(builder = CallLogBatchCalloutSessionInitiatedPayloadImpl.Builder.class)
public interface CallLogBatchCalloutSessionInitiatedPayload {

  /**
   * The call payload produced for this session after batch parameters were applied.
   *
   * <p>Field is required
   *
   * @return compiledBody
   */
  String getCompiledBody();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogBatchCalloutSessionInitiatedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param compiledBody see getter
     * @return Current builder
     * @see #getCompiledBody
     */
    Builder setCompiledBody(String compiledBody);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogBatchCalloutSessionInitiatedPayload build();
  }
}
