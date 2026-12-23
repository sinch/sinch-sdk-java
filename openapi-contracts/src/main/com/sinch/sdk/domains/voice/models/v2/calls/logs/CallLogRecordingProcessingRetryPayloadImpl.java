package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({
  CallLogRecordingProcessingRetryPayloadImpl.JSON_PROPERTY_RECORDING_NAME,
  CallLogRecordingProcessingRetryPayloadImpl.JSON_PROPERTY_DESTINATION_URL
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogRecordingProcessingRetryPayloadImpl
    implements CallLogRecordingProcessingRetryPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_RECORDING_NAME = "recordingName";

  private OptionalValue<String> recordingName;

  public static final String JSON_PROPERTY_DESTINATION_URL = "destinationUrl";

  private OptionalValue<String> destinationUrl;

  public CallLogRecordingProcessingRetryPayloadImpl() {}

  protected CallLogRecordingProcessingRetryPayloadImpl(
      OptionalValue<String> recordingName, OptionalValue<String> destinationUrl) {
    this.recordingName = recordingName;
    this.destinationUrl = destinationUrl;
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

  @JsonIgnore
  public String getDestinationUrl() {
    return destinationUrl.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESTINATION_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> destinationUrl() {
    return destinationUrl;
  }

  /** Return true if this CallLogRecordingProcessingRetryPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogRecordingProcessingRetryPayloadImpl callLogRecordingProcessingRetryPayload =
        (CallLogRecordingProcessingRetryPayloadImpl) o;
    return Objects.equals(this.recordingName, callLogRecordingProcessingRetryPayload.recordingName)
        && Objects.equals(
            this.destinationUrl, callLogRecordingProcessingRetryPayload.destinationUrl);
  }

  @Override
  public int hashCode() {
    return Objects.hash(recordingName, destinationUrl);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogRecordingProcessingRetryPayloadImpl {\n");
    sb.append("    recordingName: ").append(toIndentedString(recordingName)).append("\n");
    sb.append("    destinationUrl: ").append(toIndentedString(destinationUrl)).append("\n");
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
  static class Builder implements CallLogRecordingProcessingRetryPayload.Builder {
    OptionalValue<String> recordingName = OptionalValue.empty();
    OptionalValue<String> destinationUrl = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_RECORDING_NAME, required = true)
    public Builder setRecordingName(String recordingName) {
      this.recordingName = OptionalValue.of(recordingName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_DESTINATION_URL, required = true)
    public Builder setDestinationUrl(String destinationUrl) {
      this.destinationUrl = OptionalValue.of(destinationUrl);
      return this;
    }

    public CallLogRecordingProcessingRetryPayload build() {
      return new CallLogRecordingProcessingRetryPayloadImpl(recordingName, destinationUrl);
    }
  }
}
