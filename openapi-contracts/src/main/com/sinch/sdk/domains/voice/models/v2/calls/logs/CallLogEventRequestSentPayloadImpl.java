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
  CallLogEventRequestSentPayloadImpl.JSON_PROPERTY_EVENT_NAME,
  CallLogEventRequestSentPayloadImpl.JSON_PROPERTY_URL,
  CallLogEventRequestSentPayloadImpl.JSON_PROPERTY_BODY
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogEventRequestSentPayloadImpl implements CallLogEventRequestSentPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_EVENT_NAME = "webhookName";

  private OptionalValue<String> eventName;

  public static final String JSON_PROPERTY_URL = "url";

  private OptionalValue<String> url;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public CallLogEventRequestSentPayloadImpl() {}

  protected CallLogEventRequestSentPayloadImpl(
      OptionalValue<String> eventName, OptionalValue<String> url, OptionalValue<String> body) {
    this.eventName = eventName;
    this.url = url;
    this.body = body;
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
  public String getUrl() {
    return url.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> url() {
    return url;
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

  /** Return true if this CallLogEventRequestSentPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogEventRequestSentPayloadImpl callLogEventRequestSentPayload =
        (CallLogEventRequestSentPayloadImpl) o;
    return Objects.equals(this.eventName, callLogEventRequestSentPayload.eventName)
        && Objects.equals(this.url, callLogEventRequestSentPayload.url)
        && Objects.equals(this.body, callLogEventRequestSentPayload.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventName, url, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogEventRequestSentPayloadImpl {\n");
    sb.append("    eventName: ").append(toIndentedString(eventName)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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
  static class Builder implements CallLogEventRequestSentPayload.Builder {
    OptionalValue<String> eventName = OptionalValue.empty();
    OptionalValue<String> url = OptionalValue.empty();
    OptionalValue<String> body = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_EVENT_NAME, required = true)
    public Builder setEventName(String eventName) {
      this.eventName = OptionalValue.of(eventName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_URL, required = true)
    public Builder setUrl(String url) {
      this.url = OptionalValue.of(url);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    public CallLogEventRequestSentPayload build() {
      return new CallLogEventRequestSentPayloadImpl(eventName, url, body);
    }
  }
}
