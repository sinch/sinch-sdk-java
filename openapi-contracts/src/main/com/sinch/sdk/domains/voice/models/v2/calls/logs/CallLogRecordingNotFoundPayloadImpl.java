package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogRecordingNotFoundPayloadImpl.JSON_PROPERTY_RECORDING_NAME})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogRecordingNotFoundPayloadImpl implements CallLogRecordingNotFoundPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_RECORDING_NAME = "recordingName";

  private OptionalValue<String> recordingName;

  public CallLogRecordingNotFoundPayloadImpl() {}

  protected CallLogRecordingNotFoundPayloadImpl(OptionalValue<String> recordingName) {
    this.recordingName = recordingName;
  }

  @JsonIgnore
  public String getRecordingName() {
    return recordingName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RECORDING_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> recordingName() {
    return recordingName;
  }

  /** Return true if this CallLogRecordingNotFoundPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogRecordingNotFoundPayloadImpl callLogRecordingNotFoundPayload =
        (CallLogRecordingNotFoundPayloadImpl) o;
    return Objects.equals(this.recordingName, callLogRecordingNotFoundPayload.recordingName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(recordingName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogRecordingNotFoundPayloadImpl {\n");
    sb.append("    recordingName: ").append(toIndentedString(recordingName)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

  @JsonPOJOBuilder(withPrefix = "set")
  static class Builder implements CallLogRecordingNotFoundPayload.Builder {
    OptionalValue<String> recordingName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_RECORDING_NAME, required = true)
    public Builder setRecordingName(String recordingName) {
      this.recordingName = OptionalValue.of(recordingName);
      return this;
    }

    public CallLogRecordingNotFoundPayload build() {
      return new CallLogRecordingNotFoundPayloadImpl(recordingName);
    }
  }
}
