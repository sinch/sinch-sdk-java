package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({RecordingAccountKeyImpl.JSON_PROPERTY_SECRET_KEY})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingAccountKeyImpl implements RecordingAccountKey {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_SECRET_KEY = "secretKey";

  private OptionalValue<String> secretKey;

  public RecordingAccountKeyImpl() {}

  protected RecordingAccountKeyImpl(OptionalValue<String> secretKey) {
    this.secretKey = secretKey;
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

  /** Return true if this RecordingAccountKey object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingAccountKeyImpl recordingAccountKey = (RecordingAccountKeyImpl) o;
    return Objects.equals(this.secretKey, recordingAccountKey.secretKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(secretKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingAccountKeyImpl {\n");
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
  static class Builder implements RecordingAccountKey.Builder {
    OptionalValue<String> secretKey = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_SECRET_KEY, required = true)
    public Builder setSecretKey(String secretKey) {
      this.secretKey = OptionalValue.of(secretKey);
      return this;
    }

    public RecordingAccountKey build() {
      return new RecordingAccountKeyImpl(secretKey);
    }
  }
}
