package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({
  RecordingGcpDestinationImpl.JSON_PROPERTY_URL,
  RecordingGcpDestinationImpl.JSON_PROPERTY_CREDENTIALS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingGcpDestinationImpl implements RecordingGcpDestination {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_URL = "url";

  private OptionalValue<String> url;

  public static final String JSON_PROPERTY_CREDENTIALS = "credentials";

  private OptionalValue<RecordingGcpCredentials> credentials;

  public RecordingGcpDestinationImpl() {}

  protected RecordingGcpDestinationImpl(
      OptionalValue<String> url, OptionalValue<RecordingGcpCredentials> credentials) {
    this.url = url;
    this.credentials = credentials;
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
  public RecordingGcpCredentials getCredentials() {
    return credentials.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CREDENTIALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingGcpCredentials> credentials() {
    return credentials;
  }

  /** Return true if this RecordingGcpDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingGcpDestinationImpl recordingGcpDestination = (RecordingGcpDestinationImpl) o;
    return Objects.equals(this.url, recordingGcpDestination.url)
        && Objects.equals(this.credentials, recordingGcpDestination.credentials);
  }

  @Override
  public int hashCode() {
    return Objects.hash(url, credentials);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingGcpDestinationImpl {\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    credentials: ").append(toIndentedString(credentials)).append("\n");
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
  static class Builder implements RecordingGcpDestination.Builder {
    OptionalValue<String> url = OptionalValue.empty();
    OptionalValue<RecordingGcpCredentials> credentials = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_URL, required = true)
    public Builder setUrl(String url) {
      this.url = OptionalValue.of(url);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_CREDENTIALS, required = true)
    public Builder setCredentials(RecordingGcpCredentials credentials) {
      this.credentials = OptionalValue.of(credentials);
      return this;
    }

    public RecordingGcpDestination build() {
      return new RecordingGcpDestinationImpl(url, credentials);
    }
  }
}
