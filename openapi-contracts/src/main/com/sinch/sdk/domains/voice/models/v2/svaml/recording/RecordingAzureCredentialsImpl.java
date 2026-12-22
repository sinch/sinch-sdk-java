package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.Objects;

@JsonPropertyOrder({
  RecordingAzureCredentialsImpl.JSON_PROPERTY_TYPE,
  RecordingAzureCredentialsImpl.JSON_PROPERTY_ACCOUNT_KEY
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingAzureCredentialsImpl implements RecordingAzureCredentials {
  private static final long serialVersionUID = 1L;

  /** The type of the credentials. */
  public static class TypeEnum extends EnumDynamic<String, TypeEnum> {
    /** The <code>ACCOUNT_KEY</code> value. */
    public static final TypeEnum ACCOUNT_KEY = new TypeEnum("ACCOUNT_KEY");

    private static final EnumSupportDynamic<String, TypeEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(TypeEnum.class, TypeEnum::new, Arrays.asList(ACCOUNT_KEY));

    private TypeEnum(String value) {
      super(value);
    }

    public static java.util.stream.Stream<TypeEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static TypeEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(TypeEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  public static final String JSON_PROPERTY_TYPE = "type";

  private OptionalValue<TypeEnum> type;

  public static final String JSON_PROPERTY_ACCOUNT_KEY = "accountKey";

  private OptionalValue<RecordingAccountKey> accountKey;

  public RecordingAzureCredentialsImpl() {}

  protected RecordingAzureCredentialsImpl(
      OptionalValue<TypeEnum> type, OptionalValue<RecordingAccountKey> accountKey) {
    this.type = type;
    this.accountKey = accountKey;
  }

  @JsonIgnore
  public TypeEnum getType() {
    return type.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<TypeEnum> type() {
    return type;
  }

  @JsonIgnore
  public RecordingAccountKey getAccountKey() {
    return accountKey.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCOUNT_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingAccountKey> accountKey() {
    return accountKey;
  }

  /** Return true if this RecordingAzureCredentials object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingAzureCredentialsImpl recordingAzureCredentials = (RecordingAzureCredentialsImpl) o;
    return Objects.equals(this.type, recordingAzureCredentials.type)
        && Objects.equals(this.accountKey, recordingAzureCredentials.accountKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, accountKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingAzureCredentialsImpl {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    accountKey: ").append(toIndentedString(accountKey)).append("\n");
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
  static class Builder implements RecordingAzureCredentials.Builder {
    OptionalValue<TypeEnum> type = OptionalValue.of(TypeEnum.ACCOUNT_KEY);
    OptionalValue<RecordingAccountKey> accountKey = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
    Builder setType(TypeEnum type) {
      if (!Objects.equals(type, TypeEnum.ACCOUNT_KEY)) {
        throw new IllegalArgumentException(
            String.format("'type' must be '%s' (is '%s')", TypeEnum.ACCOUNT_KEY, type));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_ACCOUNT_KEY, required = true)
    public Builder setAccountKey(RecordingAccountKey accountKey) {
      this.accountKey = OptionalValue.of(accountKey);
      return this;
    }

    public RecordingAzureCredentials build() {
      return new RecordingAzureCredentialsImpl(type, accountKey);
    }
  }
}
