package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** The stream connection that was established and the audio settings negotiated for it. */
@JsonDeserialize(builder = CallLogStreamCallConnectedPayloadImpl.Builder.class)
public interface CallLogStreamCallConnectedPayload {

  /**
   * The WebSocket endpoint receiving the audio stream (<code>stream.endpoint</code> in the
   * request).
   *
   * <p>Field is required
   *
   * @return endpoint
   */
  String getEndpoint();

  /**
   * The stream protocol version in use (<code>stream.streamOptions.version</code> in the request).
   *
   * <p>Field is required
   *
   * @return version
   */
  Integer getVersion();

  /**
   * The audio codec negotiated for a stream call (<code>stream.streamOptions.codec</code> in the
   * request).
   *
   * <p>Field is required
   *
   * @return codec
   */
  CallLogStreamCodec getCodec();

  /**
   * The audio sampling rate of the stream, in Hz (<code>stream.streamOptions.sampleRate</code> in
   * the request).
   *
   * <p>Field is required
   *
   * @return sampleRate
   */
  Integer getSampleRate();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogStreamCallConnectedPayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param endpoint see getter
     * @return Current builder
     * @see #getEndpoint
     */
    Builder setEndpoint(String endpoint);

    /**
     * see getter
     *
     * @param version see getter
     * @return Current builder
     * @see #getVersion
     */
    Builder setVersion(Integer version);

    /**
     * see getter
     *
     * @param codec see getter
     * @return Current builder
     * @see #getCodec
     */
    Builder setCodec(CallLogStreamCodec codec);

    /**
     * see getter
     *
     * @param sampleRate see getter
     * @return Current builder
     * @see #getSampleRate
     */
    Builder setSampleRate(Integer sampleRate);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogStreamCallConnectedPayload build();
  }
}
