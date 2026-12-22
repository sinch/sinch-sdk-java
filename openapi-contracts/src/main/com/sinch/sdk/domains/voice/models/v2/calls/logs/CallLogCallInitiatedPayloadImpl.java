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
  CallLogCallInitiatedPayloadImpl.JSON_PROPERTY_CALL_TYPE,
  CallLogCallInitiatedPayloadImpl.JSON_PROPERTY_FROM,
  CallLogCallInitiatedPayloadImpl.JSON_PROPERTY_TO,
  CallLogCallInitiatedPayloadImpl.JSON_PROPERTY_CALL_NAME
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallInitiatedPayloadImpl implements CallLogCallInitiatedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CALL_TYPE = "callType";

  private OptionalValue<CallLogCallType> callType;

  public static final String JSON_PROPERTY_FROM = "from";

  private OptionalValue<String> from;

  public static final String JSON_PROPERTY_TO = "to";

  private OptionalValue<String> to;

  public static final String JSON_PROPERTY_CALL_NAME = "callName";

  private OptionalValue<String> callName;

  public CallLogCallInitiatedPayloadImpl() {}

  protected CallLogCallInitiatedPayloadImpl(
      OptionalValue<CallLogCallType> callType,
      OptionalValue<String> from,
      OptionalValue<String> to,
      OptionalValue<String> callName) {
    this.callType = callType;
    this.from = from;
    this.to = to;
    this.callName = callName;
  }

  @JsonIgnore
  public CallLogCallType getCallType() {
    return callType.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogCallType> callType() {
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

  @JsonIgnore
  public String getCallName() {
    return callName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> callName() {
    return callName;
  }

  /** Return true if this CallLogCallInitiatedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallInitiatedPayloadImpl callLogCallInitiatedPayload =
        (CallLogCallInitiatedPayloadImpl) o;
    return Objects.equals(this.callType, callLogCallInitiatedPayload.callType)
        && Objects.equals(this.from, callLogCallInitiatedPayload.from)
        && Objects.equals(this.to, callLogCallInitiatedPayload.to)
        && Objects.equals(this.callName, callLogCallInitiatedPayload.callName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callType, from, to, callName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallInitiatedPayloadImpl {\n");
    sb.append("    callType: ").append(toIndentedString(callType)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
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
  static class Builder implements CallLogCallInitiatedPayload.Builder {
    OptionalValue<CallLogCallType> callType = OptionalValue.empty();
    OptionalValue<String> from = OptionalValue.empty();
    OptionalValue<String> to = OptionalValue.empty();
    OptionalValue<String> callName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_CALL_TYPE, required = true)
    public Builder setCallType(CallLogCallType callType) {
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

    @JsonProperty(value = JSON_PROPERTY_CALL_NAME, required = true)
    public Builder setCallName(String callName) {
      this.callName = OptionalValue.of(callName);
      return this;
    }

    public CallLogCallInitiatedPayload build() {
      return new CallLogCallInitiatedPayloadImpl(callType, from, to, callName);
    }
  }
}
