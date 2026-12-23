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
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_CALL_ID,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_SERVICE_ID,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_SESSION_ID,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_EVENT_TIME,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_LOG_LEVEL,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_CODE,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_MESSAGE,
  CallLogEntryDtmfReceivedImpl.JSON_PROPERTY_PAYLOAD
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class CallLogEntryDtmfReceivedImpl implements CallLogEntryDtmfReceived {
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

  private OptionalValue<CallLogDtmfReceivedPayload> payload;

  public CallLogEntryDtmfReceivedImpl() {}

  protected CallLogEntryDtmfReceivedImpl(
      OptionalValue<String> callId,
      OptionalValue<String> serviceId,
      OptionalValue<String> sessionId,
      OptionalValue<Instant> eventTime,
      OptionalValue<CallLogLevel> logLevel,
      OptionalValue<CallLogCode> code,
      OptionalValue<String> message,
      OptionalValue<CallLogDtmfReceivedPayload> payload) {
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
  public CallLogDtmfReceivedPayload getPayload() {
    return payload.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PAYLOAD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CallLogDtmfReceivedPayload> payload() {
    return payload;
  }

  /** Return true if this CallLogEntryDtmfReceived object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CallLogEntryDtmfReceivedImpl callLogEntryDtmfReceived = (CallLogEntryDtmfReceivedImpl) o;
    return Objects.equals(this.callId, callLogEntryDtmfReceived.callId)
        && Objects.equals(this.serviceId, callLogEntryDtmfReceived.serviceId)
        && Objects.equals(this.sessionId, callLogEntryDtmfReceived.sessionId)
        && Objects.equals(this.eventTime, callLogEntryDtmfReceived.eventTime)
        && Objects.equals(this.logLevel, callLogEntryDtmfReceived.logLevel)
        && Objects.equals(this.code, callLogEntryDtmfReceived.code)
        && Objects.equals(this.message, callLogEntryDtmfReceived.message)
        && Objects.equals(this.payload, callLogEntryDtmfReceived.payload);
  }

  @Override
  public int hashCode() {
    return Objects.hash(callId, serviceId, sessionId, eventTime, logLevel, code, message, payload);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CallLogEntryDtmfReceivedImpl {\n");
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
  static class Builder implements CallLogEntryDtmfReceived.Builder {
    OptionalValue<String> callId = OptionalValue.empty();
    OptionalValue<String> serviceId = OptionalValue.empty();
    OptionalValue<String> sessionId = OptionalValue.empty();
    OptionalValue<Instant> eventTime = OptionalValue.empty();
    OptionalValue<CallLogLevel> logLevel = OptionalValue.empty();
    OptionalValue<CallLogCode> code = OptionalValue.of(CallLogCode.DTMF_RECEIVED);
    OptionalValue<String> message = OptionalValue.empty();
    OptionalValue<CallLogDtmfReceivedPayload> payload = OptionalValue.empty();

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
      if (!Objects.equals(code, CallLogCode.DTMF_RECEIVED)) {
        throw new IllegalArgumentException(
            String.format("'code' must be '%s' (is '%s')", CallLogCode.DTMF_RECEIVED, code));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
    public Builder setMessage(String message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_PAYLOAD, required = true)
    public Builder setPayload(CallLogDtmfReceivedPayload payload) {
      this.payload = OptionalValue.of(payload);
      return this;
    }

    public CallLogEntryDtmfReceived build() {
      return new CallLogEntryDtmfReceivedImpl(
          callId, serviceId, sessionId, eventTime, logLevel, code, message, payload);
    }
  }
}
