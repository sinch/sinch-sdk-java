package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogMenuInputMatchedPayloadImpl.JSON_PROPERTY_INPUT_SEQUENCE})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogMenuInputMatchedPayloadImpl implements CallLogMenuInputMatchedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_INPUT_SEQUENCE = "inputSequence";

  private OptionalValue<String> inputSequence;

  public CallLogMenuInputMatchedPayloadImpl() {}

  protected CallLogMenuInputMatchedPayloadImpl(OptionalValue<String> inputSequence) {
    this.inputSequence = inputSequence;
  }

  @JsonIgnore
  public String getInputSequence() {
    return inputSequence.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INPUT_SEQUENCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> inputSequence() {
    return inputSequence;
  }

  /** Return true if this CallLogMenuInputMatchedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogMenuInputMatchedPayloadImpl callLogMenuInputMatchedPayload =
        (CallLogMenuInputMatchedPayloadImpl) o;
    return Objects.equals(this.inputSequence, callLogMenuInputMatchedPayload.inputSequence);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inputSequence);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogMenuInputMatchedPayloadImpl {\n");
    sb.append("    inputSequence: ").append(toIndentedString(inputSequence)).append("\n");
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
  static class Builder implements CallLogMenuInputMatchedPayload.Builder {
    OptionalValue<String> inputSequence = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_INPUT_SEQUENCE, required = true)
    public Builder setInputSequence(String inputSequence) {
      this.inputSequence = OptionalValue.of(inputSequence);
      return this;
    }

    public CallLogMenuInputMatchedPayload build() {
      return new CallLogMenuInputMatchedPayloadImpl(inputSequence);
    }
  }
}
