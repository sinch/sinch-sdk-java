package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogCallFlowPausedPayloadImpl.JSON_PROPERTY_DURATION_MS})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallFlowPausedPayloadImpl implements CallLogCallFlowPausedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_DURATION_MS = "durationMs";

  private OptionalValue<Integer> durationMs;

  public CallLogCallFlowPausedPayloadImpl() {}

  protected CallLogCallFlowPausedPayloadImpl(OptionalValue<Integer> durationMs) {
    this.durationMs = durationMs;
  }

  @JsonIgnore
  public Integer getDurationMs() {
    return durationMs.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DURATION_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> durationMs() {
    return durationMs;
  }

  /** Return true if this CallLogCallFlowPausedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallFlowPausedPayloadImpl callLogCallFlowPausedPayload =
        (CallLogCallFlowPausedPayloadImpl) o;
    return Objects.equals(this.durationMs, callLogCallFlowPausedPayload.durationMs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(durationMs);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallFlowPausedPayloadImpl {\n");
    sb.append("    durationMs: ").append(toIndentedString(durationMs)).append("\n");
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
  static class Builder implements CallLogCallFlowPausedPayload.Builder {
    OptionalValue<Integer> durationMs = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_DURATION_MS, required = true)
    public Builder setDurationMs(Integer durationMs) {
      this.durationMs = OptionalValue.of(durationMs);
      return this;
    }

    public CallLogCallFlowPausedPayload build() {
      return new CallLogCallFlowPausedPayloadImpl(durationMs);
    }
  }
}
