package com.sinch.sdk.domains.voice.models.v2.svaml.calls;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class BridgeCallCommandDtoTest extends BaseTest {

  public static final BridgeCallCommand expectedBridgeCallCommand =
      BridgeCallCommand.builder().setBridgeName("bridge").build();

  public static final BridgeCallCommand expectedBridgeCallCommandWithCallName =
      BridgeCallCommand.builder().setBridgeName("bridge").setCallName("incoming").build();

  @GivenTextResource("/domains/voice/v2/svaml/calls/BridgeCallCommandDto.json")
  String jsonBridgeCallCommand;

  @GivenTextResource("/domains/voice/v2/svaml/calls/BridgeCallCommandWithCallNameDto.json")
  String jsonBridgeCallCommandWithCallName;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedBridgeCallCommand);

    JSONAssert.assertEquals(jsonBridgeCallCommand, serializedString, true);
  }

  @Test
  void deserialize() throws JsonProcessingException {
    BridgeCallCommand deserialized =
        objectMapper.readValue(jsonBridgeCallCommand, BridgeCallCommand.class);

    TestHelpers.recursiveEquals(deserialized, expectedBridgeCallCommand);
  }

  @Test
  void of() {
    TestHelpers.recursiveEquals(BridgeCallCommand.of("bridge"), expectedBridgeCallCommand);
  }

  @Test
  void serializeWithCallName() throws JsonProcessingException, JSONException {
    String serializedString =
        objectMapper.writeValueAsString(expectedBridgeCallCommandWithCallName);

    JSONAssert.assertEquals(jsonBridgeCallCommandWithCallName, serializedString, true);
  }

  @Test
  void deserializeWithCallName() throws JsonProcessingException {
    BridgeCallCommand deserialized =
        objectMapper.readValue(jsonBridgeCallCommandWithCallName, BridgeCallCommand.class);

    TestHelpers.recursiveEquals(deserialized, expectedBridgeCallCommandWithCallName);
  }
}
