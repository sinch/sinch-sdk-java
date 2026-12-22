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
  CallLogExternalMediaPlaybackFailedPayloadImpl.JSON_PROPERTY_MESSAGE_NAME,
  CallLogExternalMediaPlaybackFailedPayloadImpl.JSON_PROPERTY_MESSAGE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogExternalMediaPlaybackFailedPayloadImpl
    implements CallLogExternalMediaPlaybackFailedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE_NAME = "messageName";

  private OptionalValue<String> messageName;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public CallLogExternalMediaPlaybackFailedPayloadImpl() {}

  protected CallLogExternalMediaPlaybackFailedPayloadImpl(
      OptionalValue<String> messageName, OptionalValue<String> message) {
    this.messageName = messageName;
    this.message = message;
  }

  @JsonIgnore
  public String getMessageName() {
    return messageName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> messageName() {
    return messageName;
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

  /** Return true if this CallLogExternalMediaPlaybackFailedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogExternalMediaPlaybackFailedPayloadImpl callLogExternalMediaPlaybackFailedPayload =
        (CallLogExternalMediaPlaybackFailedPayloadImpl) o;
    return Objects.equals(this.messageName, callLogExternalMediaPlaybackFailedPayload.messageName)
        && Objects.equals(this.message, callLogExternalMediaPlaybackFailedPayload.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messageName, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogExternalMediaPlaybackFailedPayloadImpl {\n");
    sb.append("    messageName: ").append(toIndentedString(messageName)).append("\n");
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
  static class Builder implements CallLogExternalMediaPlaybackFailedPayload.Builder {
    OptionalValue<String> messageName = OptionalValue.empty();
    OptionalValue<String> message = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MESSAGE_NAME, required = true)
    public Builder setMessageName(String messageName) {
      this.messageName = OptionalValue.of(messageName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    public CallLogExternalMediaPlaybackFailedPayload build() {
      return new CallLogExternalMediaPlaybackFailedPayloadImpl(messageName, message);
    }
  }
}
