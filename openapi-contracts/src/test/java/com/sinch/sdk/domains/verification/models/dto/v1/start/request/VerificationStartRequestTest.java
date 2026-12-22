package com.sinch.sdk.domains.verification.models.dto.v1.start.request;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.domains.verification.adapters.VerificationBaseTest;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;
import com.sinch.sdk.domains.verification.models.v1.EmailIdentity;
import com.sinch.sdk.domains.verification.models.v1.NumberIdentity;
import com.sinch.sdk.domains.verification.models.v1.SmsCodeType;
import com.sinch.sdk.domains.verification.models.v1.WhatsAppCodeType;
import com.sinch.sdk.domains.verification.models.v1.start.request.PhoneCallSpeech;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestData;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestEmail;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestEmailImpl;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestFlashCall;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestPhoneCall;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestSms;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestWhatsApp;
import com.sinch.sdk.domains.verification.models.v1.start.request.VerificationStartRequestWhatsAppImpl;
import com.sinch.sdk.domains.verification.models.v1.start.request.internal.VerificationStartRequestInternalImpl;
import java.util.Collections;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class VerificationStartRequestTest extends VerificationBaseTest {

  public static VerificationStartRequestPhoneCall startVerificationPhoneCallDto =
      VerificationStartRequestPhoneCall.builder()
          .setCustom("a custom")
          .setReference("a reference")
          .setIdentity(NumberIdentity.valueOf("+endpoint"))
          .setSpeech(PhoneCallSpeech.builder().setLocale("fr-FR").build())
          .putExtraOption("my key", "my value")
          .build();

  public static VerificationStartRequestFlashCall startVerificationFlashCallDto =
      VerificationStartRequestFlashCall.builder()
          .setCustom("a custom")
          .setReference("a reference")
          .setIdentity(NumberIdentity.valueOf("+endpoint"))
          .setDialTimeout(17)
          .setInterceptionTimeout(23)
          .putExtraOption("my key", "my value")
          .build();
  public static VerificationStartRequestData startVerificationDataDto =
      VerificationStartRequestData.builder()
          .setCustom("a custom")
          .setReference("a reference")
          .setIdentity(NumberIdentity.valueOf("+endpoint"))
          .build();
  public static VerificationStartRequestSms startVerificationSmsDto =
      VerificationStartRequestSms.builder()
          .setCustom("a custom")
          .setReference("a reference")
          .setIdentity(NumberIdentity.valueOf("+endpoint"))
          .setExpiry("01:02:03")
          .setCodeType(SmsCodeType.ALPHANUMERIC)
          .putExtraOption("my key", "my value")
          .build();

  public static VerificationStartRequestSms startVerificationSmsDtoWithAcceptLanguage =
      VerificationStartRequestSms.builder()
          .setCustom("a custom")
          .setReference("a reference")
          .setIdentity(NumberIdentity.valueOf("+endpoint"))
          .setExpiry("01:02:03")
          .setCodeType(SmsCodeType.ALPHANUMERIC)
          .setAcceptLanguage("es-ES")
          .putExtraOption("my key", "my value")
          .build();

  public static VerificationStartRequestInternalImpl startVerificationWhatsAppDto =
      new VerificationStartRequestInternalImpl(
          (VerificationStartRequestWhatsAppImpl)
              VerificationStartRequestWhatsApp.builder()
                  .setCustom("a custom")
                  .setReference("a reference")
                  .setIdentity(NumberIdentity.valueOf("+33123456789"))
                  .setCodeType(WhatsAppCodeType.ALPHANUMERIC)
                  .putExtraOption("my key", "my value")
                  .build());

  public static VerificationStartRequestInternalImpl startVerificationEmailDto =
      new VerificationStartRequestInternalImpl(
          (VerificationStartRequestEmailImpl)
              VerificationStartRequestEmail.builder()
                  .setCustom("a custom")
                  .setReference("a reference")
                  .setIdentity(EmailIdentity.valueOf("user@example.com"))
                  .setTemplateName("verification_en-us")
                  .setTemplateParameters(Collections.singletonMap("APP_NAME", "Example App"))
                  .setFrom("no-reply@example.com")
                  .setCodeType(EmailCodeType.ALPHANUMERIC)
                  .putExtraOption("my key", "my value")
                  .build());

  @GivenTextResource("/domains/verification/v1/start/request/VerificationStartRequestEmailDto.json")
  String jsonStartVerificationEmail;

  @GivenTextResource(
      "/domains/verification/v1/start/request/VerificationStartRequestPhoneCallDto.json")
  String jsonStartVerificationPhoneCall;

  @GivenTextResource(
      "/domains/verification/v1/start/request/VerificationStartRequestFlashCallDto.json")
  String jsonStartVerificationFlashCall;

  @GivenTextResource("/domains/verification/v1/start/request/VerificationStartRequestDataDto.json")
  String jsonStartVerificationData;

  @GivenTextResource("/domains/verification/v1/start/request/VerificationStartRequestSmsDto.json")
  String jsonStartVerificationSms;

  @GivenTextResource(
      "/domains/verification/v1/start/request/VerificationStartRequestWhatsAppDto.json")
  String jsonStartVerificationWhatsApp;

  @Test
  void serializeStartPhoneCall() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationPhoneCallDto);

    JSONAssert.assertEquals(jsonStartVerificationPhoneCall, serializedString, true);
  }

  @Test
  void serializeStartFlashCall() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationFlashCallDto);

    JSONAssert.assertEquals(jsonStartVerificationFlashCall, serializedString, true);
  }

  @Test
  void serializeStartData() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationDataDto);

    JSONAssert.assertEquals(jsonStartVerificationData, serializedString, true);
  }

  @Test
  void serializeStartSms() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationSmsDto);

    JSONAssert.assertEquals(jsonStartVerificationSms, serializedString, true);
  }

  @Test
  void serializeStartSmsWithAcceptLanguage() throws JsonProcessingException, JSONException {
    String serializedString =
        objectMapper.writeValueAsString(startVerificationSmsDtoWithAcceptLanguage);
    // acceptLanguage do not have to be serialized
    JSONAssert.assertEquals(jsonStartVerificationSms, serializedString, true);
  }

  @Test
  void serializeStartWhatsApp() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationWhatsAppDto);

    JSONAssert.assertEquals(jsonStartVerificationWhatsApp, serializedString, true);
  }

  @Test
  void serializeStartEmail() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(startVerificationEmailDto);

    JSONAssert.assertEquals(jsonStartVerificationEmail, serializedString, true);
  }
}
