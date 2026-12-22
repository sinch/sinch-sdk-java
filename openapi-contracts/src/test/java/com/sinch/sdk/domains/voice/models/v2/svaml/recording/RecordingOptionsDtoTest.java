package com.sinch.sdk.domains.voice.models.v2.svaml.recording;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import org.json.JSONException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class RecordingOptionsDtoTest extends BaseTest {

  public static final RecordingOptions expectedRecordingOptions =
      RecordingOptions.builder()
          .setFormat(RecordingFormatType.MP3)
          .setRecordingType(RecordingType.COMBINED)
          .setDestination(RecordingDestinationType.AWS)
          .setDestinationUrl("s3://my-bucket/recordings")
          .setCredentials("access-key:secret-key")
          .setTranscriptionOptions(TranscriptionOptionsDtoTest.expectedTranscriptionOptions)
          .build();

  public static final RecordingOptions expectedRecordingOptionsDestinationUrlOnly =
      RecordingOptions.builder()
          .setDestinationUrl("s3://my-bucket/recordings")
          .setCredentials("access-key:secret-key:eu-central-1")
          .build();

  public static final RecordingOptions expectedRecordingOptionsDestination =
      RecordingOptions.builder()
          .setFormat(RecordingFormatType.WAV)
          .setRecordingType(RecordingType.INBOUND)
          .setDestination(RecordingDestinationDtoTest.expectedAws)
          .setTranscriptionOptions(
              TranscriptionOptionsDtoTest.expectedTranscriptionOptionsWithDestination)
          .build();

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingOptionsDestinationDto.json")
  String jsonRecordingOptionsDestination;

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingOptionsDto.json")
  String jsonRecordingOptions;

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingOptionsDestinationUrlOnlyDto.json")
  String jsonRecordingOptionsDestinationUrlOnly;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedRecordingOptions);

    JSONAssert.assertEquals(jsonRecordingOptions, serializedString, true);
  }

  @Test
  void deserialize() throws JsonProcessingException {
    RecordingOptions deserialized =
        objectMapper.readValue(jsonRecordingOptions, RecordingOptions.class);

    TestHelpers.recursiveEquals(deserialized, expectedRecordingOptions);
  }

  @Test
  void toStringMasksCredentials() {
    String string = expectedRecordingOptions.toString();

    Assertions.assertFalse(string.contains("access-key:secret-key"), string);
    Assertions.assertTrue(string.contains("credentials: ***"), string);
  }

  @Test
  void serializeDestinationUrlOnly() throws JsonProcessingException, JSONException {
    String serializedString =
        objectMapper.writeValueAsString(expectedRecordingOptionsDestinationUrlOnly);

    JSONAssert.assertEquals(jsonRecordingOptionsDestinationUrlOnly, serializedString, true);
  }

  @Test
  void deserializeDestinationUrlOnly() throws JsonProcessingException {
    RecordingOptions deserialized =
        objectMapper.readValue(jsonRecordingOptionsDestinationUrlOnly, RecordingOptions.class);

    TestHelpers.recursiveEquals(deserialized, expectedRecordingOptionsDestinationUrlOnly);
  }

  @Test
  void serializeDestination() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedRecordingOptionsDestination);

    JSONAssert.assertEquals(jsonRecordingOptionsDestination, serializedString, true);
  }

  @Test
  void deserializeDestination() throws JsonProcessingException {
    RecordingOptions deserialized =
        objectMapper.readValue(jsonRecordingOptionsDestination, RecordingOptions.class);

    TestHelpers.recursiveEquals(deserialized, expectedRecordingOptionsDestination);
    TestHelpers.recursiveEquals(
        deserialized.getDestination(), RecordingDestinationDtoTest.expectedAws);
  }

  @Test
  void deprecatedStringDestinationIsNotReturnedByGetter() throws JsonProcessingException {
    RecordingOptions deserialized =
        objectMapper.readValue(jsonRecordingOptions, RecordingOptions.class);

    Assertions.assertNull(deserialized.getDestination());
  }
}
