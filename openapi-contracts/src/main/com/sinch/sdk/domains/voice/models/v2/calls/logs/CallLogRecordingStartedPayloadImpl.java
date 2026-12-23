package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingFormatType;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingType;
import java.util.Objects;

@JsonPropertyOrder({
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_RECORDING_NAME,
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_FORMAT,
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_RECORDING_TYPE,
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_DESTINATION_URL,
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_TRANSCRIPTION_ENABLED,
  CallLogRecordingStartedPayloadImpl.JSON_PROPERTY_TRANSCRIPTION_LOCALE
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogRecordingStartedPayloadImpl implements CallLogRecordingStartedPayload {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_RECORDING_NAME = "recordingName";

  private OptionalValue<String> recordingName;

  public static final String JSON_PROPERTY_FORMAT = "format";

  private OptionalValue<RecordingFormatType> format;

  public static final String JSON_PROPERTY_RECORDING_TYPE = "recordingType";

  private OptionalValue<RecordingType> recordingType;

  public static final String JSON_PROPERTY_DESTINATION_URL = "destinationUrl";

  private OptionalValue<String> destinationUrl;

  public static final String JSON_PROPERTY_TRANSCRIPTION_ENABLED = "transcriptionEnabled";

  private OptionalValue<Boolean> transcriptionEnabled;

  public static final String JSON_PROPERTY_TRANSCRIPTION_LOCALE = "transcriptionLocale";

  private OptionalValue<String> transcriptionLocale;

  public CallLogRecordingStartedPayloadImpl() {}

  protected CallLogRecordingStartedPayloadImpl(
      OptionalValue<String> recordingName,
      OptionalValue<RecordingFormatType> format,
      OptionalValue<RecordingType> recordingType,
      OptionalValue<String> destinationUrl,
      OptionalValue<Boolean> transcriptionEnabled,
      OptionalValue<String> transcriptionLocale) {
    this.recordingName = recordingName;
    this.format = format;
    this.recordingType = recordingType;
    this.destinationUrl = destinationUrl;
    this.transcriptionEnabled = transcriptionEnabled;
    this.transcriptionLocale = transcriptionLocale;
  }

  @JsonIgnore
  public String getRecordingName() {
    return recordingName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RECORDING_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> recordingName() {
    return recordingName;
  }

  @JsonIgnore
  public RecordingFormatType getFormat() {
    return format.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_FORMAT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingFormatType> format() {
    return format;
  }

  @JsonIgnore
  public RecordingType getRecordingType() {
    return recordingType.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RECORDING_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<RecordingType> recordingType() {
    return recordingType;
  }

  @JsonIgnore
  public String getDestinationUrl() {
    return destinationUrl.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESTINATION_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> destinationUrl() {
    return destinationUrl;
  }

  @JsonIgnore
  public Boolean getTranscriptionEnabled() {
    return transcriptionEnabled.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TRANSCRIPTION_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Boolean> transcriptionEnabled() {
    return transcriptionEnabled;
  }

  @JsonIgnore
  public String getTranscriptionLocale() {
    return transcriptionLocale.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TRANSCRIPTION_LOCALE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> transcriptionLocale() {
    return transcriptionLocale;
  }

  /** Return true if this CallLogRecordingStartedPayload object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogRecordingStartedPayloadImpl callLogRecordingStartedPayload =
        (CallLogRecordingStartedPayloadImpl) o;
    return Objects.equals(this.recordingName, callLogRecordingStartedPayload.recordingName)
        && Objects.equals(this.format, callLogRecordingStartedPayload.format)
        && Objects.equals(this.recordingType, callLogRecordingStartedPayload.recordingType)
        && Objects.equals(this.destinationUrl, callLogRecordingStartedPayload.destinationUrl)
        && Objects.equals(
            this.transcriptionEnabled, callLogRecordingStartedPayload.transcriptionEnabled)
        && Objects.equals(
            this.transcriptionLocale, callLogRecordingStartedPayload.transcriptionLocale);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        recordingName,
        format,
        recordingType,
        destinationUrl,
        transcriptionEnabled,
        transcriptionLocale);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogRecordingStartedPayloadImpl {\n");
    sb.append("    recordingName: ").append(toIndentedString(recordingName)).append("\n");
    sb.append("    format: ").append(toIndentedString(format)).append("\n");
    sb.append("    recordingType: ").append(toIndentedString(recordingType)).append("\n");
    sb.append("    destinationUrl: ").append(toIndentedString(destinationUrl)).append("\n");
    sb.append("    transcriptionEnabled: ")
        .append(toIndentedString(transcriptionEnabled))
        .append("\n");
    sb.append("    transcriptionLocale: ")
        .append(toIndentedString(transcriptionLocale))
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
  static class Builder implements CallLogRecordingStartedPayload.Builder {
    OptionalValue<String> recordingName = OptionalValue.empty();
    OptionalValue<RecordingFormatType> format = OptionalValue.empty();
    OptionalValue<RecordingType> recordingType = OptionalValue.empty();
    OptionalValue<String> destinationUrl = OptionalValue.empty();
    OptionalValue<Boolean> transcriptionEnabled = OptionalValue.empty();
    OptionalValue<String> transcriptionLocale = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_RECORDING_NAME, required = true)
    public Builder setRecordingName(String recordingName) {
      this.recordingName = OptionalValue.of(recordingName);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_FORMAT, required = true)
    public Builder setFormat(RecordingFormatType format) {
      this.format = OptionalValue.of(format);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_RECORDING_TYPE, required = true)
    public Builder setRecordingType(RecordingType recordingType) {
      this.recordingType = OptionalValue.of(recordingType);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_DESTINATION_URL, required = true)
    public Builder setDestinationUrl(String destinationUrl) {
      this.destinationUrl = OptionalValue.of(destinationUrl);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TRANSCRIPTION_ENABLED, required = true)
    public Builder setTranscriptionEnabled(Boolean transcriptionEnabled) {
      this.transcriptionEnabled = OptionalValue.of(transcriptionEnabled);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_TRANSCRIPTION_LOCALE, required = true)
    public Builder setTranscriptionLocale(String transcriptionLocale) {
      this.transcriptionLocale = OptionalValue.of(transcriptionLocale);
      return this;
    }

    public CallLogRecordingStartedPayload build() {
      return new CallLogRecordingStartedPayloadImpl(
          recordingName,
          format,
          recordingType,
          destinationUrl,
          transcriptionEnabled,
          transcriptionLocale);
    }
  }
}
