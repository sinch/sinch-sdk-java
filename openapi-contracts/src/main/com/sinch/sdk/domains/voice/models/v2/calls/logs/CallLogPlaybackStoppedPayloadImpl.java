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
  CallLogPlaybackStoppedPayloadImpl.JSON_PROPERTY_MESSAGE_NAMES,
  CallLogPlaybackStoppedPayloadImpl.JSON_PROPERTY_FLAGS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogPlaybackStoppedPayloadImpl implements CallLogPlaybackStoppedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE_NAMES = "messageNames";

  private OptionalValue<String> messageNames;

  public static final String JSON_PROPERTY_FLAGS = "flags";

  private OptionalValue<String> flags;

  public CallLogPlaybackStoppedPayloadImpl() {}

  protected CallLogPlaybackStoppedPayloadImpl(
      OptionalValue<String> messageNames, OptionalValue<String> flags) {
    this.messageNames = messageNames;
    this.flags = flags;
  }

  @JsonIgnore
  public String getMessageNames() {
    return messageNames.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE_NAMES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> messageNames() {
    return messageNames;
  }

  @JsonIgnore
  public String getFlags() {
    return flags.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FLAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> flags() {
    return flags;
  }

  /** Return true if this CallLogPlaybackStoppedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogPlaybackStoppedPayloadImpl callLogPlaybackStoppedPayload =
        (CallLogPlaybackStoppedPayloadImpl) o;
    return Objects.equals(this.messageNames, callLogPlaybackStoppedPayload.messageNames)
        && Objects.equals(this.flags, callLogPlaybackStoppedPayload.flags);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messageNames, flags);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogPlaybackStoppedPayloadImpl {\n");
    sb.append("    messageNames: ").append(toIndentedString(messageNames)).append("\n");
    sb.append("    flags: ").append(toIndentedString(flags)).append("\n");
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
  static class Builder implements CallLogPlaybackStoppedPayload.Builder {
    OptionalValue<String> messageNames = OptionalValue.empty();
    OptionalValue<String> flags = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MESSAGE_NAMES, required = true)
    public Builder setMessageNames(String messageNames) {
      this.messageNames = OptionalValue.of(messageNames);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_FLAGS, required = true)
    public Builder setFlags(String flags) {
      this.flags = OptionalValue.of(flags);
      return this;
    }

    public CallLogPlaybackStoppedPayload build() {
      return new CallLogPlaybackStoppedPayloadImpl(messageNames, flags);
    }
  }
}
