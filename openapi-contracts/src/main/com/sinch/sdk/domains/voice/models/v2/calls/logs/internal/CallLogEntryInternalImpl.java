package com.sinch.sdk.domains.voice.models.v2.calls.logs.internal;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.sinch.sdk.core.models.AbstractOpenApiSchema;
import com.sinch.sdk.core.utils.databind.JSONNavigator;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntry;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdBeepImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdCommandExecutedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdNoBeepImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdResultImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutApiRequestImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutApiResponseImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutSessionInitiatedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallAddedToBridgeImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallAnsweredImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallEndedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallFlowPausedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallIncomingImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallInitiatedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCalloutApiRequestImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCalloutApiResponseImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDialingImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDtmfReceivedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateCallNameImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateMessagesNameImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateRecordingNameImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventProcessingFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventRequestSentImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventResponseReceivedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaCacheHitImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaDownloadedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaPlaybackFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaPlaybackImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryHangupRequestedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryIncomingCallAnsweredImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuInputFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuInputMatchedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuStartedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuTimeoutImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMessageAlreadyStoppedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryPatchApiRequestImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryPlaybackStoppedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDeliveredImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDeliveryFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDeliveryNotificationImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingFinishedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingNotFoundImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingProcessingRetryImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingStartedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingStoppedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallConnectedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallDisconnectedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionDeliveredImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionDeliveryFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionProcessingRetryImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTtsPlaybackFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTtsPlaybackImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryUnknownImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallConnectedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallDisconnectedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallFailedImpl;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayTtsVoiceNotFoundImpl;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The <code>oneOf</code> of the call log entries, discriminated by <code>code</code>.
 *
 * <p>Unlike the other unions, an unknown <code>code</code> does not fail: the API documents the
 * codes as append-only, so the entry is read as a {@link CallLogEntryUnknownImpl}.
 */
