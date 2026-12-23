package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogHangupRequestedPayloadImpl.JSON_PROPERTY_CALL_NAME})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogHangupRequestedPayloadImpl implements CallLogHangupRequestedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CALL_NAME = "callName";

  private OptionalValue<String> callName;

  public CallLogHangupRequestedPayloadImpl() {}

  protected CallLogHangupRequestedPayloadImpl(OptionalValue<String> callName) {
    this.callName = callName;
  }

  @JsonIgnore
  public String getCallName() {
    return callName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> callName() {
    return callName;
  }

  /** Return true if this CallLogHangupRequestedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogHangupRequestedPayloadImpl callLogHangupRequestedPayload =
        (CallLogHangupRequestedPayloadImpl) o;
    return Objects.equals(this.callName, callLogHangupRequestedPayload.callName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogHangupRequestedPayloadImpl {\n");
    sb.append("    callName: ").append(toIndentedString(callName)).append("\n");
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
  static class Builder implements CallLogHangupRequestedPayload.Builder {
    OptionalValue<String> callName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_CALL_NAME, required = true)
    public Builder setCallName(String callName) {
      this.callName = OptionalValue.of(callName);
      return this;
    }

    public CallLogHangupRequestedPayload build() {
      return new CallLogHangupRequestedPayloadImpl(callName);
    }
  }
}
