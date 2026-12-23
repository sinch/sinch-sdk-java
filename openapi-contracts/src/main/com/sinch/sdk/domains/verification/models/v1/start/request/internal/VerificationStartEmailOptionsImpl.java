package com.sinch.sdk.domains.verification.models.v1.start.request.internal;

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
  VerificationStartEmailOptionsImpl.JSON_PROPERTY_TEMPLATE_NAME,
  VerificationStartEmailOptionsImpl.JSON_PROPERTY_TEMPLATE_PARAMETERS,
  VerificationStartEmailOptionsImpl.JSON_PROPERTY_FROM,
  VerificationStartEmailOptionsImpl.JSON_PROPERTY_CODE_TYPE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationStartEmailOptionsImpl implements VerificationStartEmailOptions {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_TEMPLATE_NAME = "templateName";

  private OptionalValue<String> templateName;

  public static final String JSON_PROPERTY_TEMPLATE_PARAMETERS = "templateParameters";

  private OptionalValue<Map<String, String>> templateParameters;

  public static final String JSON_PROPERTY_FROM = "from";

  private OptionalValue<String> from;

  public static final String JSON_PROPERTY_CODE_TYPE = "codeType";

  private OptionalValue<EmailCodeType> codeType;

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private OptionalValue<Map<String, Object>> additionalProperties;

  public VerificationStartEmailOptionsImpl() {}

  protected VerificationStartEmailOptionsImpl(
      OptionalValue<String> templateName,
      OptionalValue<Map<String, String>> templateParameters,
      OptionalValue<String> from,
      OptionalValue<EmailCodeType> codeType,
      OptionalValue<Map<String, Object>> additionalProperties) {
    this.templateName = templateName;
    this.templateParameters = templateParameters;
    this.from = from;
    this.codeType = codeType;
    this.additionalProperties = additionalProperties;
  }

  @JsonIgnore
  public String getTemplateName() {
    return templateName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TEMPLATE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> templateName() {
    return templateName;
  }

  @JsonIgnore
  public Map<String, String> getTemplateParameters() {
    return templateParameters.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TEMPLATE_PARAMETERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<Map<String, String>> templateParameters() {
    return templateParameters;
  }

  @JsonIgnore
  public String getFrom() {
    return from.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> from() {
    return from;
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

  /** Return true if this VerificationStartRequestEmail_allOf_emailOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationStartEmailOptionsImpl verificationStartRequestEmailAllOfEmailOptions =
        (VerificationStartEmailOptionsImpl) o;
    return Objects.equals(
            this.templateName, verificationStartRequestEmailAllOfEmailOptions.templateName)
        && Objects.equals(
            this.templateParameters,
            verificationStartRequestEmailAllOfEmailOptions.templateParameters)
        && Objects.equals(this.from, verificationStartRequestEmailAllOfEmailOptions.from)
        && Objects.equals(this.codeType, verificationStartRequestEmailAllOfEmailOptions.codeType)
        && Objects.equals(
            this.additionalProperties,
            verificationStartRequestEmailAllOfEmailOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(templateName, templateParameters, from, codeType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationStartEmailOptionsImpl {\n");
    sb.append("    templateName: ").append(toIndentedString(templateName)).append("\n");
    sb.append("    templateParameters: ").append(toIndentedString(templateParameters)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    codeType: ").append(toIndentedString(codeType)).append("\n");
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
  static class Builder implements VerificationStartEmailOptions.Builder {
    OptionalValue<String> templateName = OptionalValue.empty();
    OptionalValue<Map<String, String>> templateParameters = OptionalValue.empty();
    OptionalValue<String> from = OptionalValue.empty();
    OptionalValue<EmailCodeType> codeType = OptionalValue.empty();
    OptionalValue<Map<String, Object>> additionalProperties = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_TEMPLATE_NAME, required = true)
    public Builder setTemplateName(String templateName) {
      this.templateName = OptionalValue.of(templateName);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_TEMPLATE_PARAMETERS)
    public Builder setTemplateParameters(Map<String, String> templateParameters) {
      this.templateParameters = OptionalValue.of(templateParameters);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_FROM)
    public Builder setFrom(String from) {
      this.from = OptionalValue.of(from);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CODE_TYPE)
    public Builder setCodeType(EmailCodeType codeType) {
      this.codeType = OptionalValue.of(codeType);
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

    public VerificationStartEmailOptions build() {
      return new VerificationStartEmailOptionsImpl(
          templateName, templateParameters, from, codeType, additionalProperties);
    }
  }
}
