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
  RecordingAzureDestinationImpl.JSON_PROPERTY_URL,
  RecordingAzureDestinationImpl.JSON_PROPERTY_CREDENTIALS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingAzureDestinationImpl implements RecordingAzureDestination {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_URL = "url";

  private OptionalValue<String> url;

  public static final String JSON_PROPERTY_CREDENTIALS = "credentials";

  private OptionalValue<RecordingAzureCredentials> credentials;

  public RecordingAzureDestinationImpl() {}

  protected RecordingAzureDestinationImpl(
      OptionalValue<String> url, OptionalValue<RecordingAzureCredentials> credentials) {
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
  public RecordingAzureCredentials getCredentials() {
    return credentials.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CREDENTIALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingAzureCredentials> credentials() {
    return credentials;
  }

  /** Return true if this RecordingAzureDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingAzureDestinationImpl recordingAzureDestination = (RecordingAzureDestinationImpl) o;
    return Objects.equals(this.url, recordingAzureDestination.url)
        && Objects.equals(this.credentials, recordingAzureDestination.credentials);
  }

  @Override
  public int hashCode() {
    return Objects.hash(url, credentials);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingAzureDestinationImpl {\n");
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
  static class Builder implements RecordingAzureDestination.Builder {
    OptionalValue<String> url = OptionalValue.empty();
    OptionalValue<RecordingAzureCredentials> credentials = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_URL, required = true)
    public Builder setUrl(String url) {
      this.url = OptionalValue.of(url);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_CREDENTIALS, required = true)
    public Builder setCredentials(RecordingAzureCredentials credentials) {
      this.credentials = OptionalValue.of(credentials);
      return this;
    }

    public RecordingAzureDestination build() {
      return new RecordingAzureDestinationImpl(url, credentials);
    }
  }
}