@JsonDeserialize(using = CallLogEntryInternalImpl.CallLogEntryInternalImplDeserializer.class)
@JsonSerialize(using = CallLogEntryInternalImpl.CallLogEntryInternalImplSerializer.class)
public class CallLogEntryInternalImpl extends AbstractOpenApiSchema
    implements CallLogEntryInternal {
  private static final Logger log = Logger.getLogger(CallLogEntryInternalImpl.class.getName());

  public static final class CallLogEntryInternalImplSerializer
      extends StdSerializer<CallLogEntryInternalImpl> {
    private static final long serialVersionUID = 1L;

    public CallLogEntryInternalImplSerializer(Class<CallLogEntryInternalImpl> t) {
      super(t);
    }

    public CallLogEntryInternalImplSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CallLogEntryInternalImpl value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static final class CallLogEntryInternalImplDeserializer
      extends StdDeserializer<CallLogEntryInternalImpl> {

    private static final long serialVersionUID = 1L;

    public CallLogEntryInternalImplDeserializer() {
      this(CallLogEntryInternalImpl.class);
    }

    public CallLogEntryInternalImplDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CallLogEntryInternalImpl deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      JsonNode discriminator = tree.get("code");
      String discriminatorValue = null != discriminator ? discriminator.asText() : null;
      Class<?> cls = null != discriminatorValue ? mappings.get(discriminatorValue) : null;
      if (null == cls) {
        log.log(
            Level.FINE,
            "Unknown call log 'code' value ''{0}'': read as CallLogEntryUnknown",
            discriminatorValue);
        cls = CallLogEntryUnknownImpl.class;
      }
      Object deserialized = tree.traverse(jp.getCodec()).readValueAs(cls);
      CallLogEntryInternalImpl ret = new CallLogEntryInternalImpl();
      ret.setActualInstance(deserialized);
      return ret;
    }

    /** Handle deserialization of the 'null' value. */
    @Override
    public CallLogEntryInternalImpl getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "CallLogEntryInternalImpl cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, Class<?>> schemas = new HashMap<>();

  // discriminator value -> class
  private static final Map<String, Class<?>> mappings = new HashMap<>();

  public CallLogEntryInternalImpl() {
    super("oneOf", Boolean.FALSE);
  }

  static {
    schemas.put("CallLogEntryAmdBeepImpl", CallLogEntryAmdBeepImpl.class);
    schemas.put("CallLogEntryAmdCommandExecutedImpl", CallLogEntryAmdCommandExecutedImpl.class);
    schemas.put("CallLogEntryAmdNoBeepImpl", CallLogEntryAmdNoBeepImpl.class);
    schemas.put("CallLogEntryAmdFailedImpl", CallLogEntryAmdFailedImpl.class);
    schemas.put("CallLogEntryAmdResultImpl", CallLogEntryAmdResultImpl.class);
    schemas.put(
        "CallLogEntryBatchCalloutApiRequestImpl", CallLogEntryBatchCalloutApiRequestImpl.class);
    schemas.put(
        "CallLogEntryBatchCalloutApiResponseImpl", CallLogEntryBatchCalloutApiResponseImpl.class);
    schemas.put(
        "CallLogEntryBatchCalloutSessionInitiatedImpl",
        CallLogEntryBatchCalloutSessionInitiatedImpl.class);
    schemas.put("CallLogEntryCallAddedToBridgeImpl", CallLogEntryCallAddedToBridgeImpl.class);
    schemas.put("CallLogEntryCallAnsweredImpl", CallLogEntryCallAnsweredImpl.class);
    schemas.put("CallLogEntryCallEndedImpl", CallLogEntryCallEndedImpl.class);
    schemas.put("CallLogEntryCallFailedImpl", CallLogEntryCallFailedImpl.class);
    schemas.put("CallLogEntryCallFlowPausedImpl", CallLogEntryCallFlowPausedImpl.class);
    schemas.put("CallLogEntryCallIncomingImpl", CallLogEntryCallIncomingImpl.class);
    schemas.put("CallLogEntryCallInitiatedImpl", CallLogEntryCallInitiatedImpl.class);
    schemas.put("CallLogEntryCalloutApiRequestImpl", CallLogEntryCalloutApiRequestImpl.class);
    schemas.put("CallLogEntryCalloutApiResponseImpl", CallLogEntryCalloutApiResponseImpl.class);
    schemas.put("CallLogEntryDialingImpl", CallLogEntryDialingImpl.class);
    schemas.put("CallLogEntryDtmfReceivedImpl", CallLogEntryDtmfReceivedImpl.class);
    schemas.put("CallLogEntryDuplicateCallNameImpl", CallLogEntryDuplicateCallNameImpl.class);
    schemas.put(
        "CallLogEntryDuplicateMessagesNameImpl", CallLogEntryDuplicateMessagesNameImpl.class);
    schemas.put(
        "CallLogEntryDuplicateRecordingNameImpl", CallLogEntryDuplicateRecordingNameImpl.class);
    schemas.put(
        "CallLogEntryEventProcessingFailedImpl", CallLogEntryEventProcessingFailedImpl.class);
    schemas.put("CallLogEntryEventRequestSentImpl", CallLogEntryEventRequestSentImpl.class);
    schemas.put(
        "CallLogEntryEventResponseReceivedImpl", CallLogEntryEventResponseReceivedImpl.class);
    schemas.put(
        "CallLogEntryExternalMediaCacheHitImpl", CallLogEntryExternalMediaCacheHitImpl.class);
    schemas.put(
        "CallLogEntryExternalMediaDownloadedImpl", CallLogEntryExternalMediaDownloadedImpl.class);
    schemas.put(
        "CallLogEntryExternalMediaPlaybackImpl", CallLogEntryExternalMediaPlaybackImpl.class);
    schemas.put(
        "CallLogEntryExternalMediaPlaybackFailedImpl",
        CallLogEntryExternalMediaPlaybackFailedImpl.class);
    schemas.put("CallLogEntryHangupRequestedImpl", CallLogEntryHangupRequestedImpl.class);
    schemas.put("CallLogEntryIncomingCallAnsweredImpl", CallLogEntryIncomingCallAnsweredImpl.class);
    schemas.put("CallLogEntryMenuInputFailedImpl", CallLogEntryMenuInputFailedImpl.class);
    schemas.put("CallLogEntryMenuInputMatchedImpl", CallLogEntryMenuInputMatchedImpl.class);
    schemas.put("CallLogEntryMenuStartedImpl", CallLogEntryMenuStartedImpl.class);
    schemas.put("CallLogEntryMenuTimeoutImpl", CallLogEntryMenuTimeoutImpl.class);
    schemas.put(
        "CallLogEntryMessageAlreadyStoppedImpl", CallLogEntryMessageAlreadyStoppedImpl.class);
    schemas.put("CallLogEntryPatchApiRequestImpl", CallLogEntryPatchApiRequestImpl.class);
    schemas.put("CallLogEntryPlaybackStoppedImpl", CallLogEntryPlaybackStoppedImpl.class);
    schemas.put("CallLogEntryRecordingDeliveredImpl", CallLogEntryRecordingDeliveredImpl.class);
    schemas.put(
        "CallLogEntryRecordingDeliveryFailedImpl", CallLogEntryRecordingDeliveryFailedImpl.class);
    schemas.put(
        "CallLogEntryRecordingDeliveryNotificationImpl",
        CallLogEntryRecordingDeliveryNotificationImpl.class);
    schemas.put("CallLogEntryRecordingFailedImpl", CallLogEntryRecordingFailedImpl.class);
    schemas.put("CallLogEntryRecordingStoppedImpl", CallLogEntryRecordingStoppedImpl.class);
    schemas.put("CallLogEntryRecordingNotFoundImpl", CallLogEntryRecordingNotFoundImpl.class);
    schemas.put("CallLogEntryRecordingFinishedImpl", CallLogEntryRecordingFinishedImpl.class);
    schemas.put(
        "CallLogEntryRecordingProcessingRetryImpl", CallLogEntryRecordingProcessingRetryImpl.class);
    schemas.put("CallLogEntryRecordingStartedImpl", CallLogEntryRecordingStartedImpl.class);
    schemas.put("CallLogEntryStreamCallConnectedImpl", CallLogEntryStreamCallConnectedImpl.class);
    schemas.put(
        "CallLogEntryStreamCallDisconnectedImpl", CallLogEntryStreamCallDisconnectedImpl.class);
    schemas.put("CallLogEntryStreamCallFailedImpl", CallLogEntryStreamCallFailedImpl.class);
    schemas.put(
        "CallLogEntryTranscriptionDeliveredImpl", CallLogEntryTranscriptionDeliveredImpl.class);
    schemas.put(
        "CallLogEntryTranscriptionDeliveryFailedImpl",
        CallLogEntryTranscriptionDeliveryFailedImpl.class);
    schemas.put(
        "CallLogEntryTranscriptionProcessingRetryImpl",
        CallLogEntryTranscriptionProcessingRetryImpl.class);
    schemas.put("CallLogEntryTtsPlaybackImpl", CallLogEntryTtsPlaybackImpl.class);
    schemas.put("CallLogEntryTtsPlaybackFailedImpl", CallLogEntryTtsPlaybackFailedImpl.class);
    schemas.put(
        "CallLogEntryVoiceRelayCallConnectedImpl", CallLogEntryVoiceRelayCallConnectedImpl.class);
    schemas.put(
        "CallLogEntryVoiceRelayCallDisconnectedImpl",
        CallLogEntryVoiceRelayCallDisconnectedImpl.class);
    schemas.put("CallLogEntryVoiceRelayCallFailedImpl", CallLogEntryVoiceRelayCallFailedImpl.class);
    schemas.put(
        "CallLogEntryVoiceRelayTtsVoiceNotFoundImpl",
        CallLogEntryVoiceRelayTtsVoiceNotFoundImpl.class);
    schemas.put("CallLogEntryUnknownImpl", CallLogEntryUnknownImpl.class);
    JSONNavigator.registerDescendants(
        CallLogEntryInternalImpl.class, Collections.unmodifiableMap(schemas));
    // Initialize and register the discriminator mappings.
    mappings.put("CALLOUT_API_REQUEST", CallLogEntryCalloutApiRequestImpl.class);
    mappings.put("CALLOUT_API_RESPONSE", CallLogEntryCalloutApiResponseImpl.class);
    mappings.put("AMD_COMMAND_EXECUTED", CallLogEntryAmdCommandExecutedImpl.class);
    mappings.put("AMD_RESULT", CallLogEntryAmdResultImpl.class);
    mappings.put("AMD_BEEP", CallLogEntryAmdBeepImpl.class);
    mappings.put("CALL_INCOMING", CallLogEntryCallIncomingImpl.class);
    mappings.put("CALL_INITIATED", CallLogEntryCallInitiatedImpl.class);
    mappings.put("DIALING", CallLogEntryDialingImpl.class);
    mappings.put("CALL_ANSWERED", CallLogEntryCallAnsweredImpl.class);
    mappings.put("CALL_ENDED", CallLogEntryCallEndedImpl.class);
    mappings.put("CALL_FAILED", CallLogEntryCallFailedImpl.class);
    mappings.put("CALL_FLOW_PAUSED", CallLogEntryCallFlowPausedImpl.class);
    mappings.put("RECORDING_STARTED", CallLogEntryRecordingStartedImpl.class);
    mappings.put("RECORDING_FINISHED", CallLogEntryRecordingFinishedImpl.class);
    mappings.put("RECORDING_FAILED", CallLogEntryRecordingFailedImpl.class);
    mappings.put("RECORDING_STOPPED", CallLogEntryRecordingStoppedImpl.class);
    mappings.put("RECORDING_NOT_FOUND", CallLogEntryRecordingNotFoundImpl.class);
    mappings.put("RECORDING_DELIVERED", CallLogEntryRecordingDeliveredImpl.class);
    mappings.put("RECORDING_DELIVERY_FAILED", CallLogEntryRecordingDeliveryFailedImpl.class);
    mappings.put("RECORDING_PROCESSING_RETRY", CallLogEntryRecordingProcessingRetryImpl.class);
    mappings.put("TRANSCRIPTION_DELIVERED", CallLogEntryTranscriptionDeliveredImpl.class);
    mappings.put(
        "TRANSCRIPTION_DELIVERY_FAILED", CallLogEntryTranscriptionDeliveryFailedImpl.class);
    mappings.put(
        "TRANSCRIPTION_PROCESSING_RETRY", CallLogEntryTranscriptionProcessingRetryImpl.class);
    mappings.put(
        "RECORDING_DELIVERY_NOTIFICATION", CallLogEntryRecordingDeliveryNotificationImpl.class);
    mappings.put("TTS_PLAYBACK", CallLogEntryTtsPlaybackImpl.class);
    mappings.put("TTS_PLAYBACK_FAILED", CallLogEntryTtsPlaybackFailedImpl.class);
    mappings.put("EXTERNAL_MEDIA_PLAYBACK", CallLogEntryExternalMediaPlaybackImpl.class);
    mappings.put(
        "EXTERNAL_MEDIA_PLAYBACK_FAILED", CallLogEntryExternalMediaPlaybackFailedImpl.class);
    mappings.put("EXTERNAL_MEDIA_DOWNLOADED", CallLogEntryExternalMediaDownloadedImpl.class);
    mappings.put("EXTERNAL_MEDIA_CACHE_HIT", CallLogEntryExternalMediaCacheHitImpl.class);
    mappings.put("PLAYBACK_STOPPED", CallLogEntryPlaybackStoppedImpl.class);
    mappings.put("WEBHOOK_REQUEST_SENT", CallLogEntryEventRequestSentImpl.class);
    mappings.put("WEBHOOK_RESPONSE_RECEIVED", CallLogEntryEventResponseReceivedImpl.class);
    mappings.put("WEBHOOK_PROCESSING_FAILED", CallLogEntryEventProcessingFailedImpl.class);
    mappings.put("HANGUP_REQUESTED", CallLogEntryHangupRequestedImpl.class);
    mappings.put("INCOMING_CALL_ANSWERED", CallLogEntryIncomingCallAnsweredImpl.class);
    mappings.put("CALL_ADDED_TO_BRIDGE", CallLogEntryCallAddedToBridgeImpl.class);
    mappings.put("BATCH_CALLOUT_API_REQUEST", CallLogEntryBatchCalloutApiRequestImpl.class);
    mappings.put("BATCH_CALLOUT_API_RESPONSE", CallLogEntryBatchCalloutApiResponseImpl.class);
    mappings.put(
        "BATCH_CALLOUT_SESSION_INITIATED", CallLogEntryBatchCalloutSessionInitiatedImpl.class);
    mappings.put("PATCH_API_REQUEST", CallLogEntryPatchApiRequestImpl.class);
    mappings.put("MENU_STARTED", CallLogEntryMenuStartedImpl.class);
    mappings.put("DTMF_RECEIVED", CallLogEntryDtmfReceivedImpl.class);
    mappings.put("MENU_INPUT_MATCHED", CallLogEntryMenuInputMatchedImpl.class);
    mappings.put("MENU_INPUT_FAILED", CallLogEntryMenuInputFailedImpl.class);
    mappings.put("MENU_TIMEOUT", CallLogEntryMenuTimeoutImpl.class);
    mappings.put("DUPLICATE_MESSAGES_NAME", CallLogEntryDuplicateMessagesNameImpl.class);
    mappings.put("DUPLICATE_RECORDING_NAME", CallLogEntryDuplicateRecordingNameImpl.class);
    mappings.put("DUPLICATE_CALL_NAME", CallLogEntryDuplicateCallNameImpl.class);
    mappings.put("MESSAGE_ALREADY_STOPPED", CallLogEntryMessageAlreadyStoppedImpl.class);
    mappings.put("AMD_NO_BEEP", CallLogEntryAmdNoBeepImpl.class);
    mappings.put("AMD_FAILED", CallLogEntryAmdFailedImpl.class);
    mappings.put("VOICE_RELAY_CALL_CONNECTED", CallLogEntryVoiceRelayCallConnectedImpl.class);
    mappings.put("VOICE_RELAY_CALL_DISCONNECTED", CallLogEntryVoiceRelayCallDisconnectedImpl.class);
    mappings.put("VOICE_RELAY_CALL_FAILED", CallLogEntryVoiceRelayCallFailedImpl.class);
    mappings.put(
        "VOICE_RELAY_TTS_VOICE_NOT_FOUND", CallLogEntryVoiceRelayTtsVoiceNotFoundImpl.class);
    mappings.put("STREAM_CALL_CONNECTED", CallLogEntryStreamCallConnectedImpl.class);
    mappings.put("STREAM_CALL_DISCONNECTED", CallLogEntryStreamCallDisconnectedImpl.class);
    mappings.put("STREAM_CALL_FAILED", CallLogEntryStreamCallFailedImpl.class);
    JSONNavigator.registerDiscriminator(CallLogEntryInternalImpl.class, "code", mappings);
  }

  @Override
  public Map<String, Class<?>> getSchemas() {
    return CallLogEntryInternalImpl.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas (the <code>CallLogEntry*Impl</code> classes).
   */
  @Override
  public void setActualInstance(Object instance) {
    for (Class<?> schema : schemas.values()) {
      if (JSONNavigator.isInstanceOf(schema, instance, new HashSet<Class<?>>())) {
        super.setActualInstance(instance);
        return;
      }
    }
    throw new RuntimeException(
        "Invalid instance type. Must be one of the CallLogEntry*Impl classes");
  }

  /**
   * Get the actual instance, one of the <code>CallLogEntry*Impl</code> classes
   *
   * @return The actual instance
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  public static class Deserializer extends StdDeserializer<CallLogEntry> {

    public Deserializer() {
      this(null);
    }

    public Deserializer(Class<CallLogEntry> vc) {
      super(vc);
    }

    @Override
    public CallLogEntry deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {

      Object deserialized = jp.readValueAs(CallLogEntryInternalImpl.class).getActualInstance();
      if (null == deserialized) {
        return null;
      }
      if (!(deserialized instanceof CallLogEntry)) {
        log.log(Level.SEVERE, "Input data does not match schema ", deserialized);
        return null;
      }

      return (CallLogEntry) deserialized;
    }
  }
}
