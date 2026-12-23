package com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact;

import com.adelean.inject.resources.junit.jupiter.GivenJsonResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.sinch.sdk.core.TestHelpers;
import com.sinch.sdk.domains.conversation.api.v1.adapters.ConversationBaseTest;
import com.sinch.sdk.domains.conversation.models.v1.ConversationChannel;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.internal.ConversationSinchEventInternal;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.internal.ConversationSinchEventInternalImpl;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;

@TestWithResources
public class ContactIdentitiesDuplicationEventDtoTest extends ConversationBaseTest {

  @GivenJsonResource(
      "domains/conversation/v1/sinchevents/contact/ContactIdentitiesDuplicationEventDto.json")
  ConversationSinchEventInternal eventDto;

  public static ConversationSinchEventInternal expectedEventDto =
      new ConversationSinchEventInternalImpl(
          (ContactIdentitiesDuplicationEventImpl)
              ContactIdentitiesDuplicationEvent.builder()
                  .setAppId("app id value")
                  .setAcceptedTime(Instant.parse("2020-11-17T16:05:51.724083Z"))
                  .setEventTime(Instant.parse("2020-11-17T16:05:45Z"))
                  .setMessageMetadata("metadata value")
                  .setProjectId("project id value")
                  .setCorrelationId("correlation id value")
                  .setChannelMetadata(
                      Collections.singletonMap("channel_metadata_key", "channel metadata value"))
                  .setDuplicatedIdentities(
                      Arrays.asList(
                          DuplicatedIdentities.builder()
                              .setChannel(ConversationChannel.from("channel"))
                              .setContactIds(
                                  Arrays.asList(
                                      "01EKA07N79THJ20ZSN6AS30TMW", "01EKA07N79THJ20ZSN6AS30TTT"))
                              .build()))
                  .build());

  @Test
  void deserialize() {
    TestHelpers.recursiveEquals(eventDto, expectedEventDto);
  }
}
