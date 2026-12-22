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
  CallLogDialingPayloadImpl.JSON_PROPERTY_DIAL_TIMEOUT_DURATION_SECONDS,
  CallLogDialingPayloadImpl.JSON_PROPERTY_MAX_CALL_DURATION_SECONDS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogDialingPayloadImpl implements CallLogDialingPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_DIAL_TIMEOUT_DURATION_SECONDS =
      "dialTimeoutDurationSeconds";

  private OptionalValue<Integer> dialTimeoutDurationSeconds;

  public static final String JSON_PROPERTY_MAX_CALL_DURATION_SECONDS = "maxCallDurationSeconds";

  private OptionalValue<Integer> maxCallDurationSeconds;

  public CallLogDialingPayloadImpl() {}

  protected CallLogDialingPayloadImpl(
      OptionalValue<Integer> dialTimeoutDurationSeconds,
      OptionalValue<Integer> maxCallDurationSeconds) {
    this.dialTimeoutDurationSeconds = dialTimeoutDurationSeconds;
    this.maxCallDurationSeconds = maxCallDurationSeconds;
  }

  @JsonIgnore
  public Integer getDialTimeoutDurationSeconds() {
    return dialTimeoutDurationSeconds.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DIAL_TIMEOUT_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> dialTimeoutDurationSeconds() {
    return dialTimeoutDurationSeconds;
  }

  @JsonIgnore
  public Integer getMaxCallDurationSeconds() {
    return maxCallDurationSeconds.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MAX_CALL_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> maxCallDurationSeconds() {
    return maxCallDurationSeconds;
  }

  /** Return true if this CallLogDialingPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogDialingPayloadImpl callLogDialingPayload = (CallLogDialingPayloadImpl) o;
    return Objects.equals(
            this.dialTimeoutDurationSeconds, callLogDialingPayload.dialTimeoutDurationSeconds)
        && Objects.equals(
            this.maxCallDurationSeconds, callLogDialingPayload.maxCallDurationSeconds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dialTimeoutDurationSeconds, maxCallDurationSeconds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogDialingPayloadImpl {\n");
    sb.append("    dialTimeoutDurationSeconds: ")
        .append(toIndentedString(dialTimeoutDurationSeconds))
        .append("\n");
    sb.append("    maxCallDurationSeconds: ")
        .append(toIndentedString(maxCallDurationSeconds))
        .append("\n");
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
  static class Builder implements CallLogDialingPayload.Builder {
    OptionalValue<Integer> dialTimeoutDurationSeconds = OptionalValue.empty();
    OptionalValue<Integer> maxCallDurationSeconds = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_DIAL_TIMEOUT_DURATION_SECONDS, required = true)
    public Builder setDialTimeoutDurationSeconds(Integer dialTimeoutDurationSeconds) {
      this.dialTimeoutDurationSeconds = OptionalValue.of(dialTimeoutDurationSeconds);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MAX_CALL_DURATION_SECONDS, required = true)
    public Builder setMaxCallDurationSeconds(Integer maxCallDurationSeconds) {
      this.maxCallDurationSeconds = OptionalValue.of(maxCallDurationSeconds);
      return this;
    }

    public CallLogDialingPayload build() {
      return new CallLogDialingPayloadImpl(dialTimeoutDurationSeconds, maxCallDurationSeconds);
    }
  }
}
