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
  CallLogBatchCalloutApiResponsePayloadImpl.JSON_PROPERTY_BODY,
  CallLogBatchCalloutApiResponsePayloadImpl.JSON_PROPERTY_RESPONSE_TIME_MS,
  CallLogBatchCalloutApiResponsePayloadImpl.JSON_PROPERTY_RESPONSE_CODE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogBatchCalloutApiResponsePayloadImpl
    implements CallLogBatchCalloutApiResponsePayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public static final String JSON_PROPERTY_RESPONSE_TIME_MS = "responseTimeMs";

  private OptionalValue<Integer> responseTimeMs;

  public static final String JSON_PROPERTY_RESPONSE_CODE = "responseCode";

  private OptionalValue<Integer> responseCode;

  public CallLogBatchCalloutApiResponsePayloadImpl() {}

  protected CallLogBatchCalloutApiResponsePayloadImpl(
      OptionalValue<String> body,
      OptionalValue<Integer> responseTimeMs,
      OptionalValue<Integer> responseCode) {
    this.body = body;
    this.responseTimeMs = responseTimeMs;
    this.responseCode = responseCode;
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
  public Integer getResponseTimeMs() {
    return responseTimeMs.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RESPONSE_TIME_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> responseTimeMs() {
    return responseTimeMs;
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

  /** Return true if this CallLogBatchCalloutApiResponsePayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogBatchCalloutApiResponsePayloadImpl callLogBatchCalloutApiResponsePayload =
        (CallLogBatchCalloutApiResponsePayloadImpl) o;
    return Objects.equals(this.body, callLogBatchCalloutApiResponsePayload.body)
        && Objects.equals(this.responseTimeMs, callLogBatchCalloutApiResponsePayload.responseTimeMs)
        && Objects.equals(this.responseCode, callLogBatchCalloutApiResponsePayload.responseCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(body, responseTimeMs, responseCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogBatchCalloutApiResponsePayloadImpl {\n");
    sb.append("    body: ").append(toIndentedString(body)).append("\n");
    sb.append("    responseTimeMs: ").append(toIndentedString(responseTimeMs)).append("\n");
    sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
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
  static class Builder implements CallLogBatchCalloutApiResponsePayload.Builder {
    OptionalValue<String> body = OptionalValue.empty();
    OptionalValue<Integer> responseTimeMs = OptionalValue.empty();
    OptionalValue<Integer> responseCode = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_RESPONSE_TIME_MS, required = true)
    public Builder setResponseTimeMs(Integer responseTimeMs) {
      this.responseTimeMs = OptionalValue.of(responseTimeMs);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_RESPONSE_CODE, required = true)
    public Builder setResponseCode(Integer responseCode) {
      this.responseCode = OptionalValue.of(responseCode);
      return this;
    }

    public CallLogBatchCalloutApiResponsePayload build() {
      return new CallLogBatchCalloutApiResponsePayloadImpl(body, responseTimeMs, responseCode);
    }
  }
}
