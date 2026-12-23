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
  CallLogTtsPlaybackPayloadImpl.JSON_PROPERTY_MESSAGE_NAME,
  CallLogTtsPlaybackPayloadImpl.JSON_PROPERTY_TEXT,
  CallLogTtsPlaybackPayloadImpl.JSON_PROPERTY_VOICE_NAME
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogTtsPlaybackPayloadImpl implements CallLogTtsPlaybackPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE_NAME = "messageName";

  private OptionalValue<String> messageName;

  public static final String JSON_PROPERTY_TEXT = "text";

  private OptionalValue<String> text;

  public static final String JSON_PROPERTY_VOICE_NAME = "voiceName";

  private OptionalValue<String> voiceName;

  public CallLogTtsPlaybackPayloadImpl() {}

  protected CallLogTtsPlaybackPayloadImpl(
      OptionalValue<String> messageName,
      OptionalValue<String> text,
      OptionalValue<String> voiceName) {
    this.messageName = messageName;
    this.text = text;
    this.voiceName = voiceName;
  }

  @JsonIgnore
  public String getMessageName() {
    return messageName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> messageName() {
    return messageName;
  }

  @JsonIgnore
  public String getText() {
    return text.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TEXT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> text() {
    return text;
  }

  @JsonIgnore
  public String getVoiceName() {
    return voiceName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_VOICE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> voiceName() {
    return voiceName;
  }

  /** Return true if this CallLogTtsPlaybackPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogTtsPlaybackPayloadImpl callLogTtsPlaybackPayload = (CallLogTtsPlaybackPayloadImpl) o;
    return Objects.equals(this.messageName, callLogTtsPlaybackPayload.messageName)
        && Objects.equals(this.text, callLogTtsPlaybackPayload.text)
        && Objects.equals(this.voiceName, callLogTtsPlaybackPayload.voiceName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messageName, text, voiceName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogTtsPlaybackPayloadImpl {\n");
    sb.append("    messageName: ").append(toIndentedString(messageName)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    voiceName: ").append(toIndentedString(voiceName)).append("\n");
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
  static class Builder implements CallLogTtsPlaybackPayload.Builder {
    OptionalValue<String> messageName = OptionalValue.empty();
    OptionalValue<String> text = OptionalValue.empty();
    OptionalValue<String> voiceName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MESSAGE_NAME, required = true)
    public Builder setMessageName(String messageName) {
      this.messageName = OptionalValue.of(messageName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TEXT, required = true)
    public Builder setText(String text) {
      this.text = OptionalValue.of(text);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_VOICE_NAME, required = true)
    public Builder setVoiceName(String voiceName) {
      this.voiceName = OptionalValue.of(voiceName);
      return this;
    }

    public CallLogTtsPlaybackPayload build() {
      return new CallLogTtsPlaybackPayloadImpl(messageName, text, voiceName);
    }
  }
}
