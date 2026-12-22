package com.sinch.sdk.domains.verification.models.v1.sinchevents;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;
import com.sinch.sdk.domains.verification.models.v1.sinchevents.internal.VerificationStartEventResponseEmailContent;
import com.sinch.sdk.domains.verification.models.v1.sinchevents.internal.VerificationStartEventResponseEmailContentImpl;
import java.util.Objects;

@JsonPropertyOrder({
  VerificationStartEventResponseEmailImpl.JSON_PROPERTY_ACTION,
  VerificationStartEventResponseEmailImpl.JSON_PROPERTY_EMAIL
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationStartEventResponseEmailImpl
    implements VerificationStartEventResponseEmail,
        com.sinch.sdk.domains.verification.models.v1.sinchevents.VerificationStartEventResponse {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ACTION = "action";

  private OptionalValue<VerificationStartEventAction> action;

  public static final String JSON_PROPERTY_EMAIL = "email";

  private OptionalValue<VerificationStartEventResponseEmailContent> email;

  public VerificationStartEventResponseEmailImpl() {}

  protected VerificationStartEventResponseEmailImpl(
      OptionalValue<VerificationStartEventAction> action,
      OptionalValue<VerificationStartEventResponseEmailContent> email) {
    this.action = action;
    this.email = email;
  }

  @JsonIgnore
  public VerificationStartEventAction getAction() {
    return action.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<VerificationStartEventAction> action() {
    return action;
  }

  @JsonIgnore
  public VerificationStartEventResponseEmailContent getEmail() {
    return email.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EMAIL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<VerificationStartEventResponseEmailContent> email() {
    return email;
  }

  @JsonIgnore
  public EmailCodeType getCodeType() {
    if (null == email || !email.isPresent() || null == email.get().getCodeType()) {
      return null;
    }
    return email.get().getCodeType();
  }

  public OptionalValue<EmailCodeType> codeType() {
    return null != email && email.isPresent()
        ? email
            .map(f -> ((VerificationStartEventResponseEmailContentImpl) f).codeType())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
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
            .map(f -> ((VerificationStartEventResponseEmailContentImpl) f).code())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public Object getExtraOption(String key) {
    return null != email && email.isPresent() ? email.get().get(key) : null;
  }

  /** Return true if this VerificationRequestEventResponseEmail object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationStartEventResponseEmailImpl verificationRequestEventResponseEmail =
        (VerificationStartEventResponseEmailImpl) o;
    return Objects.equals(this.action, verificationRequestEventResponseEmail.action)
        && Objects.equals(this.email, verificationRequestEventResponseEmail.email);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, email);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationStartEventResponseEmailImpl {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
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
  static class Builder implements VerificationStartEventResponseEmail.Builder {
    OptionalValue<VerificationStartEventAction> action = OptionalValue.empty();
    OptionalValue<VerificationStartEventResponseEmailContent> email = OptionalValue.empty();

    VerificationStartEventResponseEmailContent.Builder _delegatedBuilder = null;

    @JsonProperty(value = JSON_PROPERTY_ACTION, required = true)
    public Builder setAction(VerificationStartEventAction action) {
      this.action = OptionalValue.of(action);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_EMAIL)
    public Builder setEmail(VerificationStartEventResponseEmailContent email) {
      this.email = OptionalValue.of(email);
      return this;
    }

    @JsonIgnore
    public Builder setCodeType(EmailCodeType codeType) {
      getDelegatedBuilder().setCodeType(codeType);
      return this;
    }

    @JsonIgnore
    public Builder setCode(String code) {
      getDelegatedBuilder().setCode(code);
      return this;
    }

    public Builder putExtraOption(String key, Object value) {
      getDelegatedBuilder().put(key, value);
      return this;
    }

    private VerificationStartEventResponseEmailContent.Builder getDelegatedBuilder() {
      if (null == _delegatedBuilder) {
        this._delegatedBuilder = VerificationStartEventResponseEmailContent.builder();
      }
      return this._delegatedBuilder;
    }

    public VerificationStartEventResponseEmail build() {
      // delegated builder was used: filling the related source of delegation field
      if (null != this._delegatedBuilder) {
        this.email = OptionalValue.of(this._delegatedBuilder.build());
      }
      return new VerificationStartEventResponseEmailImpl(action, email);
    }
  }
}
