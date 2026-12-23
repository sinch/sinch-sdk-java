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
  CallLogVoiceRelayCallConnectedPayloadImpl.JSON_PROPERTY_ENDPOINT,
  CallLogVoiceRelayCallConnectedPayloadImpl.JSON_PROPERTY_TTS_VOICE,
  CallLogVoiceRelayCallConnectedPayloadImpl.JSON_PROPERTY_STT_LANGUAGE,
  CallLogVoiceRelayCallConnectedPayloadImpl.JSON_PROPERTY_ENABLE_INTERRUPTIONS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogVoiceRelayCallConnectedPayloadImpl
    implements CallLogVoiceRelayCallConnectedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";

  private OptionalValue<String> endpoint;

  public static final String JSON_PROPERTY_TTS_VOICE = "ttsVoice";

  private OptionalValue<String> ttsVoice;

  public static final String JSON_PROPERTY_STT_LANGUAGE = "sttLanguage";

  private OptionalValue<String> sttLanguage;

  public static final String JSON_PROPERTY_ENABLE_INTERRUPTIONS = "enableInterruptions";

  private OptionalValue<Boolean> enableInterruptions;

  public CallLogVoiceRelayCallConnectedPayloadImpl() {}

  protected CallLogVoiceRelayCallConnectedPayloadImpl(
      OptionalValue<String> endpoint,
      OptionalValue<String> ttsVoice,
      OptionalValue<String> sttLanguage,
      OptionalValue<Boolean> enableInterruptions) {
    this.endpoint = endpoint;
    this.ttsVoice = ttsVoice;
    this.sttLanguage = sttLanguage;
    this.enableInterruptions = enableInterruptions;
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

  @JsonIgnore
  public String getSttLanguage() {
    return sttLanguage.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_STT_LANGUAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> sttLanguage() {
    return sttLanguage;
  }

  @JsonIgnore
  public Boolean getEnableInterruptions() {
    return enableInterruptions.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ENABLE_INTERRUPTIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Boolean> enableInterruptions() {
    return enableInterruptions;
  }

  /** Return true if this CallLogVoiceRelayCallConnectedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogVoiceRelayCallConnectedPayloadImpl callLogVoiceRelayCallConnectedPayload =
        (CallLogVoiceRelayCallConnectedPayloadImpl) o;
    return Objects.equals(this.endpoint, callLogVoiceRelayCallConnectedPayload.endpoint)
        && Objects.equals(this.ttsVoice, callLogVoiceRelayCallConnectedPayload.ttsVoice)
        && Objects.equals(this.sttLanguage, callLogVoiceRelayCallConnectedPayload.sttLanguage)
        && Objects.equals(
            this.enableInterruptions, callLogVoiceRelayCallConnectedPayload.enableInterruptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, ttsVoice, sttLanguage, enableInterruptions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogVoiceRelayCallConnectedPayloadImpl {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    ttsVoice: ").append(toIndentedString(ttsVoice)).append("\n");
    sb.append("    sttLanguage: ").append(toIndentedString(sttLanguage)).append("\n");
    sb.append("    enableInterruptions: ")
        .append(toIndentedString(enableInterruptions))
        .append("\n");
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
  static class Builder implements CallLogVoiceRelayCallConnectedPayload.Builder {
    OptionalValue<String> endpoint = OptionalValue.empty();
    OptionalValue<String> ttsVoice = OptionalValue.empty();
    OptionalValue<String> sttLanguage = OptionalValue.empty();
    OptionalValue<Boolean> enableInterruptions = OptionalValue.empty();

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

    @JsonProperty(value = JSON_PROPERTY_STT_LANGUAGE, required = true)
    public Builder setSttLanguage(String sttLanguage) {
      this.sttLanguage = OptionalValue.of(sttLanguage);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_ENABLE_INTERRUPTIONS, required = true)
    public Builder setEnableInterruptions(Boolean enableInterruptions) {
      this.enableInterruptions = OptionalValue.of(enableInterruptions);
      return this;
    }

    public CallLogVoiceRelayCallConnectedPayload build() {
      return new CallLogVoiceRelayCallConnectedPayloadImpl(
          endpoint, ttsVoice, sttLanguage, enableInterruptions);
    }
  }
}
