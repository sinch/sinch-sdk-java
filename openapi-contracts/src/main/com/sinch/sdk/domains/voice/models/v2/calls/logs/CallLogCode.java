package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Identifies the event a log entry records. New values may be added; clients must tolerate unknown
 * codes.
 */
public class CallLogCode extends EnumDynamic<String, CallLogCode> {

  /** Callout API request received. */
  public static final CallLogCode CALLOUT_API_REQUEST = new CallLogCode("CALLOUT_API_REQUEST");

  /** Callout API response sent. */
  public static final CallLogCode CALLOUT_API_RESPONSE = new CallLogCode("CALLOUT_API_RESPONSE");

  /** Answering machine detection started for the call. */
  public static final CallLogCode AMD_COMMAND_EXECUTED = new CallLogCode("AMD_COMMAND_EXECUTED");

  /** Answering machine detection reached a result. */
  public static final CallLogCode AMD_RESULT = new CallLogCode("AMD_RESULT");

  /** Answering machine detection detected the voicemail beep. */
  public static final CallLogCode AMD_BEEP = new CallLogCode("AMD_BEEP");

  /** Inbound call received. */
  public static final CallLogCode CALL_INCOMING = new CallLogCode("CALL_INCOMING");

  /** Outbound call leg initiated. */
  public static final CallLogCode CALL_INITIATED = new CallLogCode("CALL_INITIATED");

  /** Call leg is being dialed. */
  public static final CallLogCode DIALING = new CallLogCode("DIALING");

  /** Outbound call leg answered. */
  public static final CallLogCode CALL_ANSWERED = new CallLogCode("CALL_ANSWERED");

  /** Call disconnected. */
  public static final CallLogCode CALL_ENDED = new CallLogCode("CALL_ENDED");

  /** Call failed to connect. */
  public static final CallLogCode CALL_FAILED = new CallLogCode("CALL_FAILED");

  /** Call flow paused (<code>pause</code> SVAML command). */
  public static final CallLogCode CALL_FLOW_PAUSED = new CallLogCode("CALL_FLOW_PAUSED");

  /** Recording started. */
  public static final CallLogCode RECORDING_STARTED = new CallLogCode("RECORDING_STARTED");

  /** Recording finished. */
  public static final CallLogCode RECORDING_FINISHED = new CallLogCode("RECORDING_FINISHED");

  /** Recording failed. */
  public static final CallLogCode RECORDING_FAILED = new CallLogCode("RECORDING_FAILED");

  /** Recording stopped (<code>stopRecording</code> SVAML command). */
  public static final CallLogCode RECORDING_STOPPED = new CallLogCode("RECORDING_STOPPED");

  /**
   * Stop requested for a recording that was never started or has already finished; nothing was
   * stopped.
   */
  public static final CallLogCode RECORDING_NOT_FOUND = new CallLogCode("RECORDING_NOT_FOUND");

  /** Recording delivered to its destination. */
  public static final CallLogCode RECORDING_DELIVERED = new CallLogCode("RECORDING_DELIVERED");

  /** Recording delivery failed. */
  public static final CallLogCode RECORDING_DELIVERY_FAILED =
      new CallLogCode("RECORDING_DELIVERY_FAILED");

  /** Recording processing retried. */
  public static final CallLogCode RECORDING_PROCESSING_RETRY =
      new CallLogCode("RECORDING_PROCESSING_RETRY");

  /** Transcription delivered to its destination. */
  public static final CallLogCode TRANSCRIPTION_DELIVERED =
      new CallLogCode("TRANSCRIPTION_DELIVERED");

  /** Transcription delivery failed. */
  public static final CallLogCode TRANSCRIPTION_DELIVERY_FAILED =
      new CallLogCode("TRANSCRIPTION_DELIVERY_FAILED");

  /** Transcription processing retried. */
  public static final CallLogCode TRANSCRIPTION_PROCESSING_RETRY =
      new CallLogCode("TRANSCRIPTION_PROCESSING_RETRY");

  /** Recording delivery notification sent. */
  public static final CallLogCode RECORDING_DELIVERY_NOTIFICATION =
      new CallLogCode("RECORDING_DELIVERY_NOTIFICATION");

  /** Text-to-speech playback started. */
  public static final CallLogCode TTS_PLAYBACK = new CallLogCode("TTS_PLAYBACK");

  /** Text-to-speech playback failed. */
  public static final CallLogCode TTS_PLAYBACK_FAILED = new CallLogCode("TTS_PLAYBACK_FAILED");

