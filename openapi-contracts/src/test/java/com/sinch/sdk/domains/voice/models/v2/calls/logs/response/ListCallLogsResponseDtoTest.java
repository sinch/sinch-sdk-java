package com.sinch.sdk.domains.voice.models.v2.calls.logs.response;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.voice.models.v2.CallReason;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogCallEndResult;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogCallEndedPayload;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogCode;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntry;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdBeep;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdCommandExecuted;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdNoBeep;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryAmdResult;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutApiRequest;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutApiResponse;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryBatchCalloutSessionInitiated;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallAddedToBridge;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallAnswered;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallEnded;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallFlowPaused;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallIncoming;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCallInitiated;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCalloutApiRequest;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryCalloutApiResponse;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDialing;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDtmfReceived;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateCallName;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateMessagesName;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryDuplicateRecordingName;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventProcessingFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventRequestSent;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryEventResponseReceived;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaCacheHit;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaDownloaded;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaPlayback;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryExternalMediaPlaybackFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryHangupRequested;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryIncomingCallAnswered;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuInputFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuInputMatched;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuStarted;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMenuTimeout;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryMessageAlreadyStopped;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryPatchApiRequest;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryPlaybackStopped;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDelivered;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDeliveryFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingDeliveryNotification;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingFinished;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingNotFound;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingProcessingRetry;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingStarted;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryRecordingStopped;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallConnected;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallDisconnected;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryStreamCallFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionDelivered;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionDeliveryFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTranscriptionProcessingRetry;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTtsPlayback;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryTtsPlaybackFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryUnknown;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallConnected;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallDisconnected;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayCallFailed;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryVoiceRelayTtsVoiceNotFound;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEventRequestSentPayload;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogLevel;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class ListCallLogsResponseDtoTest extends BaseTest {

  public static final CallLogEntryCallEnded expectedCallEnded =
      CallLogEntryCallEnded.builder()
          .setCallId("01ARZ3NDEKTSV4RRFFQ69G5FAA")
          .setServiceId("6e124178-c29d-46a5-943c-5c2ae544aade")
          .setSessionId("01BX5ZZKBKACTAV9WEVGEMMVRB")
          .setEventTime(Instant.parse("2026-01-01T12:00:00.123Z"))
          .setLogLevel(CallLogLevel.INFO)
          .setMessage("Call ended")
          .setPayload(
              CallLogCallEndedPayload.builder()
                  .setResult(CallLogCallEndResult.COMPLETED)
                  .setReason(CallReason.CALLEE_HANGUP)
                  .build())
          .build();

  public static final CallLogEntryCallAnswered expectedCallAnswered =
      CallLogEntryCallAnswered.builder()
          .setCallId("01ARZ3NDEKTSV4RRFFQ69G5FAA")
          .setServiceId("6e124178-c29d-46a5-943c-5c2ae544aade")
          .setSessionId("01BX5ZZKBKACTAV9WEVGEMMVRB")
          .setEventTime(Instant.parse("2026-01-01T12:00:00.123Z"))
          .setLogLevel(CallLogLevel.INFO)
          .setMessage("Call answered")
          .setPayload(Collections.emptyMap())
          .build();

  static final Map<String, Object> unknownPayload = new HashMap<>();

  static {
    unknownPayload.put("newProperty", "value");
    unknownPayload.put("count", 3);
  }

  public static final CallLogEntryUnknown expectedUnknown =
      CallLogEntryUnknown.builder()
          .setCallId("01ARZ3NDEKTSV4RRFFQ69G5FAA")
          .setEventTime(Instant.parse("2026-01-01T12:00:00.123Z"))
          .setLogLevel(CallLogLevel.INFO)
          .setCode(CallLogCode.from("SOME_FUTURE_CODE"))
          .setMessage("Something new")
          .setPayload(unknownPayload)
          .build();

  // One entry per code, in the order of the fixture, then the unknown one
  static final List<Class<? extends CallLogEntry>> expectedTypes =
      Arrays.asList(
          CallLogEntryCalloutApiRequest.class,
          CallLogEntryCalloutApiResponse.class,
          CallLogEntryAmdCommandExecuted.class,
          CallLogEntryAmdResult.class,
          CallLogEntryAmdBeep.class,
          CallLogEntryCallIncoming.class,
          CallLogEntryCallInitiated.class,
          CallLogEntryDialing.class,
          CallLogEntryCallAnswered.class,
          CallLogEntryCallEnded.class,
          CallLogEntryCallFailed.class,
          CallLogEntryCallFlowPaused.class,
          CallLogEntryRecordingStarted.class,
          CallLogEntryRecordingFinished.class,
          CallLogEntryRecordingFailed.class,
          CallLogEntryRecordingStopped.class,
          CallLogEntryRecordingNotFound.class,
          CallLogEntryRecordingDelivered.class,
          CallLogEntryRecordingDeliveryFailed.class,
          CallLogEntryRecordingProcessingRetry.class,
          CallLogEntryTranscriptionDelivered.class,
          CallLogEntryTranscriptionDeliveryFailed.class,
          CallLogEntryTranscriptionProcessingRetry.class,
          CallLogEntryRecordingDeliveryNotification.class,
          CallLogEntryTtsPlayback.class,
          CallLogEntryTtsPlaybackFailed.class,
          CallLogEntryExternalMediaPlayback.class,
          CallLogEntryExternalMediaPlaybackFailed.class,
          CallLogEntryExternalMediaDownloaded.class,
          CallLogEntryExternalMediaCacheHit.class,
          CallLogEntryPlaybackStopped.class,
          CallLogEntryEventRequestSent.class,
          CallLogEntryEventResponseReceived.class,
          CallLogEntryEventProcessingFailed.class,
          CallLogEntryHangupRequested.class,
          CallLogEntryIncomingCallAnswered.class,
          CallLogEntryCallAddedToBridge.class,
          CallLogEntryBatchCalloutApiRequest.class,
          CallLogEntryBatchCalloutApiResponse.class,
          CallLogEntryBatchCalloutSessionInitiated.class,
          CallLogEntryPatchApiRequest.class,
          CallLogEntryMenuStarted.class,
          CallLogEntryDtmfReceived.class,
          CallLogEntryMenuInputMatched.class,
          CallLogEntryMenuInputFailed.class,
          CallLogEntryMenuTimeout.class,
          CallLogEntryDuplicateMessagesName.class,
          CallLogEntryDuplicateRecordingName.class,
          CallLogEntryDuplicateCallName.class,
          CallLogEntryMessageAlreadyStopped.class,
          CallLogEntryAmdNoBeep.class,
          CallLogEntryAmdFailed.class,
          CallLogEntryVoiceRelayCallConnected.class,
          CallLogEntryVoiceRelayCallDisconnected.class,
          CallLogEntryVoiceRelayCallFailed.class,
          CallLogEntryVoiceRelayTtsVoiceNotFound.class,
          CallLogEntryStreamCallConnected.class,
          CallLogEntryStreamCallDisconnected.class,
          CallLogEntryStreamCallFailed.class,
          CallLogEntryUnknown.class);

  @GivenTextResource("/domains/voice/v2/calls/logs/ListCallLogsResponseDto.json")
  String jsonListCallLogsResponse;

  @Test
  void deserializeEveryCode() throws JsonProcessingException {
    ListCallLogsResponse deserialized =
        objectMapper.readValue(jsonListCallLogsResponse, ListCallLogsResponse.class);

    List<CallLogEntry> logs = deserialized.getLogs();
    Assertions.assertEquals(expectedTypes.size(), logs.size());
    for (int i = 0; i < logs.size(); i++) {
      Assertions.assertInstanceOf(expectedTypes.get(i), logs.get(i), "entry " + i);
    }
  }

  @Test
  void serializeEveryCode() throws JsonProcessingException, JSONException {
    ListCallLogsResponse deserialized =
        objectMapper.readValue(jsonListCallLogsResponse, ListCallLogsResponse.class);

    String serializedString = objectMapper.writeValueAsString(deserialized);

    JSONAssert.assertEquals(jsonListCallLogsResponse, serializedString, true);
  }

  @Test
  void deserializeTypedEntries() throws JsonProcessingException {
    List<CallLogEntry> logs =
        objectMapper.readValue(jsonListCallLogsResponse, ListCallLogsResponse.class).getLogs();

    TestHelpers.recursiveEquals(find(logs, CallLogCode.CALL_ENDED), expectedCallEnded);
    TestHelpers.recursiveEquals(find(logs, CallLogCode.CALL_ANSWERED), expectedCallAnswered);
    TestHelpers.recursiveEquals(logs.get(logs.size() - 1), expectedUnknown);
  }

  @Test
  void eventEntriesUseEventNaming() throws JsonProcessingException {
    List<CallLogEntry> logs =
        objectMapper.readValue(jsonListCallLogsResponse, ListCallLogsResponse.class).getLogs();

    CallLogEntryEventRequestSent entry =
        (CallLogEntryEventRequestSent) find(logs, CallLogCode.WEBHOOK_REQUEST_SENT);
    CallLogEventRequestSentPayload payload = entry.getPayload();

    Assertions.assertEquals("onAnswer", payload.getEventName());
  }

  @Test
  void recordingStopAndAmdFailureEntries() throws JsonProcessingException {
    List<CallLogEntry> logs =
        objectMapper.readValue(jsonListCallLogsResponse, ListCallLogsResponse.class).getLogs();

    CallLogEntryRecordingStopped stopped =
        (CallLogEntryRecordingStopped) find(logs, CallLogCode.RECORDING_STOPPED);
    CallLogEntryRecordingNotFound notFound =
        (CallLogEntryRecordingNotFound) find(logs, CallLogCode.RECORDING_NOT_FOUND);
    CallLogEntryAmdFailed amdFailed = (CallLogEntryAmdFailed) find(logs, CallLogCode.AMD_FAILED);

    Assertions.assertEquals("main-recording", stopped.getPayload().getRecordingName());
    Assertions.assertEquals(CallLogLevel.WARNING, notFound.getLogLevel());
    Assertions.assertEquals("main-recording", notFound.getPayload().getRecordingName());
    Assertions.assertEquals(CallLogLevel.ERROR, amdFailed.getLogLevel());
    Assertions.assertEquals(4200, amdFailed.getPayload().getDurationMs());
  }

  private static CallLogEntry find(List<CallLogEntry> logs, CallLogCode code) {
    return logs.stream().filter(e -> code.equals(e.getCode())).findFirst().orElse(null);
  }
}
