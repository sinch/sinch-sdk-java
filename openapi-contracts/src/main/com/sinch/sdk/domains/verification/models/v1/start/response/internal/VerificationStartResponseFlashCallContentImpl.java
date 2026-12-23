package com.sinch.sdk.domains.verification.models.v1.start.response.internal;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@JsonPropertyOrder({
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_CLI_FILTER,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_COUNTRY_CODE,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_CLI_PREFIX,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_CLI_START_RANGE,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_CLI_END_RANGE,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_INTERCEPTION_TIMEOUT,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_REPORT_TIMEOUT,
  VerificationStartResponseFlashCallContentImpl.JSON_PROPERTY_DENY_CALL_AFTER
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class VerificationStartResponseFlashCallContentImpl
    implements VerificationStartResponseFlashCallContent {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CLI_FILTER = "cliFilter";

  private OptionalValue<String> cliFilter;

  public static final String JSON_PROPERTY_COUNTRY_CODE = "countryCode";

  private OptionalValue<String> countryCode;

  public static final String JSON_PROPERTY_CLI_PREFIX = "cliPrefix";

  private OptionalValue<String> cliPrefix;

  public static final String JSON_PROPERTY_CLI_START_RANGE = "cliStartRange";

  private OptionalValue<String> cliStartRange;

  public static final String JSON_PROPERTY_CLI_END_RANGE = "cliEndRange";

  private OptionalValue<String> cliEndRange;

  public static final String JSON_PROPERTY_INTERCEPTION_TIMEOUT = "interceptionTimeout";

  private OptionalValue<Integer> interceptionTimeout;

  public static final String JSON_PROPERTY_REPORT_TIMEOUT = "reportTimeout";

  private OptionalValue<Integer> reportTimeout;

  public static final String JSON_PROPERTY_DENY_CALL_AFTER = "denyCallAfter";

  private OptionalValue<Integer> denyCallAfter;

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private OptionalValue<Map<String, Object>> additionalProperties;

  public VerificationStartResponseFlashCallContentImpl() {}

  protected VerificationStartResponseFlashCallContentImpl(
      OptionalValue<String> cliFilter,
      OptionalValue<String> countryCode,
      OptionalValue<String> cliPrefix,
      OptionalValue<String> cliStartRange,
      OptionalValue<String> cliEndRange,
      OptionalValue<Integer> interceptionTimeout,
      OptionalValue<Integer> reportTimeout,
      OptionalValue<Integer> denyCallAfter,
      OptionalValue<Map<String, Object>> additionalProperties) {
    this.cliFilter = cliFilter;
    this.countryCode = countryCode;
    this.cliPrefix = cliPrefix;
    this.cliStartRange = cliStartRange;
    this.cliEndRange = cliEndRange;
    this.interceptionTimeout = interceptionTimeout;
    this.reportTimeout = reportTimeout;
    this.denyCallAfter = denyCallAfter;
    this.additionalProperties = additionalProperties;
  }

  @JsonIgnore
  public String getCliFilter() {
    return cliFilter.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLI_FILTER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> cliFilter() {
    return cliFilter;
  }

  @JsonIgnore
  public String getCountryCode() {
    return countryCode.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COUNTRY_CODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> countryCode() {
    return countryCode;
  }

  @JsonIgnore
  public String getCliPrefix() {
    return cliPrefix.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLI_PREFIX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> cliPrefix() {
    return cliPrefix;
  }

  @JsonIgnore
  public String getCliStartRange() {
    return cliStartRange.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLI_START_RANGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> cliStartRange() {
    return cliStartRange;
  }

  @JsonIgnore
  public String getCliEndRange() {
    return cliEndRange.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLI_END_RANGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> cliEndRange() {
    return cliEndRange;
  }

  @JsonIgnore
  public Integer getInterceptionTimeout() {
    return interceptionTimeout.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INTERCEPTION_TIMEOUT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Integer> interceptionTimeout() {
    return interceptionTimeout;
  }

  @JsonIgnore
  public Integer getReportTimeout() {
    return reportTimeout.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_REPORT_TIMEOUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<Integer> reportTimeout() {
    return reportTimeout;
  }

  @JsonIgnore
  public Integer getDenyCallAfter() {
    return denyCallAfter.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DENY_CALL_AFTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<Integer> denyCallAfter() {
    return denyCallAfter;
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

  /**
   * Return true if this VerificationStartResponseFlashCall_allOf_flashCall object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationStartResponseFlashCallContentImpl verificationStartResponseFlashCallAllOfFlashCall =
        (VerificationStartResponseFlashCallContentImpl) o;
    return Objects.equals(
            this.cliFilter, verificationStartResponseFlashCallAllOfFlashCall.cliFilter)
        && Objects.equals(
            this.countryCode, verificationStartResponseFlashCallAllOfFlashCall.countryCode)
        && Objects.equals(
            this.cliPrefix, verificationStartResponseFlashCallAllOfFlashCall.cliPrefix)
        && Objects.equals(
            this.cliStartRange, verificationStartResponseFlashCallAllOfFlashCall.cliStartRange)
        && Objects.equals(
            this.cliEndRange, verificationStartResponseFlashCallAllOfFlashCall.cliEndRange)
        && Objects.equals(
            this.interceptionTimeout,
            verificationStartResponseFlashCallAllOfFlashCall.interceptionTimeout)
        && Objects.equals(
            this.reportTimeout, verificationStartResponseFlashCallAllOfFlashCall.reportTimeout)
        && Objects.equals(
            this.denyCallAfter, verificationStartResponseFlashCallAllOfFlashCall.denyCallAfter)
        && Objects.equals(
            this.additionalProperties,
            verificationStartResponseFlashCallAllOfFlashCall.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cliFilter,
        countryCode,
        cliPrefix,
        cliStartRange,
        cliEndRange,
        interceptionTimeout,
        reportTimeout,
        denyCallAfter,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationStartResponseFlashCallContentImpl {\n");
    sb.append("    cliFilter: ").append(toIndentedString(cliFilter)).append("\n");
    sb.append("    countryCode: ").append(toIndentedString(countryCode)).append("\n");
    sb.append("    cliPrefix: ").append(toIndentedString(cliPrefix)).append("\n");
    sb.append("    cliStartRange: ").append(toIndentedString(cliStartRange)).append("\n");
    sb.append("    cliEndRange: ").append(toIndentedString(cliEndRange)).append("\n");
    sb.append("    interceptionTimeout: ")
        .append(toIndentedString(interceptionTimeout))
        .append("\n");
    sb.append("    reportTimeout: ").append(toIndentedString(reportTimeout)).append("\n");
    sb.append("    denyCallAfter: ").append(toIndentedString(denyCallAfter)).append("\n");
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
  static class Builder implements VerificationStartResponseFlashCallContent.Builder {
    OptionalValue<String> cliFilter = OptionalValue.empty();
    OptionalValue<String> countryCode = OptionalValue.empty();
    OptionalValue<String> cliPrefix = OptionalValue.empty();
    OptionalValue<String> cliStartRange = OptionalValue.empty();
    OptionalValue<String> cliEndRange = OptionalValue.empty();
    OptionalValue<Integer> interceptionTimeout = OptionalValue.empty();
    OptionalValue<Integer> reportTimeout = OptionalValue.empty();
    OptionalValue<Integer> denyCallAfter = OptionalValue.empty();
    OptionalValue<Map<String, Object>> additionalProperties = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_CLI_FILTER, required = true)
    public Builder setCliFilter(String cliFilter) {
      this.cliFilter = OptionalValue.of(cliFilter);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_COUNTRY_CODE)
    public Builder setCountryCode(String countryCode) {
      this.countryCode = OptionalValue.of(countryCode);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CLI_PREFIX)
    public Builder setCliPrefix(String cliPrefix) {
      this.cliPrefix = OptionalValue.of(cliPrefix);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CLI_START_RANGE)
    public Builder setCliStartRange(String cliStartRange) {
      this.cliStartRange = OptionalValue.of(cliStartRange);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CLI_END_RANGE)
    public Builder setCliEndRange(String cliEndRange) {
      this.cliEndRange = OptionalValue.of(cliEndRange);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_INTERCEPTION_TIMEOUT, required = true)
    public Builder setInterceptionTimeout(Integer interceptionTimeout) {
      this.interceptionTimeout = OptionalValue.of(interceptionTimeout);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_REPORT_TIMEOUT)
    public Builder setReportTimeout(Integer reportTimeout) {
      this.reportTimeout = OptionalValue.of(reportTimeout);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_DENY_CALL_AFTER)
    public Builder setDenyCallAfter(Integer denyCallAfter) {
      this.denyCallAfter = OptionalValue.of(denyCallAfter);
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

    public VerificationStartResponseFlashCallContent build() {
      return new VerificationStartResponseFlashCallContentImpl(
          cliFilter,
          countryCode,
          cliPrefix,
          cliStartRange,
          cliEndRange,
          interceptionTimeout,
          reportTimeout,
          denyCallAfter,
          additionalProperties);
    }
  }
}
