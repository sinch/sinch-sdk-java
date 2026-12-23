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
public class RecordingDestinationDtoTest extends BaseTest {

  public static final RecordingDestination expectedAws =
      RecordingDestination.builder()
          .setAws(
              RecordingAwsDestination.builder()
                  .setUrl("s3://voice-recordings-prod/calls")
                  .setCredentials(
                      RecordingAwsCredentials.builder()
                          .setAccessKeyPair(
                              RecordingAccessKeyPair.builder()
                                  .setAccessKey("AKIAIOSFODNN7EXAMPLE")
                                  .setSecretKey("wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY")
                                  .build())
                          .build())
                  .setRegion("eu-central-1")
                  .build())
          .build();

  public static final RecordingDestination expectedGcp =
      RecordingDestination.builder()
          .setGcp(
              RecordingGcpDestination.builder()
                  .setUrl("gs://voice-recordings-prod/calls")
                  .setCredentials(
                      RecordingGcpCredentials.builder()
                          .setAccessKeyPair(
                              RecordingAccessKeyPair.builder()
                                  .setAccessKey("GOOG1EXAMPLEACCESSID")
                                  .setSecretKey("bGoa+V7g/yqDXvKRqq+JTFn4uQZbPiQJo4pf9RzJ")
                                  .build())
                          .build())
                  .build())
          .build();

  public static final RecordingDestination expectedAzure =
      RecordingDestination.builder()
          .setAzure(
              RecordingAzureDestination.builder()
                  .setUrl("azure://mystorageaccount/recordings/calls")
                  .setCredentials(
                      RecordingAzureCredentials.builder()
                          .setAccountKey(
                              RecordingAccountKey.builder()
                                  .setSecretKey("exampleAccountKeyBase64==")
                                  .build())
                          .build())
                  .build())
          .build();

  public static final RecordingDestination expectedHttps =
      RecordingDestination.builder()
          .setHttps(
              RecordingHttpsDestination.builder()
                  .setUrl(
                      "https://voice-recordings-prod.s3.eu-central-1.amazonaws.com/calls/recording.mp3?X-Amz-Signature=abc123")
                  .build())
          .build();

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingDestinationAwsDto.json")
  String jsonAws;

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingDestinationGcpDto.json")
  String jsonGcp;

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingDestinationAzureDto.json")
  String jsonAzure;

  @GivenTextResource("/domains/voice/v2/svaml/recording/RecordingDestinationHttpsDto.json")
  String jsonHttps;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    JSONAssert.assertEquals(jsonAws, objectMapper.writeValueAsString(expectedAws), true);
    JSONAssert.assertEquals(jsonGcp, objectMapper.writeValueAsString(expectedGcp), true);
    JSONAssert.assertEquals(jsonAzure, objectMapper.writeValueAsString(expectedAzure), true);
    JSONAssert.assertEquals(jsonHttps, objectMapper.writeValueAsString(expectedHttps), true);
  }

  @Test
  void deserialize() throws JsonProcessingException {
    TestHelpers.recursiveEquals(
        objectMapper.readValue(jsonAws, RecordingDestination.class), expectedAws);
    TestHelpers.recursiveEquals(
        objectMapper.readValue(jsonGcp, RecordingDestination.class), expectedGcp);
    TestHelpers.recursiveEquals(
        objectMapper.readValue(jsonAzure, RecordingDestination.class), expectedAzure);
    TestHelpers.recursiveEquals(
        objectMapper.readValue(jsonHttps, RecordingDestination.class), expectedHttps);
  }

  @Test
  void toStringMasksSecretKeys() {
    String string = expectedAws.toString() + expectedGcp.toString() + expectedAzure.toString();

    Assertions.assertFalse(string.contains("wJalrXUtnFEMI"), string);
    Assertions.assertFalse(string.contains("bGoa+V7g"), string);
    Assertions.assertFalse(string.contains("exampleAccountKeyBase64"), string);
  }
}
