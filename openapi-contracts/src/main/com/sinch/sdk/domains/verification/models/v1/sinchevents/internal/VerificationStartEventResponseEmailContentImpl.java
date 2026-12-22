package com.sinch.sdk.domains.verification.models.v1.sinchevents.internal;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@JsonPropertyOrder({
  VerificationStartEventResponseEmailContentImpl.JSON_PROPERTY_CODE,
  VerificationStartEventResponseEmailContentImpl.JSON_PROPERTY_CODE_TYPE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationStartEventResponseEmailContentImpl
    implements VerificationStartEventResponseEmailContent {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CODE_TYPE = "codeType";

  private OptionalValue<EmailCodeType> codeType;

  public static final String JSON_PROPERTY_CODE = "code";

  private OptionalValue<String> code;

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private OptionalValue<Map<String, Object>> additionalProperties;

  public VerificationStartEventResponseEmailContentImpl() {}

  protected VerificationStartEventResponseEmailContentImpl(
      OptionalValue<EmailCodeType> codeType,
      OptionalValue<String> code,
      OptionalValue<Map<String, Object>> additionalProperties) {
    this.codeType = codeType;
    this.code = code;
    this.additionalProperties = additionalProperties;
  }

  @JsonIgnore
  public EmailCodeType getCodeType() {
    return codeType.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CODE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<EmailCodeType> codeType() {
    return codeType;
  }

  @JsonIgnore
  public String getCode() {
    return code.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> code() {
    return code;
  }

  @JsonIgnore
  public Object get(String key) {

    if (null == this.additionalProperties || !additionalProperties.isPresent()) {
      return null;
    }
    return this.additionalProperties.get().get(key);
  }

  @JsonAnyGetter
  public Map<String, Object> additionalProperties() {
    if (null == this.additionalProperties || !additionalProperties.isPresent()) {
      return null;
    }
    return additionalProperties.get();
  }

  /** Return true if this VerificationRequestEventResponseEmail_allOf_email object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationStartEventResponseEmailContentImpl verificationRequestEventResponseEmailAllOfEmail =
        (VerificationStartEventResponseEmailContentImpl) o;
    return Objects.equals(this.codeType, verificationRequestEventResponseEmailAllOfEmail.codeType)
        && Objects.equals(this.code, verificationRequestEventResponseEmailAllOfEmail.code)
        && Objects.equals(
            this.additionalProperties,
            verificationRequestEventResponseEmailAllOfEmail.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codeType, code, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationStartEventResponseEmailContentImpl {\n");
    sb.append("    codeType: ").append(toIndentedString(codeType)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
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
  static class Builder implements VerificationStartEventResponseEmailContent.Builder {
    OptionalValue<EmailCodeType> codeType = OptionalValue.empty();
    OptionalValue<String> code = OptionalValue.empty();
    OptionalValue<Map<String, Object>> additionalProperties = OptionalValue.empty();

    @JsonProperty(JSON_PROPERTY_CODE_TYPE)
    public Builder setCodeType(EmailCodeType codeType) {
      this.codeType = OptionalValue.of(codeType);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CODE)
    public Builder setCode(String code) {
      this.code = OptionalValue.of(code);
      return this;
    }

    @JsonAnySetter
    public Builder put(String key, Object value) {
      if (!this.additionalProperties.isPresent()) {
        this.additionalProperties = OptionalValue.of(new HashMap<String, Object>());
      }
      this.additionalProperties.get().put(key, value);
      return this;
    }

    public VerificationStartEventResponseEmailContent build() {
      return new VerificationStartEventResponseEmailContentImpl(
          codeType, code, additionalProperties);
    }
  }
}
