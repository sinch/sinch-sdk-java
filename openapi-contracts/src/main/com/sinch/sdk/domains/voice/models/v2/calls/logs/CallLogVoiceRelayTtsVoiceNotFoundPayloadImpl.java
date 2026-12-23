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
  CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl.JSON_PROPERTY_ENDPOINT,
  CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl.JSON_PROPERTY_TTS_VOICE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl
    implements CallLogVoiceRelayTtsVoiceNotFoundPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";

  private OptionalValue<String> endpoint;

  public static final String JSON_PROPERTY_TTS_VOICE = "ttsVoice";

  private OptionalValue<String> ttsVoice;

  public CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl() {}

  protected CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl(
      OptionalValue<String> endpoint, OptionalValue<String> ttsVoice) {
    this.endpoint = endpoint;
    this.ttsVoice = ttsVoice;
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
  public String getTtsVoice() {
    return ttsVoice.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TTS_VOICE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> ttsVoice() {
    return ttsVoice;
  }

  /** Return true if this CallLogVoiceRelayTtsVoiceNotFoundPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl callLogVoiceRelayTtsVoiceNotFoundPayload =
        (CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl) o;
    return Objects.equals(this.endpoint, callLogVoiceRelayTtsVoiceNotFoundPayload.endpoint)
        && Objects.equals(this.ttsVoice, callLogVoiceRelayTtsVoiceNotFoundPayload.ttsVoice);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, ttsVoice);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    ttsVoice: ").append(toIndentedString(ttsVoice)).append("\n");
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
  static class Builder implements CallLogVoiceRelayTtsVoiceNotFoundPayload.Builder {
    OptionalValue<String> endpoint = OptionalValue.empty();
    OptionalValue<String> ttsVoice = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ENDPOINT, required = true)
    public Builder setEndpoint(String endpoint) {
      this.endpoint = OptionalValue.of(endpoint);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TTS_VOICE, required = true)
    public Builder setTtsVoice(String ttsVoice) {
      this.ttsVoice = OptionalValue.of(ttsVoice);
      return this;
    }

    public CallLogVoiceRelayTtsVoiceNotFoundPayload build() {
      return new CallLogVoiceRelayTtsVoiceNotFoundPayloadImpl(endpoint, ttsVoice);
    }
  }
}
