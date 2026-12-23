package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({CallLogCalloutApiRequestPayloadImpl.JSON_PROPERTY_BODY})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogCalloutApiRequestPayloadImpl implements CallLogCalloutApiRequestPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_BODY = "body";

  private OptionalValue<String> body;

  public CallLogCalloutApiRequestPayloadImpl() {}

  protected CallLogCalloutApiRequestPayloadImpl(OptionalValue<String> body) {
    this.body = body;
  }

  @JsonIgnore
  public String getBody() {
    return body.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_BODY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> body() {
    return body;
  }

  /** Return true if this CallLogCalloutApiRequestPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogCalloutApiRequestPayloadImpl callLogCalloutApiRequestPayload =
        (CallLogCalloutApiRequestPayloadImpl) o;
    return Objects.equals(this.body, callLogCalloutApiRequestPayload.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogCalloutApiRequestPayloadImpl {\n");
    sb.append("    body: ").append(toIndentedString(body)).append("\n");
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
  static class Builder implements CallLogCalloutApiRequestPayload.Builder {
    OptionalValue<String> body = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_BODY, required = true)
    public Builder setBody(String body) {
      this.body = OptionalValue.of(body);
      return this;
    }

    public CallLogCalloutApiRequestPayload build() {
      return new CallLogCalloutApiRequestPayloadImpl(body);
    }
  }
}
