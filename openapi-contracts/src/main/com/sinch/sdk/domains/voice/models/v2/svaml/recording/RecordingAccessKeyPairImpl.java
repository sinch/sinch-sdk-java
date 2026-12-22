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
  RecordingAccessKeyPairImpl.JSON_PROPERTY_ACCESS_KEY,
  RecordingAccessKeyPairImpl.JSON_PROPERTY_SECRET_KEY
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingAccessKeyPairImpl implements RecordingAccessKeyPair {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ACCESS_KEY = "accessKey";

  private OptionalValue<String> accessKey;

  public static final String JSON_PROPERTY_SECRET_KEY = "secretKey";

  private OptionalValue<String> secretKey;

  public RecordingAccessKeyPairImpl() {}

  protected RecordingAccessKeyPairImpl(
      OptionalValue<String> accessKey, OptionalValue<String> secretKey) {
    this.accessKey = accessKey;
    this.secretKey = secretKey;
  }

  @JsonIgnore
  public String getAccessKey() {
    return accessKey.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCESS_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> accessKey() {
    return accessKey;
  }

  @JsonIgnore
  public String getSecretKey() {
    return secretKey.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SECRET_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> secretKey() {
    return secretKey;
  }

  /** Return true if this RecordingAccessKeyPair object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingAccessKeyPairImpl recordingAccessKeyPair = (RecordingAccessKeyPairImpl) o;
    return Objects.equals(this.accessKey, recordingAccessKeyPair.accessKey)
        && Objects.equals(this.secretKey, recordingAccessKeyPair.secretKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accessKey, secretKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingAccessKeyPairImpl {\n");
    sb.append("    accessKey: ").append(toIndentedString(accessKey)).append("\n");
    sb.append("    secretKey: ").append(toIndentedString("***")).append("\n");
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
  static class Builder implements RecordingAccessKeyPair.Builder {
    OptionalValue<String> accessKey = OptionalValue.empty();
    OptionalValue<String> secretKey = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ACCESS_KEY, required = true)
    public Builder setAccessKey(String accessKey) {
      this.accessKey = OptionalValue.of(accessKey);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_SECRET_KEY, required = true)
    public Builder setSecretKey(String secretKey) {
      this.secretKey = OptionalValue.of(secretKey);
      return this;
    }

    public RecordingAccessKeyPair build() {
      return new RecordingAccessKeyPairImpl(accessKey, secretKey);
    }
  }
}
