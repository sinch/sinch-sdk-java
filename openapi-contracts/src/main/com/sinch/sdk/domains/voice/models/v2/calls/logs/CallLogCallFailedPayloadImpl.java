package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.voice.models.v2.CallReason;
import java.util.Objects;

@JsonPropertyOrder({
  CallLogCallFailedPayloadImpl.JSON_PROPERTY_REASON,
  CallLogCallFailedPayloadImpl.JSON_PROPERTY_MESSAGE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallFailedPayloadImpl implements CallLogCallFailedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_REASON = "reason";

  private OptionalValue<CallReason> reason;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public CallLogCallFailedPayloadImpl() {}

  protected CallLogCallFailedPayloadImpl(
      OptionalValue<CallReason> reason, OptionalValue<String> message) {
    this.reason = reason;
    this.message = message;
  }

  @JsonIgnore
  public CallReason getReason() {
    return reason.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallReason> reason() {
    return reason;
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

  /** Return true if this CallLogCallFailedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallFailedPayloadImpl callLogCallFailedPayload = (CallLogCallFailedPayloadImpl) o;
    return Objects.equals(this.reason, callLogCallFailedPayload.reason)
        && Objects.equals(this.message, callLogCallFailedPayload.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reason, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallFailedPayloadImpl {\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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
  static class Builder implements CallLogCallFailedPayload.Builder {
    OptionalValue<CallReason> reason = OptionalValue.empty();
    OptionalValue<String> message = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_REASON, required = true)
    public Builder setReason(CallReason reason) {
      this.reason = OptionalValue.of(reason);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    public CallLogCallFailedPayload build() {
      return new CallLogCallFailedPayloadImpl(reason, message);
    }
  }
}