  /** External media playback started. */
  public static final CallLogCode EXTERNAL_MEDIA_PLAYBACK =
      new CallLogCode("EXTERNAL_MEDIA_PLAYBACK");

  /** External media playback failed. */
  public static final CallLogCode EXTERNAL_MEDIA_PLAYBACK_FAILED =
      new CallLogCode("EXTERNAL_MEDIA_PLAYBACK_FAILED");

  /** External media file downloaded. */
  public static final CallLogCode EXTERNAL_MEDIA_DOWNLOADED =
      new CallLogCode("EXTERNAL_MEDIA_DOWNLOADED");

  /** External media served from cache. */
  public static final CallLogCode EXTERNAL_MEDIA_CACHE_HIT =
      new CallLogCode("EXTERNAL_MEDIA_CACHE_HIT");

  /** Message playback stopped (<code>stopMessages</code> SVAML command). */
  public static final CallLogCode PLAYBACK_STOPPED = new CallLogCode("PLAYBACK_STOPPED");

  /** Webhook request sent to the customer backend. */
  public static final CallLogCode WEBHOOK_REQUEST_SENT = new CallLogCode("WEBHOOK_REQUEST_SENT");

  /** Webhook response received. */
  public static final CallLogCode WEBHOOK_RESPONSE_RECEIVED =
      new CallLogCode("WEBHOOK_RESPONSE_RECEIVED");

  /** Webhook delivery or response processing failed. */
  public static final CallLogCode WEBHOOK_PROCESSING_FAILED =
      new CallLogCode("WEBHOOK_PROCESSING_FAILED");

  /** Hangup requested (<code>hangup</code> SVAML command). */
  public static final CallLogCode HANGUP_REQUESTED = new CallLogCode("HANGUP_REQUESTED");

  /** Inbound call answered by the platform. */
  public static final CallLogCode INCOMING_CALL_ANSWERED =
      new CallLogCode("INCOMING_CALL_ANSWERED");

  /** Call added to a bridge. */
  public static final CallLogCode CALL_ADDED_TO_BRIDGE = new CallLogCode("CALL_ADDED_TO_BRIDGE");

  /** Batch callout API request received. */
  public static final CallLogCode BATCH_CALLOUT_API_REQUEST =
      new CallLogCode("BATCH_CALLOUT_API_REQUEST");

  /** Batch callout API response sent. */
  public static final CallLogCode BATCH_CALLOUT_API_RESPONSE =
      new CallLogCode("BATCH_CALLOUT_API_RESPONSE");

  /** Session initiated from a batch. */
  public static final CallLogCode BATCH_CALLOUT_SESSION_INITIATED =
      new CallLogCode("BATCH_CALLOUT_SESSION_INITIATED");

  /** Patch (update call) API request received. */
  public static final CallLogCode PATCH_API_REQUEST = new CallLogCode("PATCH_API_REQUEST");

  /** Menu input collection started. */
  public static final CallLogCode MENU_STARTED = new CallLogCode("MENU_STARTED");

  /** DTMF input received. */
  public static final CallLogCode DTMF_RECEIVED = new CallLogCode("DTMF_RECEIVED");

  /** Menu input matched a configured option. */
  public static final CallLogCode MENU_INPUT_MATCHED = new CallLogCode("MENU_INPUT_MATCHED");

  /** Menu input did not match any configured option. */
  public static final CallLogCode MENU_INPUT_FAILED = new CallLogCode("MENU_INPUT_FAILED");

  /** Menu input collection timed out. */
  public static final CallLogCode MENU_TIMEOUT = new CallLogCode("MENU_TIMEOUT");

  /** A command reused a <code>messagesName</code> already in use; the command was dropped. */
  public static final CallLogCode DUPLICATE_MESSAGES_NAME =
      new CallLogCode("DUPLICATE_MESSAGES_NAME");

  /**
   * A recording reused a <code>recordingName</code> already in use; the <code>onFailure</code>
   * commands were executed.
   */
  public static final CallLogCode DUPLICATE_RECORDING_NAME =
      new CallLogCode("DUPLICATE_RECORDING_NAME");

  /**
   * A call leg reused a <code>callName</code> already in use; the <code>onFailure</code> commands
   * were executed.
   */
  public static final CallLogCode DUPLICATE_CALL_NAME = new CallLogCode("DUPLICATE_CALL_NAME");

  /** Stop requested for a message that was no longer playing. */
  public static final CallLogCode MESSAGE_ALREADY_STOPPED =
      new CallLogCode("MESSAGE_ALREADY_STOPPED");

  /** Answering machine detection finished without detecting a beep. */
  public static final CallLogCode AMD_NO_BEEP = new CallLogCode("AMD_NO_BEEP");

