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
  CallLogMenuStartedPayloadImpl.JSON_PROPERTY_MINIMUM_INPUT_LENGTH,
  CallLogMenuStartedPayloadImpl.JSON_PROPERTY_MAXIMUM_INPUT_LENGTH,
  CallLogMenuStartedPayloadImpl.JSON_PROPERTY_TERMINATING_SEQUENCE,
  CallLogMenuStartedPayloadImpl.JSON_PROPERTY_INPUT_TIMEOUT_DURATION_SECONDS,
  CallLogMenuStartedPayloadImpl.JSON_PROPERTY_REPEAT_COUNT
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogMenuStartedPayloadImpl implements CallLogMenuStartedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MINIMUM_INPUT_LENGTH = "minimumInputLength";

  private OptionalValue<Integer> minimumInputLength;

  public static final String JSON_PROPERTY_MAXIMUM_INPUT_LENGTH = "maximumInputLength";

  private OptionalValue<Integer> maximumInputLength;

  public static final String JSON_PROPERTY_TERMINATING_SEQUENCE = "terminatingSequence";

  private OptionalValue<String> terminatingSequence;

  public static final String JSON_PROPERTY_INPUT_TIMEOUT_DURATION_SECONDS =
      "inputTimeoutDurationSeconds";

  private OptionalValue<Integer> inputTimeoutDurationSeconds;

  public static final String JSON_PROPERTY_REPEAT_COUNT = "repeatCount";

  private OptionalValue<Integer> repeatCount;

  public CallLogMenuStartedPayloadImpl() {}

  protected CallLogMenuStartedPayloadImpl(
      OptionalValue<Integer> minimumInputLength,
      OptionalValue<Integer> maximumInputLength,
      OptionalValue<String> terminatingSequence,
      OptionalValue<Integer> inputTimeoutDurationSeconds,
      OptionalValue<Integer> repeatCount) {
    this.minimumInputLength = minimumInputLength;
    this.maximumInputLength = maximumInputLength;
    this.terminatingSequence = terminatingSequence;
    this.inputTimeoutDurationSeconds = inputTimeoutDurationSeconds;
    this.repeatCount = repeatCount;
  }

  @JsonIgnore
  public Integer getMinimumInputLength() {
    return minimumInputLength.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MINIMUM_INPUT_LENGTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> minimumInputLength() {
    return minimumInputLength;
  }

  @JsonIgnore
  public Integer getMaximumInputLength() {
    return maximumInputLength.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MAXIMUM_INPUT_LENGTH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> maximumInputLength() {
    return maximumInputLength;
  }

  @JsonIgnore
  public String getTerminatingSequence() {
    return terminatingSequence.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TERMINATING_SEQUENCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> terminatingSequence() {
    return terminatingSequence;
  }

  @JsonIgnore
  public Integer getInputTimeoutDurationSeconds() {
    return inputTimeoutDurationSeconds.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INPUT_TIMEOUT_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> inputTimeoutDurationSeconds() {
    return inputTimeoutDurationSeconds;
  }

  @JsonIgnore
  public Integer getRepeatCount() {
    return repeatCount.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REPEAT_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> repeatCount() {
    return repeatCount;
  }

  /** Return true if this CallLogMenuStartedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogMenuStartedPayloadImpl callLogMenuStartedPayload = (CallLogMenuStartedPayloadImpl) o;
    return Objects.equals(this.minimumInputLength, callLogMenuStartedPayload.minimumInputLength)
        && Objects.equals(this.maximumInputLength, callLogMenuStartedPayload.maximumInputLength)
        && Objects.equals(this.terminatingSequence, callLogMenuStartedPayload.terminatingSequence)
        && Objects.equals(
            this.inputTimeoutDurationSeconds, callLogMenuStartedPayload.inputTimeoutDurationSeconds)
        && Objects.equals(this.repeatCount, callLogMenuStartedPayload.repeatCount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        minimumInputLength,
        maximumInputLength,
        terminatingSequence,
        inputTimeoutDurationSeconds,
        repeatCount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogMenuStartedPayloadImpl {\n");
    sb.append("    minimumInputLength: ").append(toIndentedString(minimumInputLength)).append("\n");
    sb.append("    maximumInputLength: ").append(toIndentedString(maximumInputLength)).append("\n");
    sb.append("    terminatingSequence: ")
        .append(toIndentedString(terminatingSequence))
        .append("\n");
    sb.append("    inputTimeoutDurationSeconds: ")
        .append(toIndentedString(inputTimeoutDurationSeconds))
        .append("\n");
    sb.append("    repeatCount: ").append(toIndentedString(repeatCount)).append("\n");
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
  static class Builder implements CallLogMenuStartedPayload.Builder {
    OptionalValue<Integer> minimumInputLength = OptionalValue.empty();
    OptionalValue<Integer> maximumInputLength = OptionalValue.empty();
    OptionalValue<String> terminatingSequence = OptionalValue.empty();
    OptionalValue<Integer> inputTimeoutDurationSeconds = OptionalValue.empty();
    OptionalValue<Integer> repeatCount = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_MINIMUM_INPUT_LENGTH, required = true)
    public Builder setMinimumInputLength(Integer minimumInputLength) {
      this.minimumInputLength = OptionalValue.of(minimumInputLength);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MAXIMUM_INPUT_LENGTH, required = true)
    public Builder setMaximumInputLength(Integer maximumInputLength) {
      this.maximumInputLength = OptionalValue.of(maximumInputLength);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TERMINATING_SEQUENCE, required = true)
    public Builder setTerminatingSequence(String terminatingSequence) {
      this.terminatingSequence = OptionalValue.of(terminatingSequence);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_INPUT_TIMEOUT_DURATION_SECONDS, required = true)
    public Builder setInputTimeoutDurationSeconds(Integer inputTimeoutDurationSeconds) {
      this.inputTimeoutDurationSeconds = OptionalValue.of(inputTimeoutDurationSeconds);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_REPEAT_COUNT, required = true)
    public Builder setRepeatCount(Integer repeatCount) {
      this.repeatCount = OptionalValue.of(repeatCount);
      return this;
    }

    public CallLogMenuStartedPayload build() {
      return new CallLogMenuStartedPayloadImpl(
          minimumInputLength,
          maximumInputLength,
          terminatingSequence,
          inputTimeoutDurationSeconds,
          repeatCount);
    }
  }
}
