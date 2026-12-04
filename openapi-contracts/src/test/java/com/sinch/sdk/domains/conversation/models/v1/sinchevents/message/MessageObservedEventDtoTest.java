package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.adelean.inject.resources.junit.jupiter.GivenJsonResource;
import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.conversation.api.v1.adapters.ConversationBaseTest;
import com.sinch.sdk.domains.conversation.models.v1.ChannelIdentity;
import com.sinch.sdk.domains.conversation.models.v1.ConversationChannel;
import com.sinch.sdk.domains.conversation.models.v1.ProcessingMode;
import com.sinch.sdk.domains.conversation.models.v1.messages.AppMessage;
import com.sinch.sdk.domains.conversation.models.v1.messages.types.text.TextMessage;
import java.time.Instant;
import java.util.Collections;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class MessageObservedEventDtoTest extends ConversationBaseTest {

  @GivenJsonResource("domains/conversation/v1/sinchevents/message/MessageObservedEventDto.json")
  MessageObservedEvent messageObservedEventDto;

  @GivenTextResource("domains/conversation/v1/sinchevents/message/MessageObservedEventDto.json")
  String jsonMessageObservedEventDto;

  public static MessageObservedEvent expectedMessageObservedEvent =
      MessageObservedEvent.builder()
          .setAppId("app id value")
          .setAcceptedTime(Instant.parse("2026-11-19T15:30:01.123456Z"))
          .setEventTime(Instant.parse("2026-11-19T15:29:58Z"))
          .setMessageMetadata("metadata value")
          .setProjectId("project id value")
          .setCorrelationId("correlation id value")
          .setChannelMetadata(
              Collections.singletonMap("channel_metadata_key", "channel metadata value"))
          .setNotification(
              MessageObservedEventNotification.builder()
                  .setMessage(
                      MessageObservedEventMessage.builder()
                          .setId("message id")
                          .setDirection(MessageObservedEventMessage.DirectionEnum.TO_CONTACT)
                          .setAppMessage(
                              AppMessage.<TextMessage>builder()
                                  .setBody(
                                      TextMessage.builder()
                                          .setText("This is a text message.")
                                          .build())
                                  .build())
                          .setChannelIdentity(
                              ChannelIdentity.builder()
                                  .setAppId("an app id")
                                  .setChannel(ConversationChannel.WHATSAPP)
                                  .setIdentity("an identity")
                                  .build())
                          .setConversationId("conversation id")
                          .setContactId("contact id")
                          .setMetadata("")
                          .setAcceptTime(Instant.parse("2026-11-19T15:29:58Z"))
                          .setSenderId("sender id value")
                          .setProcessingMode(ProcessingMode.CONVERSATION)
                          .setInjected(false)
                          .build())
                  .setOrigin(MessageObservedEventNotification.OriginEnum.WHATSAPP_BUSINESS_APP)
                  .build())
          .build();

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString = objectMapper.writeValueAsString(expectedMessageObservedEvent);
    JSONAssert.assertEquals(jsonMessageObservedEventDto, serializedString, true);
  }

  @Test
  void deserialize() {
    TestHelpers.recursiveEquals(messageObservedEventDto, expectedMessageObservedEvent);
  }
}
