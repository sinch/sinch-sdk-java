package com.sinch.sdk.domains.voice.models.v2.svaml.request;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.voice.models.v2.batches.request.BatchOptionsDtoTest;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlBatchInput;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.HangupCommandDtoTest;
import com.sinch.sdk.domains.voice.models.v2.svaml.request.ValidateSvamlBatchRequest.ValidationTypeEnum;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class ValidateSvamlBatchRequestDtoTest extends BaseTest {

  static Map<String, String> parameters(String numberB, String name) {
    Map<String, String> map = new LinkedHashMap<>();
    map.put("numberB", numberB);
    map.put("name", name);
    return map;
  }

  public static final SvamlBatchInput expectedSvamlBatchInput =
      SvamlBatchInput.builder()
          .setCommands(HangupCommandDtoTest.expectedHangupCommand)
          .setParameters(
              Arrays.asList(parameters("+15559876543", "Alice"), parameters("+15559876544", "Bob")))
          .setBatchOptions(BatchOptionsDtoTest.expectedBatchOptions)
          .build();

  public static final ValidateSvamlBatchRequest expectedValidateSvamlBatchRequest =
      ValidateSvamlBatchRequest.builder()
          .setSvaml(expectedSvamlBatchInput)
          .setValidationType(ValidationTypeEnum.STRICT)
          .build();

  @GivenTextResource("/domains/voice/v2/svaml/request/ValidateSvamlBatchRequestDto.json")
  String jsonValidateSvamlBatchRequest;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedValidateSvamlBatchRequest);

    JSONAssert.assertEquals(jsonValidateSvamlBatchRequest, serializedString, true);
  }

  @Test
  void deserialize() throws JsonProcessingException {
    ValidateSvamlBatchRequest deserialized =
        objectMapper.readValue(jsonValidateSvamlBatchRequest, ValidateSvamlBatchRequest.class);

    TestHelpers.recursiveEquals(deserialized, expectedValidateSvamlBatchRequest);
  }
}
