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
  CallLogEventResponseReceivedPayloadImpl.JSON_PROPERTY_EVENT_NAME,
  CallLogEventResponseReceivedPayloadImpl.JSON_PROPERTY_BODY,
  CallLogEventResponseReceivedPayloadImpl.JSON_PROPERTY_RESPONSE_TIME_MS,
  CallLogEventResponseReceivedPayloadImpl.JSON_PROPERTY_RESPONSE_CODE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogEventResponseReceivedPayloadImpl
    implements CallLogEventResponseReceivedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_EVENT_NAME = "webhookName";

  private OptionalValue<String> eventName;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public static final String JSON_PROPERTY_RESPONSE_TIME_MS = "responseTimeMs";

  private OptionalValue<Integer> responseTimeMs;

  public static final String JSON_PROPERTY_RESPONSE_CODE = "responseCode";

  private OptionalValue<Integer> responseCode;

  public CallLogEventResponseReceivedPayloadImpl() {}

  protected CallLogEventResponseReceivedPayloadImpl(
      OptionalValue<String> eventName,
      OptionalValue<String> body,
      OptionalValue<Integer> responseTimeMs,
      OptionalValue<Integer> responseCode) {
    this.eventName = eventName;
    this.body = body;
    this.responseTimeMs = responseTimeMs;
    this.responseCode = responseCode;
  }

  @JsonIgnore
  public String getEventName() {
    return eventName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EVENT_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> eventName() {
    return eventName;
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

  /** Return true if this CallLogEventResponseReceivedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogEventResponseReceivedPayloadImpl callLogEventResponseReceivedPayload =
        (CallLogEventResponseReceivedPayloadImpl) o;
    return Objects.equals(this.eventName, callLogEventResponseReceivedPayload.eventName)
        && Objects.equals(this.body, callLogEventResponseReceivedPayload.body)
        && Objects.equals(this.responseTimeMs, callLogEventResponseReceivedPayload.responseTimeMs)
        && Objects.equals(this.responseCode, callLogEventResponseReceivedPayload.responseCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventName, body, responseTimeMs, responseCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogEventResponseReceivedPayloadImpl {\n");
    sb.append("    eventName: ").append(toIndentedString(eventName)).append("\n");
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
  static class Builder implements CallLogEventResponseReceivedPayload.Builder {
    OptionalValue<String> eventName = OptionalValue.empty();
    OptionalValue<String> body = OptionalValue.empty();
    OptionalValue<Integer> responseTimeMs = OptionalValue.empty();
    OptionalValue<Integer> responseCode = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_EVENT_NAME, required = true)
    public Builder setEventName(String eventName) {
      this.eventName = OptionalValue.of(eventName);
      return this;
    }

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

    public CallLogEventResponseReceivedPayload build() {
      return new CallLogEventResponseReceivedPayloadImpl(
          eventName, body, responseTimeMs, responseCode);
    }
  }
}
