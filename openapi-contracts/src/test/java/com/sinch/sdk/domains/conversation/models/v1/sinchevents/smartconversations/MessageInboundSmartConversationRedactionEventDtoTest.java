package com.sinch.sdk.domains.conversation.models.v1.sinchevents.smartconversations;

import com.adelean.inject.resources.junit.jupiter.GivenJsonResource;
import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.conversation.api.v1.adapters.ConversationBaseTest;
import com.sinch.sdk.domains.conversation.models.v1.ChannelIdentityDtoTest;
import com.sinch.sdk.domains.conversation.models.v1.ProcessingMode;
import com.sinch.sdk.domains.conversation.models.v1.messages.ContactMessageDtoTest;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.message.MessageInboundEventMessage;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.message.MessageInboundEventMessage.DirectionEnum;
import java.time.Instant;
import java.util.Collections;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

@TestWithResources
public class MessageInboundSmartConversationRedactionEventDtoTest extends ConversationBaseTest {

  static MessageInboundEventMessage message =
      MessageInboundEventMessage.builder()
          .setId("id")
          .setDirection(DirectionEnum.TO_APP)
          .setContactMessage(ContactMessageDtoTest.mediaContactMessageDto)
          .setChannelIdentity(ChannelIdentityDtoTest.expectedDto)
          .setConversationId("conversation id")
          .setContactId("contact id")
          .setMetadata("metadata value")
          .setAcceptTime(Instant.parse("2020-11-17T16:05:51.724083Z"))
          .setSenderId("sender id")
          .setProcessingMode(ProcessingMode.DISPATCH)
          .setInjected(true)
          .build();
  public static MessageInboundSmartConversationRedactionEvent
      expectedMessageInboundSmartConversationRedactionEvent =
          MessageInboundSmartConversationRedactionEvent.builder()
              .setAppId("app id value")
              .setAcceptedTime(Instant.parse("2020-11-17T16:05:51.724083Z"))
              .setEventTime(Instant.parse("2020-11-17T16:05:45Z"))
              .setMessageMetadata("metadata value")
              .setProjectId("project id value")
              .setCorrelationId("correlation id value")
              .setChannelMetadata(
                  Collections.singletonMap("channel_metadata_key", "channel metadata value"))
              .setMessage(message)
              .build();

  @GivenJsonResource(
      "domains/conversation/v1/sinchevents/smartconversations/MessageInboundSmartConversationRedactionEventDto.json")
  MessageInboundSmartConversationRedactionEvent messageInboundSmartConversationRedactionEventDto;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/smartconversations/MessageInboundSmartConversationRedactionEventDto.json")
  String jsonMessageInboundSmartConversationRedactionEventDto;

  @Test
  void serialize() throws JsonProcessingException, JSONException {
    String serializedString =
        objectMapper.writeValueAsString(expectedMessageInboundSmartConversationRedactionEvent);
    JSONAssert.assertEquals(
        jsonMessageInboundSmartConversationRedactionEventDto, serializedString, true);
  }

  @Test
  void deserialize() {
    TestHelpers.recursiveEquals(
        messageInboundSmartConversationRedactionEventDto,
        expectedMessageInboundSmartConversationRedactionEvent);
  }
}
