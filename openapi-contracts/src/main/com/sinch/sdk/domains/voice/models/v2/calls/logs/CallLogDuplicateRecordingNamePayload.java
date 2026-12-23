package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

/** A name in the SVAML that collides with one already in use in the call. */
@JsonDeserialize(builder = CallLogDuplicateRecordingNamePayloadImpl.Builder.class)
public interface CallLogDuplicateRecordingNamePayload {

  /**
   * The duplicated name.
   *
   * <p>Field is required
   *
   * @return value
   */
  String getValue();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new CallLogDuplicateRecordingNamePayloadImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param value see getter
     * @return Current builder
     * @see #getValue
     */
    Builder setValue(String value);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    CallLogDuplicateRecordingNamePayload build();
  }
}
