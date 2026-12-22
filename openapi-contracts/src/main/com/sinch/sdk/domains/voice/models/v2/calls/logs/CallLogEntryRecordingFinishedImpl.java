package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.time.Instant;
import java.util.Objects;

@JsonPropertyOrder({
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_CALL_ID,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_SERVICE_ID,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_SESSION_ID,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_EVENT_TIME,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_LOG_LEVEL,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_CODE,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_MESSAGE,
  CallLogEntryRecordingFinishedImpl.JSON_PROPERTY_PAYLOAD
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogEntryRecordingFinishedImpl implements CallLogEntryRecordingFinished {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_CALL_ID = "callId";

  private OptionalValue<String> callId;

  public static final String JSON_PROPERTY_SERVICE_ID = "serviceId";

  private OptionalValue<String> serviceId;

  public static final String JSON_PROPERTY_SESSION_ID = "sessionId";

  private OptionalValue<String> sessionId;

  public static final String JSON_PROPERTY_EVENT_TIME = "eventTime";

  private OptionalValue<Instant> eventTime;

  public static final String JSON_PROPERTY_LOG_LEVEL = "logLevel";

  private OptionalValue<CallLogLevel> logLevel;

  public static final String JSON_PROPERTY_CODE = "code";

  private OptionalValue<CallLogCode> code;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<String> message;

  public static final String JSON_PROPERTY_PAYLOAD = "payload";

  private OptionalValue<CallLogRecordingFinishedPayload> payload;

  public CallLogEntryRecordingFinishedImpl() {}

  protected CallLogEntryRecordingFinishedImpl(
      OptionalValue<String> callId,
      OptionalValue<String> serviceId,
      OptionalValue<String> sessionId,
      OptionalValue<Instant> eventTime,
      OptionalValue<CallLogLevel> logLevel,
      OptionalValue<CallLogCode> code,
      OptionalValue<String> message,
      OptionalValue<CallLogRecordingFinishedPayload> payload) {
    this.callId = callId;
    this.serviceId = serviceId;
    this.sessionId = sessionId;
    this.eventTime = eventTime;
    this.logLevel = logLevel;
    this.code = code;
    this.message = message;
    this.payload = payload;
  }

  @JsonIgnore
  public String getCallId() {
    return callId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> callId() {
    return callId;
  }

  @JsonIgnore
  public String getServiceId() {
    return serviceId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SERVICE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> serviceId() {
    return serviceId;
  }

  @JsonIgnore
  public String getSessionId() {
    return sessionId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SESSION_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> sessionId() {
    return sessionId;
  }

  @JsonIgnore
  public Instant getEventTime() {
    return eventTime.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EVENT_TIME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<Instant> eventTime() {
    return eventTime;
  }

  @JsonIgnore
  public CallLogLevel getLogLevel() {
    return logLevel.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LOG_LEVEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogLevel> logLevel() {
    return logLevel;
  }

  @JsonIgnore
  public CallLogCode getCode() {
    return code.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogCode> code() {
    return code;
  }

  @JsonIgnore
  public String getMessage() {
    return message.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> message() {
    return message;
  }

  @JsonIgnore
  public CallLogRecordingFinishedPayload getPayload() {
    return payload.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PAYLOAD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogRecordingFinishedPayload> payload() {
    return payload;
  }

  /** Return true if this CallLogEntryRecordingFinished object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogEntryRecordingFinishedImpl callLogEntryRecordingFinished =
        (CallLogEntryRecordingFinishedImpl) o;
    return Objects.equals(this.callId, callLogEntryRecordingFinished.callId)
        && Objects.equals(this.serviceId, callLogEntryRecordingFinished.serviceId)
        && Objects.equals(this.sessionId, callLogEntryRecordingFinished.sessionId)
        && Objects.equals(this.eventTime, callLogEntryRecordingFinished.eventTime)
        && Objects.equals(this.logLevel, callLogEntryRecordingFinished.logLevel)
        && Objects.equals(this.code, callLogEntryRecordingFinished.code)
        && Objects.equals(this.message, callLogEntryRecordingFinished.message)
        && Objects.equals(this.payload, callLogEntryRecordingFinished.payload);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callId, serviceId, sessionId, eventTime, logLevel, code, message, payload);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogEntryRecordingFinishedImpl {\n");
    sb.append("    callId: ").append(toIndentedString(callId)).append("\n");
    sb.append("    serviceId: ").append(toIndentedString(serviceId)).append("\n");
    sb.append("    sessionId: ").append(toIndentedString(sessionId)).append("\n");
    sb.append("    eventTime: ").append(toIndentedString(eventTime)).append("\n");
    sb.append("    logLevel: ").append(toIndentedString(logLevel)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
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
  static class Builder implements CallLogEntryRecordingFinished.Builder {
    OptionalValue<String> callId = OptionalValue.empty();
    OptionalValue<String> serviceId = OptionalValue.empty();
    OptionalValue<String> sessionId = OptionalValue.empty();
    OptionalValue<Instant> eventTime = OptionalValue.empty();
    OptionalValue<CallLogLevel> logLevel = OptionalValue.empty();
    OptionalValue<CallLogCode> code = OptionalValue.of(CallLogCode.RECORDING_FINISHED);
    OptionalValue<String> message = OptionalValue.empty();
    OptionalValue<CallLogRecordingFinishedPayload> payload = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_CALL_ID, required = true)
    public Builder setCallId(String callId) {
      this.callId = OptionalValue.of(callId);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_SERVICE_ID)
    public Builder setServiceId(String serviceId) {
      this.serviceId = OptionalValue.of(serviceId);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_SESSION_ID)
    public Builder setSessionId(String sessionId) {
      this.sessionId = OptionalValue.of(sessionId);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_EVENT_TIME, required = true)
    public Builder setEventTime(Instant eventTime) {
      this.eventTime = OptionalValue.of(eventTime);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_LOG_LEVEL, required = true)
    public Builder setLogLevel(CallLogLevel logLevel) {
      this.logLevel = OptionalValue.of(logLevel);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_CODE, required = true)
    Builder setCode(CallLogCode code) {
      if (!Objects.equals(code, CallLogCode.RECORDING_FINISHED)) {
        throw new IllegalArgumentException(
            String.format("'code' must be '%s' (is '%s')", CallLogCode.RECORDING_FINISHED, code));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_PAYLOAD, required = true)
    public Builder setPayload(CallLogRecordingFinishedPayload payload) {
      this.payload = OptionalValue.of(payload);
      return this;
    }

    public CallLogEntryRecordingFinished build() {
      return new CallLogEntryRecordingFinishedImpl(
          callId, serviceId, sessionId, eventTime, logLevel, code, message, payload);
    }
  }
}
