package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogBatchCalloutSessionInitiatedPayloadImpl.JSON_PROPERTY_COMPILED_BODY})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogBatchCalloutSessionInitiatedPayloadImpl
    implements CallLogBatchCalloutSessionInitiatedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_COMPILED_BODY = "compiledBody";

  private OptionalValue<String> compiledBody;

  public CallLogBatchCalloutSessionInitiatedPayloadImpl() {}

  protected CallLogBatchCalloutSessionInitiatedPayloadImpl(OptionalValue<String> compiledBody) {
    this.compiledBody = compiledBody;
  }

  @JsonIgnore
  public String getCompiledBody() {
    return compiledBody.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COMPILED_BODY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> compiledBody() {
    return compiledBody;
  }

  /** Return true if this CallLogBatchCalloutSessionInitiatedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogBatchCalloutSessionInitiatedPayloadImpl callLogBatchCalloutSessionInitiatedPayload =
        (CallLogBatchCalloutSessionInitiatedPayloadImpl) o;
    return Objects.equals(
        this.compiledBody, callLogBatchCalloutSessionInitiatedPayload.compiledBody);
  }

  @Override
  public int hashCode() {
    return Objects.hash(compiledBody);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogBatchCalloutSessionInitiatedPayloadImpl {\n");
    sb.append("    compiledBody: ").append(toIndentedString(compiledBody)).append("\n");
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
  static class Builder implements CallLogBatchCalloutSessionInitiatedPayload.Builder {
    OptionalValue<String> compiledBody = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_COMPILED_BODY, required = true)
    public Builder setCompiledBody(String compiledBody) {
      this.compiledBody = OptionalValue.of(compiledBody);
      return this;
    }

    public CallLogBatchCalloutSessionInitiatedPayload build() {
      return new CallLogBatchCalloutSessionInitiatedPayloadImpl(compiledBody);
    }
  }
}
