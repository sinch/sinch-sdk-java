package com.sinch.sdk.domains.verification.models.v1.start.request;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;
import com.sinch.sdk.domains.verification.models.v1.Identity;
import com.sinch.sdk.domains.verification.models.v1.start.internal.VerificationMethodStart;
import com.sinch.sdk.domains.verification.models.v1.start.request.internal.VerificationStartEmailOptions;
import com.sinch.sdk.domains.verification.models.v1.start.request.internal.VerificationStartEmailOptionsImpl;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@JsonPropertyOrder({
  VerificationStartRequestEmailImpl.JSON_PROPERTY_IDENTITY,
  VerificationStartRequestEmailImpl.JSON_PROPERTY_METHOD,
  VerificationStartRequestEmailImpl.JSON_PROPERTY_REFERENCE,
  VerificationStartRequestEmailImpl.JSON_PROPERTY_CUSTOM,
  VerificationStartRequestEmailImpl.JSON_PROPERTY_EMAIL_OPTIONS
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationStartRequestEmailImpl
    implements VerificationStartRequestEmail,
        com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequest {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_IDENTITY = "identity";

  private OptionalValue<Identity> identity;

  public static final String JSON_PROPERTY_METHOD = "method";

  private OptionalValue<VerificationMethodStart> method;

  public static final String JSON_PROPERTY_REFERENCE = "reference";

  private OptionalValue<String> reference;

  public static final String JSON_PROPERTY_CUSTOM = "custom";

  private OptionalValue<String> custom;

  public static final String JSON_PROPERTY_EMAIL_OPTIONS = "emailOptions";

  private OptionalValue<VerificationStartEmailOptions> emailOptions;

  public VerificationStartRequestEmailImpl() {}

  protected VerificationStartRequestEmailImpl(
      OptionalValue<Identity> identity,
      OptionalValue<VerificationMethodStart> method,
      OptionalValue<String> reference,
      OptionalValue<String> custom,
      OptionalValue<VerificationStartEmailOptions> emailOptions) {
    this.identity = identity;
    this.method = method;
    this.reference = reference;
    this.custom = custom;
    this.emailOptions = emailOptions;
  }

  @JsonIgnore
  public Identity getIdentity() {
    return identity.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_IDENTITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Identity> identity() {
    return identity;
  }

  @JsonIgnore
  public VerificationMethodStart getMethod() {
    return method.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_METHOD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<VerificationMethodStart> method() {
    return method;
  }

  @JsonIgnore
  public String getReference() {
    return reference.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REFERENCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> reference() {
    return reference;
  }

  @JsonIgnore
  public String getCustom() {
    return custom.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CUSTOM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> custom() {
    return custom;
  }

  @JsonIgnore
  public VerificationStartEmailOptions getEmailOptions() {
    return emailOptions.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EMAIL_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<VerificationStartEmailOptions> emailOptions() {
    return emailOptions;
  }

  @JsonIgnore
  public String getTemplateName() {
    if (null == emailOptions
        || !emailOptions.isPresent()
        || null == emailOptions.get().getTemplateName()) {
      return null;
    }
    return emailOptions.get().getTemplateName();
  }

  public OptionalValue<String> templateName() {
    return null != emailOptions && emailOptions.isPresent()
        ? emailOptions
            .map(f -> ((VerificationStartEmailOptionsImpl) f).templateName())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public Map<String, String> getTemplateParameters() {
    if (null == emailOptions
        || !emailOptions.isPresent()
        || null == emailOptions.get().getTemplateParameters()) {
      return null;
    }
    return emailOptions.get().getTemplateParameters();
  }

  public OptionalValue<Map<String, String>> templateParameters() {
    return null != emailOptions && emailOptions.isPresent()
        ? emailOptions
            .map(f -> ((VerificationStartEmailOptionsImpl) f).templateParameters())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public String getFrom() {
    if (null == emailOptions || !emailOptions.isPresent() || null == emailOptions.get().getFrom()) {
      return null;
    }
    return emailOptions.get().getFrom();
  }

  public OptionalValue<String> from() {
    return null != emailOptions && emailOptions.isPresent()
        ? emailOptions
            .map(f -> ((VerificationStartEmailOptionsImpl) f).from())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public EmailCodeType getCodeType() {
    if (null == emailOptions
        || !emailOptions.isPresent()
        || null == emailOptions.get().getCodeType()) {
      return null;
    }
    return emailOptions.get().getCodeType();
  }

  public OptionalValue<EmailCodeType> codeType() {
    return null != emailOptions && emailOptions.isPresent()
        ? emailOptions
            .map(f -> ((VerificationStartEmailOptionsImpl) f).codeType())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public Object getExtraOption(String key) {
    return null != emailOptions && emailOptions.isPresent() ? emailOptions.get().get(key) : null;
  }

  /** Return true if this VerificationStartRequestEmail object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationStartRequestEmailImpl verificationStartRequestEmail =
        (VerificationStartRequestEmailImpl) o;
    return Objects.equals(this.identity, verificationStartRequestEmail.identity)
        && Objects.equals(this.method, verificationStartRequestEmail.method)
        && Objects.equals(this.reference, verificationStartRequestEmail.reference)
        && Objects.equals(this.custom, verificationStartRequestEmail.custom)
        && Objects.equals(this.emailOptions, verificationStartRequestEmail.emailOptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(identity, method, reference, custom, emailOptions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationStartRequestEmailImpl {\n");
    sb.append("    identity: ").append(toIndentedString(identity)).append("\n");
    sb.append("    method: ").append(toIndentedString(method)).append("\n");
    sb.append("    reference: ").append(toIndentedString(reference)).append("\n");
    sb.append("    custom: ").append(toIndentedString(custom)).append("\n");
    sb.append("    emailOptions: ").append(toIndentedString(emailOptions)).append("\n");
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
  static class Builder implements VerificationStartRequestEmail.Builder {
    OptionalValue<Identity> identity = OptionalValue.empty();
    OptionalValue<VerificationMethodStart> method = OptionalValue.of(VerificationMethodStart.EMAIL);
    OptionalValue<String> reference = OptionalValue.empty();
    OptionalValue<String> custom = OptionalValue.empty();
    OptionalValue<VerificationStartEmailOptions> emailOptions = OptionalValue.empty();

    VerificationStartEmailOptions.Builder _delegatedBuilder = null;

    @JsonProperty(value = JSON_PROPERTY_IDENTITY, required = true)
    public Builder setIdentity(Identity identity) {
      this.identity = OptionalValue.of(identity);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_METHOD, required = true)
    Builder setMethod(VerificationMethodStart method) {
      if (!Objects.equals(method, VerificationMethodStart.EMAIL)) {
        throw new IllegalArgumentException(
            String.format(
                "'method' must be '%s' (is '%s')", VerificationMethodStart.EMAIL, method));
      }
      return this;
    }

    @JsonProperty(JSON_PROPERTY_REFERENCE)
    public Builder setReference(String reference) {
      this.reference = OptionalValue.of(reference);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CUSTOM)
    public Builder setCustom(String custom) {
      this.custom = OptionalValue.of(custom);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_EMAIL_OPTIONS, required = true)
    public Builder setEmailOptions(VerificationStartEmailOptions emailOptions) {
      this.emailOptions = OptionalValue.of(emailOptions);
      return this;
    }

    @JsonIgnore
    public Builder setTemplateName(String templateName) {
      getDelegatedBuilder().setTemplateName(templateName);
      return this;
    }

    @JsonIgnore
    public Builder setTemplateParameters(Map<String, String> templateParameters) {
      getDelegatedBuilder().setTemplateParameters(templateParameters);
      return this;
    }

    @JsonIgnore
    public Builder setFrom(String from) {
      getDelegatedBuilder().setFrom(from);
      return this;
    }

    @JsonIgnore
    public Builder setCodeType(EmailCodeType codeType) {
      getDelegatedBuilder().setCodeType(codeType);
      return this;
    }

    public Builder putExtraOption(String key, Object value) {
      getDelegatedBuilder().put(key, value);
      return this;
    }

    private VerificationStartEmailOptions.Builder getDelegatedBuilder() {
      if (null == _delegatedBuilder) {
        this._delegatedBuilder = VerificationStartEmailOptions.builder();
      }
      return this._delegatedBuilder;
    }

    public VerificationStartRequestEmail build() {
      // delegated builder was used: filling the related source of delegation field
      if (null != this._delegatedBuilder) {
        this.emailOptions = OptionalValue.of(this._delegatedBuilder.build());
      }
      return new VerificationStartRequestEmailImpl(
          identity, method, reference, custom, emailOptions);
    }
  }

  public static class DelegatedSerializer
      extends JsonSerializer<OptionalValue<VerificationStartRequestEmail>> {
    @Override
    public void serialize(
        OptionalValue<VerificationStartRequestEmail> value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException {

      if (!value.isPresent()) {
        return;
      }
      VerificationStartRequestEmailImpl impl = (VerificationStartRequestEmailImpl) value.get();
      jgen.writeObject(null != impl ? impl.getEmailOptions() : null);
    }
  }

  public static class DelegatedDeSerializer
      extends JsonDeserializer<VerificationStartRequestEmail> {
    @Override
    public VerificationStartRequestEmail deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException {

      VerificationStartRequestEmailImpl.Builder builder =
          new VerificationStartRequestEmailImpl.Builder();
      VerificationStartEmailOptionsImpl deserialized =
          jp.readValueAs(VerificationStartEmailOptionsImpl.class);
      builder.setEmailOptions(deserialized);
      return builder.build();
    }
  }

  public static Optional<VerificationStartRequestEmail> delegatedConverter(
      VerificationStartEmailOptions internal) {
    if (null == internal) {
      return Optional.empty();
    }
    return Optional.of(new Builder().setEmailOptions(internal).build());
  }
}
