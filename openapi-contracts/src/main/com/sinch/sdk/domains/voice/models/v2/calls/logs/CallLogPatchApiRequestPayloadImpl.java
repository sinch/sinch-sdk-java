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
  CallLogPatchApiRequestPayloadImpl.JSON_PROPERTY_CALL_NAME,
  CallLogPatchApiRequestPayloadImpl.JSON_PROPERTY_CALL_ID,
  CallLogPatchApiRequestPayloadImpl.JSON_PROPERTY_BODY
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogPatchApiRequestPayloadImpl implements CallLogPatchApiRequestPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CALL_NAME = "callName";

  private OptionalValue<String> callName;

  public static final String JSON_PROPERTY_CALL_ID = "callId";

  private OptionalValue<String> callId;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public CallLogPatchApiRequestPayloadImpl() {}

  protected CallLogPatchApiRequestPayloadImpl(
      OptionalValue<String> callName, OptionalValue<String> callId, OptionalValue<String> body) {
    this.callName = callName;
    this.callId = callId;
    this.body = body;
  }

  @JsonIgnore
  public String getCallName() {
    return callName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> callName() {
    return callName;
  }

  @JsonIgnore
  public String getCallId() {
    return callId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> callId() {
    return callId;
  }

  @JsonIgnore
  public String getBody() {
    return body.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_BODY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> body() {
    return body;
  }

  /** Return true if this CallLogPatchApiRequestPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogPatchApiRequestPayloadImpl callLogPatchApiRequestPayload =
        (CallLogPatchApiRequestPayloadImpl) o;
    return Objects.equals(this.callName, callLogPatchApiRequestPayload.callName)
        && Objects.equals(this.callId, callLogPatchApiRequestPayload.callId)
        && Objects.equals(this.body, callLogPatchApiRequestPayload.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callName, callId, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogPatchApiRequestPayloadImpl {\n");
    sb.append("    callName: ").append(toIndentedString(callName)).append("\n");
    sb.append("    callId: ").append(toIndentedString(callId)).append("\n");
    sb.append("    body: ").append(toIndentedString(body)).append("\n");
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
  static class Builder implements CallLogPatchApiRequestPayload.Builder {
    OptionalValue<String> callName = OptionalValue.empty();
    OptionalValue<String> callId = OptionalValue.empty();
    OptionalValue<String> body = OptionalValue.empty();

    @JsonProperty(JSON_PROPERTY_CALL_NAME)
    public Builder setCallName(String callName) {
      this.callName = OptionalValue.of(callName);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CALL_ID)
    public Builder setCallId(String callId) {
      this.callId = OptionalValue.of(callId);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    public CallLogPatchApiRequestPayload build() {
      return new CallLogPatchApiRequestPayloadImpl(callName, callId, body);
    }
  }
}
