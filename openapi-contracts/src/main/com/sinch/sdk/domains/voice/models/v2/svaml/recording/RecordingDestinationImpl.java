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
  RecordingDestinationImpl.JSON_PROPERTY_AWS,
  RecordingDestinationImpl.JSON_PROPERTY_GCP,
  RecordingDestinationImpl.JSON_PROPERTY_AZURE,
  RecordingDestinationImpl.JSON_PROPERTY_HTTPS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingDestinationImpl implements RecordingDestination {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_AWS = "aws";

  private OptionalValue<RecordingAwsDestination> aws;

  public static final String JSON_PROPERTY_GCP = "gcp";

  private OptionalValue<RecordingGcpDestination> gcp;

  public static final String JSON_PROPERTY_AZURE = "azure";

  private OptionalValue<RecordingAzureDestination> azure;

  public static final String JSON_PROPERTY_HTTPS = "https";

  private OptionalValue<RecordingHttpsDestination> https;

  public RecordingDestinationImpl() {}

  protected RecordingDestinationImpl(
      OptionalValue<RecordingAwsDestination> aws,
      OptionalValue<RecordingGcpDestination> gcp,
      OptionalValue<RecordingAzureDestination> azure,
      OptionalValue<RecordingHttpsDestination> https) {
    this.aws = aws;
    this.gcp = gcp;
    this.azure = azure;
    this.https = https;
  }

  @JsonIgnore
  public RecordingAwsDestination getAws() {
    return aws.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_AWS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<RecordingAwsDestination> aws() {
    return aws;
  }

  @JsonIgnore
  public RecordingGcpDestination getGcp() {
    return gcp.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_GCP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<RecordingGcpDestination> gcp() {
    return gcp;
  }

  @JsonIgnore
  public RecordingAzureDestination getAzure() {
    return azure.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_AZURE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<RecordingAzureDestination> azure() {
    return azure;
  }

  @JsonIgnore
  public RecordingHttpsDestination getHttps() {
    return https.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_HTTPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<RecordingHttpsDestination> https() {
    return https;
  }

  /** Return true if this RecordingDestination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingDestinationImpl recordingDestination = (RecordingDestinationImpl) o;
    return Objects.equals(this.aws, recordingDestination.aws)
        && Objects.equals(this.gcp, recordingDestination.gcp)
        && Objects.equals(this.azure, recordingDestination.azure)
        && Objects.equals(this.https, recordingDestination.https);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aws, gcp, azure, https);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingDestinationImpl {\n");
    sb.append("    aws: ").append(toIndentedString(aws)).append("\n");
    sb.append("    gcp: ").append(toIndentedString(gcp)).append("\n");
    sb.append("    azure: ").append(toIndentedString(azure)).append("\n");
    sb.append("    https: ").append(toIndentedString(https)).append("\n");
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
  static class Builder implements RecordingDestination.Builder {
    OptionalValue<RecordingAwsDestination> aws = OptionalValue.empty();
    OptionalValue<RecordingGcpDestination> gcp = OptionalValue.empty();
    OptionalValue<RecordingAzureDestination> azure = OptionalValue.empty();
    OptionalValue<RecordingHttpsDestination> https = OptionalValue.empty();

    @JsonProperty(JSON_PROPERTY_AWS)
    public Builder setAws(RecordingAwsDestination aws) {
      this.aws = OptionalValue.of(aws);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_GCP)
    public Builder setGcp(RecordingGcpDestination gcp) {
      this.gcp = OptionalValue.of(gcp);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_AZURE)
    public Builder setAzure(RecordingAzureDestination azure) {
      this.azure = OptionalValue.of(azure);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_HTTPS)
    public Builder setHttps(RecordingHttpsDestination https) {
      this.https = OptionalValue.of(https);
      return this;
    }

    public RecordingDestination build() {
      return new RecordingDestinationImpl(aws, gcp, azure, https);
    }
  }
}
