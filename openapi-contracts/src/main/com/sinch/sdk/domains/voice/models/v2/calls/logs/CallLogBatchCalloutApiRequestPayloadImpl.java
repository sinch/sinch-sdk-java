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
  CallLogBatchCalloutApiRequestPayloadImpl.JSON_PROPERTY_TTL_SECONDS,
  CallLogBatchCalloutApiRequestPayloadImpl.JSON_PROPERTY_REQUESTED_CPS,
  CallLogBatchCalloutApiRequestPayloadImpl.JSON_PROPERTY_BODY
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogBatchCalloutApiRequestPayloadImpl
    implements CallLogBatchCalloutApiRequestPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_TTL_SECONDS = "ttlSeconds";

  private OptionalValue<Integer> ttlSeconds;

  public static final String JSON_PROPERTY_REQUESTED_CPS = "requestedCps";

  private OptionalValue<Integer> requestedCps;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public CallLogBatchCalloutApiRequestPayloadImpl() {}

  protected CallLogBatchCalloutApiRequestPayloadImpl(
      OptionalValue<Integer> ttlSeconds,
      OptionalValue<Integer> requestedCps,
      OptionalValue<String> body) {
    this.ttlSeconds = ttlSeconds;
    this.requestedCps = requestedCps;
    this.body = body;
  }

  @JsonIgnore
  public Integer getTtlSeconds() {
    return ttlSeconds.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TTL_SECONDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> ttlSeconds() {
    return ttlSeconds;
  }

  @JsonIgnore
  public Integer getRequestedCps() {
    return requestedCps.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REQUESTED_CPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> requestedCps() {
    return requestedCps;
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

  /** Return true if this CallLogBatchCalloutApiRequestPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogBatchCalloutApiRequestPayloadImpl callLogBatchCalloutApiRequestPayload =
        (CallLogBatchCalloutApiRequestPayloadImpl) o;
    return Objects.equals(this.ttlSeconds, callLogBatchCalloutApiRequestPayload.ttlSeconds)
        && Objects.equals(this.requestedCps, callLogBatchCalloutApiRequestPayload.requestedCps)
        && Objects.equals(this.body, callLogBatchCalloutApiRequestPayload.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ttlSeconds, requestedCps, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogBatchCalloutApiRequestPayloadImpl {\n");
    sb.append("    ttlSeconds: ").append(toIndentedString(ttlSeconds)).append("\n");
    sb.append("    requestedCps: ").append(toIndentedString(requestedCps)).append("\n");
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
  static class Builder implements CallLogBatchCalloutApiRequestPayload.Builder {
    OptionalValue<Integer> ttlSeconds = OptionalValue.empty();
    OptionalValue<Integer> requestedCps = OptionalValue.empty();
    OptionalValue<String> body = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_TTL_SECONDS, required = true)
    public Builder setTtlSeconds(Integer ttlSeconds) {
      this.ttlSeconds = OptionalValue.of(ttlSeconds);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_REQUESTED_CPS, required = true)
    public Builder setRequestedCps(Integer requestedCps) {
      this.requestedCps = OptionalValue.of(requestedCps);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    public CallLogBatchCalloutApiRequestPayload build() {
      return new CallLogBatchCalloutApiRequestPayloadImpl(ttlSeconds, requestedCps, body);
    }
  }
}
