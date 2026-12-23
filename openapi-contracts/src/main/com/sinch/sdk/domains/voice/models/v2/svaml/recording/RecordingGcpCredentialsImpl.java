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
  RecordingGcpCredentialsImpl.JSON_PROPERTY_TYPE,
  RecordingGcpCredentialsImpl.JSON_PROPERTY_ACCESS_KEY_PAIR
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class RecordingGcpCredentialsImpl implements RecordingGcpCredentials {
  private static final long serialVersionUID = 1L;

  /** The type of the credentials. */
  public static class TypeEnum extends EnumDynamic<String, TypeEnum> {
    /** The <code>ACCESS_KEY_PAIR</code> value. */
    public static final TypeEnum ACCESS_KEY_PAIR = new TypeEnum("ACCESS_KEY_PAIR");

    private static final EnumSupportDynamic<String, TypeEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(TypeEnum.class, TypeEnum::new, Arrays.asList(ACCESS_KEY_PAIR));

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

  public static final String JSON_PROPERTY_ACCESS_KEY_PAIR = "accessKeyPair";

  private OptionalValue<RecordingAccessKeyPair> accessKeyPair;

  public RecordingGcpCredentialsImpl() {}

  protected RecordingGcpCredentialsImpl(
      OptionalValue<TypeEnum> type, OptionalValue<RecordingAccessKeyPair> accessKeyPair) {
    this.type = type;
    this.accessKeyPair = accessKeyPair;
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
  public RecordingAccessKeyPair getAccessKeyPair() {
    return accessKeyPair.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCESS_KEY_PAIR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingAccessKeyPair> accessKeyPair() {
    return accessKeyPair;
  }

  /** Return true if this RecordingGcpCredentials object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecordingGcpCredentialsImpl recordingGcpCredentials = (RecordingGcpCredentialsImpl) o;
    return Objects.equals(this.type, recordingGcpCredentials.type)
        && Objects.equals(this.accessKeyPair, recordingGcpCredentials.accessKeyPair);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, accessKeyPair);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecordingGcpCredentialsImpl {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    accessKeyPair: ").append(toIndentedString(accessKeyPair)).append("\n");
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
  static class Builder implements RecordingGcpCredentials.Builder {
    OptionalValue<TypeEnum> type = OptionalValue.of(TypeEnum.ACCESS_KEY_PAIR);
    OptionalValue<RecordingAccessKeyPair> accessKeyPair = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
    Builder setType(TypeEnum type) {
      if (!Objects.equals(type, TypeEnum.ACCESS_KEY_PAIR)) {
        throw new IllegalArgumentException(
            String.format("'type' must be '%s' (is '%s')", TypeEnum.ACCESS_KEY_PAIR, type));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_ACCESS_KEY_PAIR, required = true)
    public Builder setAccessKeyPair(RecordingAccessKeyPair accessKeyPair) {
      this.accessKeyPair = OptionalValue.of(accessKeyPair);
      return this;
    }

    public RecordingGcpCredentials build() {
      return new RecordingGcpCredentialsImpl(type, accessKeyPair);
    }
  }
}
