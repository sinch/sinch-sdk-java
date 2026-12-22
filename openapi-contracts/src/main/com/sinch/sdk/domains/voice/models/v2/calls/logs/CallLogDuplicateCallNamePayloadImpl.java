package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogDuplicateCallNamePayloadImpl.JSON_PROPERTY_VALUE})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogDuplicateCallNamePayloadImpl implements CallLogDuplicateCallNamePayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_VALUE = "value";

  private OptionalValue<String> value;

  public CallLogDuplicateCallNamePayloadImpl() {}

  protected CallLogDuplicateCallNamePayloadImpl(OptionalValue<String> value) {
    this.value = value;
  }

  @JsonIgnore
  public String getValue() {
    return value.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> value() {
    return value;
  }

  /** Return true if this CallLogDuplicateCallNamePayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogDuplicateCallNamePayloadImpl callLogDuplicateCallNamePayload =
        (CallLogDuplicateCallNamePayloadImpl) o;
    return Objects.equals(this.value, callLogDuplicateCallNamePayload.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(value);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogDuplicateCallNamePayloadImpl {\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
  static class Builder implements CallLogDuplicateCallNamePayload.Builder {
    OptionalValue<String> value = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_VALUE, required = true)
    public Builder setValue(String value) {
      this.value = OptionalValue.of(value);
      return this;
    }

    public CallLogDuplicateCallNamePayload build() {
      return new CallLogDuplicateCallNamePayloadImpl(value);
    }
  }
}
