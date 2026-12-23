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
  CallLogVoiceRelayCallDisconnectedPayloadImpl.JSON_PROPERTY_ENDPOINT,
  CallLogVoiceRelayCallDisconnectedPayloadImpl.JSON_PROPERTY_STATS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogVoiceRelayCallDisconnectedPayloadImpl
    implements CallLogVoiceRelayCallDisconnectedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";

  private OptionalValue<String> endpoint;

  public static final String JSON_PROPERTY_STATS = "stats";

  private OptionalValue<String> stats;

  public CallLogVoiceRelayCallDisconnectedPayloadImpl() {}

  protected CallLogVoiceRelayCallDisconnectedPayloadImpl(
      OptionalValue<String> endpoint, OptionalValue<String> stats) {
    this.endpoint = endpoint;
    this.stats = stats;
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
  public String getStats() {
    return stats.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_STATS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> stats() {
    return stats;
  }

  /** Return true if this CallLogVoiceRelayCallDisconnectedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogVoiceRelayCallDisconnectedPayloadImpl callLogVoiceRelayCallDisconnectedPayload =
        (CallLogVoiceRelayCallDisconnectedPayloadImpl) o;
    return Objects.equals(this.endpoint, callLogVoiceRelayCallDisconnectedPayload.endpoint)
        && Objects.equals(this.stats, callLogVoiceRelayCallDisconnectedPayload.stats);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, stats);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogVoiceRelayCallDisconnectedPayloadImpl {\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    stats: ").append(toIndentedString(stats)).append("\n");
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
  static class Builder implements CallLogVoiceRelayCallDisconnectedPayload.Builder {
    OptionalValue<String> endpoint = OptionalValue.empty();
    OptionalValue<String> stats = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ENDPOINT, required = true)
    public Builder setEndpoint(String endpoint) {
      this.endpoint = OptionalValue.of(endpoint);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_STATS, required = true)
    public Builder setStats(String stats) {
      this.stats = OptionalValue.of(stats);
      return this;
    }

    public CallLogVoiceRelayCallDisconnectedPayload build() {
      return new CallLogVoiceRelayCallDisconnectedPayloadImpl(endpoint, stats);
    }
  }
}
