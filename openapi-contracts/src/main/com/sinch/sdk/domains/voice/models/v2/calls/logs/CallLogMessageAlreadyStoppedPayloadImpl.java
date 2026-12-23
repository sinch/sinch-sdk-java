package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogMessageAlreadyStoppedPayloadImpl.JSON_PROPERTY_MESSAGE_NAME})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogMessageAlreadyStoppedPayloadImpl
    implements CallLogMessageAlreadyStoppedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE_NAME = "messageName";

  private OptionalValue<String> messageName;

  public CallLogMessageAlreadyStoppedPayloadImpl() {}

  protected CallLogMessageAlreadyStoppedPayloadImpl(OptionalValue<String> messageName) {
    this.messageName = messageName;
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

  /** Return true if this CallLogMessageAlreadyStoppedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogMessageAlreadyStoppedPayloadImpl callLogMessageAlreadyStoppedPayload =
        (CallLogMessageAlreadyStoppedPayloadImpl) o;
    return Objects.equals(this.messageName, callLogMessageAlreadyStoppedPayload.messageName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messageName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogMessageAlreadyStoppedPayloadImpl {\n");
    sb.append("    messageName: ").append(toIndentedString(messageName)).append("\n");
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
  static class Builder implements CallLogMessageAlreadyStoppedPayload.Builder {
    OptionalValue<String> messageName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MESSAGE_NAME, required = true)
    public Builder setMessageName(String messageName) {
      this.messageName = OptionalValue.of(messageName);
      return this;
    }

    public CallLogMessageAlreadyStoppedPayload build() {
      return new CallLogMessageAlreadyStoppedPayloadImpl(messageName);
    }
  }
}
