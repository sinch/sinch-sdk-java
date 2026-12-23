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
  CallLogExternalMediaDownloadedPayloadImpl.JSON_PROPERTY_MESSAGE_NAME,
  CallLogExternalMediaDownloadedPayloadImpl.JSON_PROPERTY_URL
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogExternalMediaDownloadedPayloadImpl
    implements CallLogExternalMediaDownloadedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE_NAME = "messageName";

  private OptionalValue<String> messageName;

  public static final String JSON_PROPERTY_URL = "url";

  private OptionalValue<String> url;

  public CallLogExternalMediaDownloadedPayloadImpl() {}

  protected CallLogExternalMediaDownloadedPayloadImpl(
      OptionalValue<String> messageName, OptionalValue<String> url) {
    this.messageName = messageName;
    this.url = url;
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
  public String getUrl() {
    return url.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> url() {
    return url;
  }

  /** Return true if this CallLogExternalMediaDownloadedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogExternalMediaDownloadedPayloadImpl callLogExternalMediaDownloadedPayload =
        (CallLogExternalMediaDownloadedPayloadImpl) o;
    return Objects.equals(this.messageName, callLogExternalMediaDownloadedPayload.messageName)
        && Objects.equals(this.url, callLogExternalMediaDownloadedPayload.url);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messageName, url);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogExternalMediaDownloadedPayloadImpl {\n");
    sb.append("    messageName: ").append(toIndentedString(messageName)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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
  static class Builder implements CallLogExternalMediaDownloadedPayload.Builder {
    OptionalValue<String> messageName = OptionalValue.empty();
    OptionalValue<String> url = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MESSAGE_NAME, required = true)
    public Builder setMessageName(String messageName) {
      this.messageName = OptionalValue.of(messageName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_URL, required = true)
    public Builder setUrl(String url) {
      this.url = OptionalValue.of(url);
      return this;
    }

    public CallLogExternalMediaDownloadedPayload build() {
      return new CallLogExternalMediaDownloadedPayloadImpl(messageName, url);
    }
  }
}
