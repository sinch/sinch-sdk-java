package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogCallAddedToBridgePayloadImpl.JSON_PROPERTY_BRIDGE_NAME})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCallAddedToBridgePayloadImpl implements CallLogCallAddedToBridgePayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_BRIDGE_NAME = "bridgeName";

  private OptionalValue<String> bridgeName;

  public CallLogCallAddedToBridgePayloadImpl() {}

  protected CallLogCallAddedToBridgePayloadImpl(OptionalValue<String> bridgeName) {
    this.bridgeName = bridgeName;
  }

  @JsonIgnore
  public String getBridgeName() {
    return bridgeName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_BRIDGE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> bridgeName() {
    return bridgeName;
  }

  /** Return true if this CallLogCallAddedToBridgePayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCallAddedToBridgePayloadImpl callLogCallAddedToBridgePayload =
        (CallLogCallAddedToBridgePayloadImpl) o;
    return Objects.equals(this.bridgeName, callLogCallAddedToBridgePayload.bridgeName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(bridgeName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCallAddedToBridgePayloadImpl {\n");
    sb.append("    bridgeName: ").append(toIndentedString(bridgeName)).append("\n");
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
  static class Builder implements CallLogCallAddedToBridgePayload.Builder {
    OptionalValue<String> bridgeName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_BRIDGE_NAME, required = true)
    public Builder setBridgeName(String bridgeName) {
      this.bridgeName = OptionalValue.of(bridgeName);
      return this;
    }

    public CallLogCallAddedToBridgePayload build() {
      return new CallLogCallAddedToBridgePayloadImpl(bridgeName);
    }
  }
}
