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
  CallLogCalloutApiResponsePayloadImpl.JSON_PROPERTY_BODY,
  CallLogCalloutApiResponsePayloadImpl.JSON_PROPERTY_RESPONSE_CODE,
  CallLogCalloutApiResponsePayloadImpl.JSON_PROPERTY_RESPONSE_TIME_MS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCalloutApiResponsePayloadImpl implements CallLogCalloutApiResponsePayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public static final String JSON_PROPERTY_RESPONSE_CODE = "responseCode";

  private OptionalValue<Integer> responseCode;

  public static final String JSON_PROPERTY_RESPONSE_TIME_MS = "responseTimeMs";

  private OptionalValue<Integer> responseTimeMs;

  public CallLogCalloutApiResponsePayloadImpl() {}

  protected CallLogCalloutApiResponsePayloadImpl(
      OptionalValue<String> body,
      OptionalValue<Integer> responseCode,
      OptionalValue<Integer> responseTimeMs) {
    this.body = body;
    this.responseCode = responseCode;
    this.responseTimeMs = responseTimeMs;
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

  @JsonIgnore
  public Integer getResponseCode() {
    return responseCode.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RESPONSE_CODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> responseCode() {
    return responseCode;
  }

  @JsonIgnore
  public Integer getResponseTimeMs() {
    return responseTimeMs.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RESPONSE_TIME_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> responseTimeMs() {
    return responseTimeMs;
  }

  /** Return true if this CallLogCalloutApiResponsePayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCalloutApiResponsePayloadImpl callLogCalloutApiResponsePayload =
        (CallLogCalloutApiResponsePayloadImpl) o;
    return Objects.equals(this.body, callLogCalloutApiResponsePayload.body)
        && Objects.equals(this.responseCode, callLogCalloutApiResponsePayload.responseCode)
        && Objects.equals(this.responseTimeMs, callLogCalloutApiResponsePayload.responseTimeMs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(body, responseCode, responseTimeMs);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCalloutApiResponsePayloadImpl {\n");
    sb.append("    body: ").append(toIndentedString(body)).append("\n");
    sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
    sb.append("    responseTimeMs: ").append(toIndentedString(responseTimeMs)).append("\n");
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
  static class Builder implements CallLogCalloutApiResponsePayload.Builder {
    OptionalValue<String> body = OptionalValue.empty();
    OptionalValue<Integer> responseCode = OptionalValue.empty();
    OptionalValue<Integer> responseTimeMs = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_RESPONSE_CODE, required = true)
    public Builder setResponseCode(Integer responseCode) {
      this.responseCode = OptionalValue.of(responseCode);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_RESPONSE_TIME_MS, required = true)
    public Builder setResponseTimeMs(Integer responseTimeMs) {
      this.responseTimeMs = OptionalValue.of(responseTimeMs);
      return this;
    }

    public CallLogCalloutApiResponsePayload build() {
      return new CallLogCalloutApiResponsePayloadImpl(body, responseCode, responseTimeMs);
    }
  }
}
