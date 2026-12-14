package com.sinch.sdk.domains.voice.models.v2.svaml.calls;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlCommand;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class SendDtmfCommandDtoTest extends BaseTest {

  public static final SendDtmfCommand expectedSendDtmfCommand =
      SendDtmfCommand.builder().setSequence("1w2w3#").setCallName("origin").build();

  @GivenTextResource("/domains/voice/v2/svaml/calls/SendDtmfCommandDto.json")
  String jsonSendDtmfCommand;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedSendDtmfCommand);

    JSONAssert.assertEquals(jsonSendDtmfCommand, serializedString, true);
  }

  @Test
  void deserialize() throws JsonProcessingException {
    SendDtmfCommand deserialized =
        objectMapper.readValue(jsonSendDtmfCommand, SendDtmfCommand.class);

    TestHelpers.recursiveEquals(deserialized, expectedSendDtmfCommand);
  }

  @Test
  void deserializeAsSvamlCommand() throws JsonProcessingException {
    SvamlCommand deserialized = objectMapper.readValue(jsonSendDtmfCommand, SvamlCommand.class);

    TestHelpers.recursiveEquals(deserialized, expectedSendDtmfCommand);
  }

  @Test
  void of() {
    TestHelpers.recursiveEquals(
        SendDtmfCommand.of("1w2w3#"), SendDtmfCommand.builder().setSequence("1w2w3#").build());
  }
}
