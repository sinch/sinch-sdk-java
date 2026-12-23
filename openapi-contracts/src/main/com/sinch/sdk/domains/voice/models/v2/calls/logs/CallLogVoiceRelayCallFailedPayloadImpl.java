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
  CallLogVoiceRelayCallFailedPayloadImpl.JSON_PROPERTY_ENDPOINT,
  CallLogVoiceRelayCallFailedPayloadImpl.JSON_PROPERTY_MESSAGE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogVoiceRelayCallFailedPayloadImpl implements CallLogVoiceRelayCallFailedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";

  private OptionalValue<String> endpoint;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public CallLogVoiceRelayCallFailedPayloadImpl() {}

  protected CallLogVoiceRelayCallFailedPayloadImpl(
      OptionalValue<String> endpoint, OptionalValue<String> message) {
    this.endpoint = endpoint;
    this.message = message;
  }

  @JsonIgnore
  public String getEndpoint() {
    return endpoint.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ENDPOINT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> endpoint() {
    return endpoint;
  }

  @JsonIgnore
  public String getMessage() {
    return message.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> message() {
    return message;
  }

  /** Return true if this CallLogVoiceRelayCallFailedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogVoiceRelayCallFailedPayloadImpl callLogVoiceRelayCallFailedPayload =
        (CallLogVoiceRelayCallFailedPayloadImpl) o;
    return Objects.equals(this.endpoint, callLogVoiceRelayCallFailedPayload.endpoint)
        && Objects.equals(this.message, callLogVoiceRelayCallFailedPayload.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogVoiceRelayCallFailedPayloadImpl {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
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
  static class Builder implements CallLogVoiceRelayCallFailedPayload.Builder {
    OptionalValue<String> endpoint = OptionalValue.empty();
    OptionalValue<String> message = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ENDPOINT, required = true)
    public Builder setEndpoint(String endpoint) {
      this.endpoint = OptionalValue.of(endpoint);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    public CallLogVoiceRelayCallFailedPayload build() {
      return new CallLogVoiceRelayCallFailedPayloadImpl(endpoint, message);
    }
  }
}
