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
  CallLogCallIncomingPayloadImpl.JSON_PROPERTY_CALL_TYPE,
  CallLogCallIncomingPayloadImpl.JSON_PROPERTY_FROM,
  CallLogCallIncomingPayloadImpl.JSON_PROPERTY_TO
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallIncomingPayloadImpl implements CallLogCallIncomingPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CALL_TYPE = "callType";

  private OptionalValue<CallLogIncomingCallType> callType;

  public static final String JSON_PROPERTY_FROM = "from";

  private OptionalValue<String> from;

  public static final String JSON_PROPERTY_TO = "to";

  private OptionalValue<String> to;

  public CallLogCallIncomingPayloadImpl() {}

  protected CallLogCallIncomingPayloadImpl(
      OptionalValue<CallLogIncomingCallType> callType,
      OptionalValue<String> from,
      OptionalValue<String> to) {
    this.callType = callType;
    this.from = from;
    this.to = to;
  }

  @JsonIgnore
  public CallLogIncomingCallType getCallType() {
    return callType.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogIncomingCallType> callType() {
    return callType;
  }

  @JsonIgnore
  public String getFrom() {
    return from.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> from() {
    return from;
  }

  @JsonIgnore
  public String getTo() {
    return to.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TO)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> to() {
    return to;
  }

  /** Return true if this CallLogCallIncomingPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallIncomingPayloadImpl callLogCallIncomingPayload = (CallLogCallIncomingPayloadImpl) o;
    return Objects.equals(this.callType, callLogCallIncomingPayload.callType)
        && Objects.equals(this.from, callLogCallIncomingPayload.from)
        && Objects.equals(this.to, callLogCallIncomingPayload.to);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callType, from, to);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallIncomingPayloadImpl {\n");
    sb.append("    callType: ").append(toIndentedString(callType)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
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
  static class Builder implements CallLogCallIncomingPayload.Builder {
    OptionalValue<CallLogIncomingCallType> callType = OptionalValue.empty();
    OptionalValue<String> from = OptionalValue.empty();
    OptionalValue<String> to = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_CALL_TYPE, required = true)
    public Builder setCallType(CallLogIncomingCallType callType) {
      this.callType = OptionalValue.of(callType);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_FROM, required = true)
    public Builder setFrom(String from) {
      this.from = OptionalValue.of(from);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TO, required = true)
    public Builder setTo(String to) {
      this.to = OptionalValue.of(to);
      return this;
    }

    public CallLogCallIncomingPayload build() {
      return new CallLogCallIncomingPayloadImpl(callType, from, to);
    }
  }
}
