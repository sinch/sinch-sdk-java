package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({
  TranscriptionOptionsImpl.JSON_PROPERTY_IS_ENABLED,
  TranscriptionOptionsImpl.JSON_PROPERTY_LOCALE,
  TranscriptionOptionsImpl.JSON_PROPERTY_DESTINATION
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class TranscriptionOptionsImpl implements TranscriptionOptions {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_IS_ENABLED = "isEnabled";

  private OptionalValue<Boolean> isEnabled;

  public static final String JSON_PROPERTY_LOCALE = "locale";

  private OptionalValue<String> locale;

  public static final String JSON_PROPERTY_DESTINATION = "destination";

  private OptionalValue<RecordingDestination> destination;

  public TranscriptionOptionsImpl() {}

  protected TranscriptionOptionsImpl(
      OptionalValue<Boolean> isEnabled,
      OptionalValue<String> locale,
      OptionalValue<RecordingDestination> destination) {
    this.isEnabled = isEnabled;
    this.locale = locale;
    this.destination = destination;
  }

  @JsonIgnore
  public Boolean getIsEnabled() {
    return isEnabled.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_IS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Boolean> isEnabled() {
    return isEnabled;
  }

  @JsonIgnore
  public String getLocale() {
    return locale.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LOCALE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> locale() {
    return locale;
  }

  @JsonIgnore
  public RecordingDestination getDestination() {
    return destination.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESTINATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<RecordingDestination> destination() {
    return destination;
  }

  /** Return true if this TranscriptionOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TranscriptionOptionsImpl transcriptionOptions = (TranscriptionOptionsImpl) o;
    return Objects.equals(this.isEnabled, transcriptionOptions.isEnabled)
        && Objects.equals(this.locale, transcriptionOptions.locale)
        && Objects.equals(this.destination, transcriptionOptions.destination);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isEnabled, locale, destination);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TranscriptionOptionsImpl {\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
    sb.append("    locale: ").append(toIndentedString(locale)).append("\n");
    sb.append("    destination: ").append(toIndentedString(destination)).append("\n");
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
  static class Builder implements TranscriptionOptions.Builder {
    OptionalValue<Boolean> isEnabled = OptionalValue.empty();
    OptionalValue<String> locale = OptionalValue.empty();
    OptionalValue<RecordingDestination> destination = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_IS_ENABLED, required = true)
    public Builder setIsEnabled(Boolean isEnabled) {
      this.isEnabled = OptionalValue.of(isEnabled);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_LOCALE)
    public Builder setLocale(String locale) {
      this.locale = OptionalValue.of(locale);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_DESTINATION)
    public Builder setDestination(RecordingDestination destination) {
      this.destination = OptionalValue.of(destination);
      return this;
    }

    public TranscriptionOptions build() {
      return new TranscriptionOptionsImpl(isEnabled, locale, destination);
    }
  }
}
