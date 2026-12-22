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
  CallLogRecordingDeliveryFailedPayloadImpl.JSON_PROPERTY_RECORDING_NAME,
  CallLogRecordingDeliveryFailedPayloadImpl.JSON_PROPERTY_DESTINATION_URL,
  CallLogRecordingDeliveryFailedPayloadImpl.JSON_PROPERTY_MESSAGE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogRecordingDeliveryFailedPayloadImpl
    implements CallLogRecordingDeliveryFailedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_RECORDING_NAME = "recordingName";

  private OptionalValue<String> recordingName;

  public static final String JSON_PROPERTY_DESTINATION_URL = "destinationUrl";

  private OptionalValue<String> destinationUrl;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public CallLogRecordingDeliveryFailedPayloadImpl() {}

  protected CallLogRecordingDeliveryFailedPayloadImpl(
      OptionalValue<String> recordingName,
      OptionalValue<String> destinationUrl,
      OptionalValue<String> message) {
    this.recordingName = recordingName;
    this.destinationUrl = destinationUrl;
    this.message = message;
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

  @JsonIgnore
  public String getMessage() {
    return message.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> message() {
    return message;
  }

  /** Return true if this CallLogRecordingDeliveryFailedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogRecordingDeliveryFailedPayloadImpl callLogRecordingDeliveryFailedPayload =
        (CallLogRecordingDeliveryFailedPayloadImpl) o;
    return Objects.equals(this.recordingName, callLogRecordingDeliveryFailedPayload.recordingName)
        && Objects.equals(this.destinationUrl, callLogRecordingDeliveryFailedPayload.destinationUrl)
        && Objects.equals(this.message, callLogRecordingDeliveryFailedPayload.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(recordingName, destinationUrl, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogRecordingDeliveryFailedPayloadImpl {\n");
    sb.append("    recordingName: ").append(toIndentedString(recordingName)).append("\n");
    sb.append("    destinationUrl: ").append(toIndentedString(destinationUrl)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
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
  static class Builder implements CallLogRecordingDeliveryFailedPayload.Builder {
    OptionalValue<String> recordingName = OptionalValue.empty();
    OptionalValue<String> destinationUrl = OptionalValue.empty();
    OptionalValue<String> message = OptionalValue.empty();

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

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    public CallLogRecordingDeliveryFailedPayload build() {
      return new CallLogRecordingDeliveryFailedPayloadImpl(recordingName, destinationUrl, message);
    }
  }
}
