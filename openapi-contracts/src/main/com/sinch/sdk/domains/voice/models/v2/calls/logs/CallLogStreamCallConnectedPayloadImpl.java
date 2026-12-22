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
  CallLogStreamCallConnectedPayloadImpl.JSON_PROPERTY_ENDPOINT,
  CallLogStreamCallConnectedPayloadImpl.JSON_PROPERTY_VERSION,
  CallLogStreamCallConnectedPayloadImpl.JSON_PROPERTY_CODEC,
  CallLogStreamCallConnectedPayloadImpl.JSON_PROPERTY_SAMPLE_RATE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogStreamCallConnectedPayloadImpl implements CallLogStreamCallConnectedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";

  private OptionalValue<String> endpoint;

  public static final String JSON_PROPERTY_VERSION = "version";

  private OptionalValue<Integer> version;

  public static final String JSON_PROPERTY_CODEC = "codec";

  private OptionalValue<CallLogStreamCodec> codec;

  public static final String JSON_PROPERTY_SAMPLE_RATE = "sampleRate";

  private OptionalValue<Integer> sampleRate;

  public CallLogStreamCallConnectedPayloadImpl() {}

  protected CallLogStreamCallConnectedPayloadImpl(
      OptionalValue<String> endpoint,
      OptionalValue<Integer> version,
      OptionalValue<CallLogStreamCodec> codec,
      OptionalValue<Integer> sampleRate) {
    this.endpoint = endpoint;
    this.version = version;
    this.codec = codec;
    this.sampleRate = sampleRate;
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
  public Integer getVersion() {
    return version.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> version() {
    return version;
  }

  @JsonIgnore
  public CallLogStreamCodec getCodec() {
    return codec.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CODEC)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogStreamCodec> codec() {
    return codec;
  }

  @JsonIgnore
  public Integer getSampleRate() {
    return sampleRate.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SAMPLE_RATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> sampleRate() {
    return sampleRate;
  }

  /** Return true if this CallLogStreamCallConnectedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogStreamCallConnectedPayloadImpl callLogStreamCallConnectedPayload =
        (CallLogStreamCallConnectedPayloadImpl) o;
    return Objects.equals(this.endpoint, callLogStreamCallConnectedPayload.endpoint)
        && Objects.equals(this.version, callLogStreamCallConnectedPayload.version)
        && Objects.equals(this.codec, callLogStreamCallConnectedPayload.codec)
        && Objects.equals(this.sampleRate, callLogStreamCallConnectedPayload.sampleRate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, version, codec, sampleRate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogStreamCallConnectedPayloadImpl {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    codec: ").append(toIndentedString(codec)).append("\n");
    sb.append("    sampleRate: ").append(toIndentedString(sampleRate)).append("\n");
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
  static class Builder implements CallLogStreamCallConnectedPayload.Builder {
    OptionalValue<String> endpoint = OptionalValue.empty();
    OptionalValue<Integer> version = OptionalValue.empty();
    OptionalValue<CallLogStreamCodec> codec = OptionalValue.empty();
    OptionalValue<Integer> sampleRate = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ENDPOINT, required = true)
    public Builder setEndpoint(String endpoint) {
      this.endpoint = OptionalValue.of(endpoint);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_VERSION, required = true)
    public Builder setVersion(Integer version) {
      this.version = OptionalValue.of(version);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_CODEC, required = true)
    public Builder setCodec(CallLogStreamCodec codec) {
      this.codec = OptionalValue.of(codec);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_SAMPLE_RATE, required = true)
    public Builder setSampleRate(Integer sampleRate) {
      this.sampleRate = OptionalValue.of(sampleRate);
      return this;
    }

    public CallLogStreamCallConnectedPayload build() {
      return new CallLogStreamCallConnectedPayloadImpl(endpoint, version, codec, sampleRate);
    }
  }
}
