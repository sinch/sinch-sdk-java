package com.sinch.sdk.domains.voice.api.v2.adapters;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.sinch.sdk.BaseTest;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.core.http.AuthManager;
import com.sinch.sdk.core.http.HttpClient;
import com.sinch.sdk.core.http.HttpContentType;
import com.sinch.sdk.core.http.HttpMapper;
import com.sinch.sdk.core.http.HttpMethod;
import com.sinch.sdk.core.http.HttpRequest;
import com.sinch.sdk.core.http.HttpRequestTest.HttpRequestMatcher;
import com.sinch.sdk.core.http.HttpResponse;
import com.sinch.sdk.core.http.URLPathUtils;
import com.sinch.sdk.core.models.ServerConfiguration;
import com.sinch.sdk.domains.voice.api.v2.CallLogsService;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogCode;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntry;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntryUnknown;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.response.ListCallLogsResponse;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.response.ListCallLogsResponseDtoTest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

@TestWithResources
public class CallLogsServiceTest extends BaseTest {

  @Mock HttpClient httpClient;
  @Mock ServerConfiguration serverConfiguration;
  @Mock Map<String, AuthManager> authManagers;

  static final String PROJECT_ID = "test_project_id";
  static final Collection<String> AUTH_NAMES = Arrays.asList("BasicAuth", "SinchOAuth2");
  static final Collection<String> ACCEPTS =
      Arrays.asList(HttpContentType.APPLICATION_JSON, "application/problem+json");

  CallLogsService service;

  @GivenTextResource("/domains/voice/v2/calls/logs/ListCallLogsResponseDto.json")
  String jsonListCallLogsResponseDto;

  @BeforeEach
  public void initMocks() {
    service =
        new CallLogsServiceImpl(
            httpClient, serverConfiguration, authManagers, HttpMapper.getInstance(), PROJECT_ID);
  }

  @Test
  void list() throws ApiException {

    String callId = "01ARZ3NDEKTSV4RRFFQ69G5FAA";
    HttpRequest httpRequest =
        new HttpRequest(
            "/v2/projects/"
                + URLPathUtils.encodePathSegment(PROJECT_ID)
                + "/calls/"
                + URLPathUtils.encodePathSegment(callId)
                + "/logs",
            HttpMethod.GET,
            Collections.emptyList(),
            (String) null,
            Collections.emptyMap(),
            ACCEPTS,
            Collections.emptyList(),
            AUTH_NAMES);
    HttpResponse httpResponse =
        new HttpResponse(200, null, Collections.emptyMap(), jsonListCallLogsResponseDto.getBytes());

    when(httpClient.invokeAPI(
            eq(serverConfiguration),
            eq(authManagers),
            argThat(new HttpRequestMatcher(httpRequest))))
        .thenReturn(httpResponse);

    ListCallLogsResponse response = service.list(callId);

    Assertions.assertEquals(60, response.getLogs().size());
    CallLogEntry callEnded =
        response.getLogs().stream()
            .filter(entry -> CallLogCode.CALL_ENDED.equals(entry.getCode()))
            .findFirst()
            .orElse(null);
    TestHelpers.recursiveEquals(callEnded, ListCallLogsResponseDtoTest.expectedCallEnded);
    Assertions.assertInstanceOf(
        CallLogEntryUnknown.class, response.getLogs().get(response.getLogs().size() - 1));
  }

  @Test
  void listMissingCallIdThrows() {

    ApiException thrown = Assertions.assertThrows(ApiException.class, () -> service.list(null));

    Assertions.assertEquals(400, thrown.getCode());
  }

  @Test
  void listMissingProjectIdThrows() {

    CallLogsService serviceWithoutProjectId =
        new CallLogsServiceImpl(
            httpClient, serverConfiguration, authManagers, HttpMapper.getInstance(), null);

    ApiException thrown =
        Assertions.assertThrows(
            ApiException.class, () -> serviceWithoutProjectId.list("01ARZ3NDEKTSV4RRFFQ69G5FAA"));

    Assertions.assertEquals(400, thrown.getCode());
  }
}
