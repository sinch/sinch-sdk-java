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
  CallLogCallEndedPayloadImpl.JSON_PROPERTY_RESULT,
  CallLogCallEndedPayloadImpl.JSON_PROPERTY_REASON
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallEndedPayloadImpl implements CallLogCallEndedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_RESULT = "result";

  private OptionalValue<CallLogCallEndResult> result;

  public static final String JSON_PROPERTY_REASON = "reason";

  private OptionalValue<CallReason> reason;

  public CallLogCallEndedPayloadImpl() {}

  protected CallLogCallEndedPayloadImpl(
      OptionalValue<CallLogCallEndResult> result, OptionalValue<CallReason> reason) {
    this.result = result;
    this.reason = reason;
  }

  @JsonIgnore
  public CallLogCallEndResult getResult() {
    return result.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RESULT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogCallEndResult> result() {
    return result;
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

  /** Return true if this CallLogCallEndedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallEndedPayloadImpl callLogCallEndedPayload = (CallLogCallEndedPayloadImpl) o;
    return Objects.equals(this.result, callLogCallEndedPayload.result)
        && Objects.equals(this.reason, callLogCallEndedPayload.reason);
  }

  @Override
  public int hashCode() {
    return Objects.hash(result, reason);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallEndedPayloadImpl {\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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
  static class Builder implements CallLogCallEndedPayload.Builder {
    OptionalValue<CallLogCallEndResult> result = OptionalValue.empty();
    OptionalValue<CallReason> reason = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_RESULT, required = true)
    public Builder setResult(CallLogCallEndResult result) {
      this.result = OptionalValue.of(result);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_REASON, required = true)
    public Builder setReason(CallReason reason) {
      this.reason = OptionalValue.of(reason);
      return this;
    }

    public CallLogCallEndedPayload build() {
      return new CallLogCallEndedPayloadImpl(result, reason);
    }
  }
}