  /** Answering machine detection could not be started or ended without a result. */
  public static final CallLogCode AMD_FAILED = new CallLogCode("AMD_FAILED");

  /** Call leg connected to the Voice Relay service. */
  public static final CallLogCode VOICE_RELAY_CALL_CONNECTED =
      new CallLogCode("VOICE_RELAY_CALL_CONNECTED");

  /** Call leg disconnected from the Voice Relay service. */
  public static final CallLogCode VOICE_RELAY_CALL_DISCONNECTED =
      new CallLogCode("VOICE_RELAY_CALL_DISCONNECTED");

  /** Voice Relay connection failed. */
  public static final CallLogCode VOICE_RELAY_CALL_FAILED =
      new CallLogCode("VOICE_RELAY_CALL_FAILED");

  /** Voice Relay hung up the call because the requested text-to-speech voice was not found. */
  public static final CallLogCode VOICE_RELAY_TTS_VOICE_NOT_FOUND =
      new CallLogCode("VOICE_RELAY_TTS_VOICE_NOT_FOUND");

  /** Call leg connected to a WebSocket stream endpoint. */
  public static final CallLogCode STREAM_CALL_CONNECTED = new CallLogCode("STREAM_CALL_CONNECTED");

  /** Call leg disconnected from a WebSocket stream endpoint. */
  public static final CallLogCode STREAM_CALL_DISCONNECTED =
      new CallLogCode("STREAM_CALL_DISCONNECTED");

  /** WebSocket stream connection failed. */
  public static final CallLogCode STREAM_CALL_FAILED = new CallLogCode("STREAM_CALL_FAILED");

  private static final EnumSupportDynamic<String, CallLogCode> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogCode.class,
          CallLogCode::new,
          Arrays.asList(
              CALLOUT_API_REQUEST,
              CALLOUT_API_RESPONSE,
              AMD_COMMAND_EXECUTED,
              AMD_RESULT,
              AMD_BEEP,
              CALL_INCOMING,
              CALL_INITIATED,
              DIALING,
              CALL_ANSWERED,
              CALL_ENDED,
              CALL_FAILED,
              CALL_FLOW_PAUSED,
              RECORDING_STARTED,
              RECORDING_FINISHED,
              RECORDING_FAILED,
              RECORDING_STOPPED,
              RECORDING_NOT_FOUND,
              RECORDING_DELIVERED,
              RECORDING_DELIVERY_FAILED,
              RECORDING_PROCESSING_RETRY,
              TRANSCRIPTION_DELIVERED,
              TRANSCRIPTION_DELIVERY_FAILED,
              TRANSCRIPTION_PROCESSING_RETRY,
              RECORDING_DELIVERY_NOTIFICATION,
              TTS_PLAYBACK,
              TTS_PLAYBACK_FAILED,
              EXTERNAL_MEDIA_PLAYBACK,
              EXTERNAL_MEDIA_PLAYBACK_FAILED,
              EXTERNAL_MEDIA_DOWNLOADED,
              EXTERNAL_MEDIA_CACHE_HIT,
              PLAYBACK_STOPPED,
              WEBHOOK_REQUEST_SENT,
              WEBHOOK_RESPONSE_RECEIVED,
              WEBHOOK_PROCESSING_FAILED,
              HANGUP_REQUESTED,
              INCOMING_CALL_ANSWERED,
              CALL_ADDED_TO_BRIDGE,
              BATCH_CALLOUT_API_REQUEST,
              BATCH_CALLOUT_API_RESPONSE,
              BATCH_CALLOUT_SESSION_INITIATED,
              PATCH_API_REQUEST,
              MENU_STARTED,
              DTMF_RECEIVED,
              MENU_INPUT_MATCHED,
              MENU_INPUT_FAILED,
              MENU_TIMEOUT,
              DUPLICATE_MESSAGES_NAME,
              DUPLICATE_RECORDING_NAME,
              DUPLICATE_CALL_NAME,
              MESSAGE_ALREADY_STOPPED,
              AMD_NO_BEEP,
              AMD_FAILED,
              VOICE_RELAY_CALL_CONNECTED,
              VOICE_RELAY_CALL_DISCONNECTED,
              VOICE_RELAY_CALL_FAILED,
              VOICE_RELAY_TTS_VOICE_NOT_FOUND,
              STREAM_CALL_CONNECTED,
              STREAM_CALL_DISCONNECTED,
              STREAM_CALL_FAILED));

  private CallLogCode(String value) {
    super(value);
  }

  public static Stream<CallLogCode> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogCode from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogCode e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
