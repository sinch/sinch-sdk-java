package com.sinch.sdk.domains.verification.models.v1.report.request;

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
import com.sinch.sdk.domains.verification.models.v1.report.request.internal.VerificationReportRequestEmailOptions;
import com.sinch.sdk.domains.verification.models.v1.report.request.internal.VerificationReportRequestEmailOptionsImpl;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

@JsonPropertyOrder({
  VerificationReportRequestEmailImpl.JSON_PROPERTY_METHOD,
  VerificationReportRequestEmailImpl.JSON_PROPERTY_EMAIL
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationReportRequestEmailImpl
    implements VerificationReportRequestEmail,
        com.sinch.sdk.domains.verification.models.v1.report.request.VerificationReportRequest {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_METHOD = "method";

  private OptionalValue<MethodEnum> method;

  public static final String JSON_PROPERTY_EMAIL = "email";

  private OptionalValue<VerificationReportRequestEmailOptions> email;

  public VerificationReportRequestEmailImpl() {}

  protected VerificationReportRequestEmailImpl(
      OptionalValue<MethodEnum> method,
      OptionalValue<VerificationReportRequestEmailOptions> email) {
    this.method = method;
    this.email = email;
  }

  @JsonIgnore
  public MethodEnum getMethod() {
    return method.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_METHOD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<MethodEnum> method() {
    return method;
  }

  @JsonIgnore
  public VerificationReportRequestEmailOptions getEmail() {
    return email.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EMAIL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<VerificationReportRequestEmailOptions> email() {
    return email;
  }

  @JsonIgnore
  public String getCode() {
    if (null == email || !email.isPresent() || null == email.get().getCode()) {
      return null;
    }
    return email.get().getCode();
  }

  public OptionalValue<String> code() {
    return null != email && email.isPresent()
        ? email
            .map(f -> ((VerificationReportRequestEmailOptionsImpl) f).code())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  /** Return true if this VerificationReportRequestEmail object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationReportRequestEmailImpl verificationReportRequestEmail =
        (VerificationReportRequestEmailImpl) o;
    return Objects.equals(this.method, verificationReportRequestEmail.method)
        && Objects.equals(this.email, verificationReportRequestEmail.email);
  }

  @Override
  public int hashCode() {
    return Objects.hash(method, email);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationReportRequestEmailImpl {\n");
    sb.append("    method: ").append(toIndentedString(method)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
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
  static class Builder implements VerificationReportRequestEmail.Builder {
    OptionalValue<MethodEnum> method = OptionalValue.of(MethodEnum.EMAIL);
    OptionalValue<VerificationReportRequestEmailOptions> email = OptionalValue.empty();

    VerificationReportRequestEmailOptions.Builder _delegatedBuilder = null;

    @JsonProperty(value = JSON_PROPERTY_METHOD, required = true)
    Builder setMethod(MethodEnum method) {
      if (!Objects.equals(method, MethodEnum.EMAIL)) {
        throw new IllegalArgumentException(
            String.format("'method' must be '%s' (is '%s')", MethodEnum.EMAIL, method));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_EMAIL, required = true)
    public Builder setEmail(VerificationReportRequestEmailOptions email) {
      this.email = OptionalValue.of(email);
      return this;
    }

    @JsonIgnore
    public Builder setCode(String code) {
      getDelegatedBuilder().setCode(code);
      return this;
    }

    private VerificationReportRequestEmailOptions.Builder getDelegatedBuilder() {
      if (null == _delegatedBuilder) {
        this._delegatedBuilder = VerificationReportRequestEmailOptions.builder();
      }
      return this._delegatedBuilder;
    }

    public VerificationReportRequestEmail build() {
      // delegated builder was used: filling the related source of delegation field
      if (null != this._delegatedBuilder) {
        this.email = OptionalValue.of(this._delegatedBuilder.build());
      }
      return new VerificationReportRequestEmailImpl(method, email);
    }
  }

  public static class DelegatedSerializer
      extends JsonSerializer<OptionalValue<VerificationReportRequestEmail>> {
    @Override
    public void serialize(
        OptionalValue<VerificationReportRequestEmail> value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException {

      if (!value.isPresent()) {
        return;
      }
      VerificationReportRequestEmailImpl impl = (VerificationReportRequestEmailImpl) value.get();
      jgen.writeObject(null != impl ? impl.getEmail() : null);
    }
  }

  public static class DelegatedDeSerializer
      extends JsonDeserializer<VerificationReportRequestEmail> {
    @Override
    public VerificationReportRequestEmail deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException {

      VerificationReportRequestEmailImpl.Builder builder =
          new VerificationReportRequestEmailImpl.Builder();
      VerificationReportRequestEmailOptionsImpl deserialized =
          jp.readValueAs(VerificationReportRequestEmailOptionsImpl.class);
      builder.setEmail(deserialized);
      return builder.build();
    }
  }

  public static Optional<VerificationReportRequestEmail> delegatedConverter(
      VerificationReportRequestEmailOptions internal) {
    if (null == internal) {
      return Optional.empty();
    }
    return Optional.of(new Builder().setEmail(internal).build());
  }
}
