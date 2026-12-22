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
  RecordingAwsDestinationImpl.JSON_PROPERTY_URL,
  RecordingAwsDestinationImpl.JSON_PROPERTY_CREDENTIALS,
  RecordingAwsDestinationImpl.JSON_PROPERTY_REGION
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingAwsDestinationImpl implements RecordingAwsDestination {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_URL = "url";

  private OptionalValue<String> url;

  public static final String JSON_PROPERTY_CREDENTIALS = "credentials";

  private OptionalValue<RecordingAwsCredentials> credentials;

  public static final String JSON_PROPERTY_REGION = "region";

  private OptionalValue<String> region;

  public RecordingAwsDestinationImpl() {}

  protected RecordingAwsDestinationImpl(
      OptionalValue<String> url,
      OptionalValue<RecordingAwsCredentials> credentials,
      OptionalValue<String> region) {
    this.url = url;
    this.credentials = credentials;
    this.region = region;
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
  public RecordingAwsCredentials getCredentials() {
    return credentials.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CREDENTIALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingAwsCredentials> credentials() {
    return credentials;
  }

  @JsonIgnore
  public String getRegion() {
    return region.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REGION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> region() {
    return region;
  }

  /** Return true if this RecordingAwsDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingAwsDestinationImpl recordingAwsDestination = (RecordingAwsDestinationImpl) o;
    return Objects.equals(this.url, recordingAwsDestination.url)
        && Objects.equals(this.credentials, recordingAwsDestination.credentials)
        && Objects.equals(this.region, recordingAwsDestination.region);
  }

  @Override
  public int hashCode() {
    return Objects.hash(url, credentials, region);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingAwsDestinationImpl {\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    credentials: ").append(toIndentedString(credentials)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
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
  static class Builder implements RecordingAwsDestination.Builder {
    OptionalValue<String> url = OptionalValue.empty();
    OptionalValue<RecordingAwsCredentials> credentials = OptionalValue.empty();
    OptionalValue<String> region = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_URL, required = true)
    public Builder setUrl(String url) {
      this.url = OptionalValue.of(url);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_CREDENTIALS, required = true)
    public Builder setCredentials(RecordingAwsCredentials credentials) {
      this.credentials = OptionalValue.of(credentials);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_REGION, required = true)
    public Builder setRegion(String region) {
      this.region = OptionalValue.of(region);
      return this;
    }

    public RecordingAwsDestination build() {
      return new RecordingAwsDestinationImpl(url, credentials, region);
    }
  }
}
