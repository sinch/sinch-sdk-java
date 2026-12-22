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
  CallLogEventProcessingFailedPayloadImpl.JSON_PROPERTY_EVENT_NAME,
  CallLogEventProcessingFailedPayloadImpl.JSON_PROPERTY_MESSAGE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogEventProcessingFailedPayloadImpl
    implements CallLogEventProcessingFailedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_EVENT_NAME = "webhookName";

  private OptionalValue<String> eventName;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public CallLogEventProcessingFailedPayloadImpl() {}

  protected CallLogEventProcessingFailedPayloadImpl(
      OptionalValue<String> eventName, OptionalValue<String> message) {
    this.eventName = eventName;
    this.message = message;
  }

  @JsonIgnore
  public String getEventName() {
    return eventName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EVENT_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> eventName() {
    return eventName;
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

  /** Return true if this CallLogEventProcessingFailedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogEventProcessingFailedPayloadImpl callLogEventProcessingFailedPayload =
        (CallLogEventProcessingFailedPayloadImpl) o;
    return Objects.equals(this.eventName, callLogEventProcessingFailedPayload.eventName)
        && Objects.equals(this.message, callLogEventProcessingFailedPayload.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventName, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogEventProcessingFailedPayloadImpl {\n");
    sb.append("    eventName: ").append(toIndentedString(eventName)).append("\n");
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
  static class Builder implements CallLogEventProcessingFailedPayload.Builder {
    OptionalValue<String> eventName = OptionalValue.empty();
    OptionalValue<String> message = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_EVENT_NAME, required = true)
    public Builder setEventName(String eventName) {
      this.eventName = OptionalValue.of(eventName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    public CallLogEventProcessingFailedPayload build() {
      return new CallLogEventProcessingFailedPayloadImpl(eventName, message);
    }
  }
}
