package com.sinch.sdk.domains.conversation.api.v1.adapters;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.adelean.inject.resources.junit.jupiter.GivenTextResource;
import com.adelean.inject.resources.junit.jupiter.TestWithResources;
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.auth.HmacAuthenticationValidation;
import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.domains.conversation.api.v1.SinchEventsService;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.capability.CapabilityEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.channel.ChannelEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact.ContactCreateEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact.ContactDeleteEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact.ContactIdentitiesDuplicationEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact.ContactMergeEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.contact.ContactUpdateEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.conversation.ConversationDeleteEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.conversation.ConversationStartEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.conversation.ConversationStopEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.delivery.EventDeliveryReceiptEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.delivery.MessageDeliveryReceiptEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.inbound.InboundEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.message.MessageInboundEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.message.MessageObservedEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.message.MessageSubmitEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.opting.OptInEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.opting.OptOutEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.record.RecordNotificationEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.smartconversations.MessageInboundSmartConversationRedactionEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.smartconversations.SmartConversationsEvent;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.unsupported.UnsupportedCallbackEvent;
import java.util.AbstractMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@TestWithResources
public class SinchEventsServiceTest extends ConversationBaseTest {

  SinchEventsService serverService;

  @GivenTextResource("domains/conversation/v1/sinchevents/capability/CapabilityEventDto.json")
  String jsonCapabilityEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/channel/ChannelEventDto.json")
  String jsonChannelEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/contact/ContactCreateEventDto.json")
  String jsonContactCreateEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/contact/ContactDeleteEventDto.json")
  String jsonContactDeleteEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/contact/ContactIdentitiesDuplicationEventDto.json")
  String jsonContactIdentitiesDuplicationEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/contact/ContactMergeEventDto.json")
  String jsonContactMergeEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/contact/ContactUpdateEventDto.json")
  String jsonContactUpdateEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/conversation/ConversationDeleteEventDto.json")
  String jsonConversationDeleteEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/conversation/ConversationStartEventDto.json")
  String jsonConversationStartEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/conversation/ConversationStopEventDto.json")
  String jsonConversationStopEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/delivery/EventDeliveryReceiptEventDto.json")
  String jsonEventDeliveryReport;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/delivery/MessageDeliveryReceiptEventDto.json")
  String jsonMessageDeliveryReceiptEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/inbound/InboundContactEventDto.json")
  String jsonInboundEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/message/MessageInboundEventDto.json")
  String jsonMessageInboundEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/message/MessageObservedEventDto.json")
  String jsonMessageObservedEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/message/MessageSubmitEventDto.json")
  String jsonMessageSubmitEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/opting/OptInEventDto.json")
  String jsonOptInEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/opting/OptOutEventDto.json")
  String jsonOptOutEvent;

  @GivenTextResource("domains/conversation/v1/sinchevents/record/RecordNotificationEventDto.json")
  String jsonRecordNotificationEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/smartconversations/MessageInboundSmartConversationRedactionEventDto.json")
  String jsonMessageInboundSmartConversationRedactionEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/smartconversations/SmartConversationsEventDto.json")
  String jsonSmartConversationsEvent;

  @GivenTextResource(
      "domains/conversation/v1/sinchevents/unsupported/UnsupportedCallbackEventDto.json")
  String jsonUnsupportedCallbackEvent;

  @BeforeEach
  public void setUp() {
    // Get a service without any parameters to ensure webhooks callback
    // service can be used without them nor any performing any HTTP calls.
    serverService = new SinchClient().conversation().v1().sinchEvents();
  }

  @Test
  void checkApplicationAuthentication() throws ApiException {

    Map<String, String> headers =
        Stream.of(
                new AbstractMap.SimpleEntry<>(
                    HmacAuthenticationValidation.SIGNATURE_HEADER,
                    "6bpJoRmFoXVjfJIVglMoJzYXxnoxRujzR4k2GOXewOE="),
                new AbstractMap.SimpleEntry<>(
                    HmacAuthenticationValidation.ALGORITHM_HEADER, "HmacSHA256"),
                new AbstractMap.SimpleEntry<>(
                    HmacAuthenticationValidation.NONCE_HEADER, "01FJA8B4A7BM43YGWSG9GBV067"),
                new AbstractMap.SimpleEntry<>(
                    HmacAuthenticationValidation.TIMESTAMP_HEADER, "1634579353"))
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

    boolean authenticationResult =
        serverService.validateAuthenticationHeader(
            "foo_secret1234",
            headers,
            "{\"app_id\":\"\",\"accepted_time\":\"2021-10-18T17:49:13.813615Z\",\"project_id\":\"e2df3a34-a71b-4448-9db5-a8d2baad28e4\",\"contact_create_notification\":{\"contact\":{\"id\":\"01FJA8B466Y0R2GNXD78MD9SM1\",\"channel_identities\":[{\"channel\":\"SMS\",\"identity\":\"48123456789\",\"app_id\":\"\"}],\"display_name\":\"New"
                + " Test"
                + " Contact\",\"email\":\"new.contact@email.com\",\"external_id\":\"\",\"metadata\":\"\",\"language\":\"EN_US\"}},\"message_metadata\":\"\"}");

    assertTrue(authenticationResult);
  }

  @Test
  void checkParsedCapabilityEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonCapabilityEvent) instanceof CapabilityEvent);
  }

  @Test
  void checkParsedChannelEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonChannelEvent) instanceof ChannelEvent);
  }

  @Test
  void checkParsedContactCreateEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonContactCreateEvent) instanceof ContactCreateEvent);
  }

  @Test
  void checkParsedContactDeleteEventEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonContactDeleteEvent) instanceof ContactDeleteEvent);
  }

  @Test
  void checkParsedContactIdentitiesDuplicationEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonContactIdentitiesDuplicationEvent)
            instanceof ContactIdentitiesDuplicationEvent);
  }

  @Test
  void checkParsedContactMergeEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonContactMergeEvent) instanceof ContactMergeEvent);
  }

  @Test
  void checkParsedContactUpdateEventEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonContactUpdateEvent) instanceof ContactUpdateEvent);
  }

  @Test
  void checkParsedConversationDeleteEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonConversationDeleteEvent) instanceof ConversationDeleteEvent);
  }

  @Test
  void checkParsedConversationStartEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonConversationStartEvent) instanceof ConversationStartEvent);
  }

  @Test
  void checkParsedConversationStopEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonConversationStopEvent) instanceof ConversationStopEvent);
  }

  @Test
  void checkParsedEventDeliveryReportDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonEventDeliveryReport) instanceof EventDeliveryReceiptEvent);
  }

  @Test
  void checkParsedMessageDeliveryReceiptEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonMessageDeliveryReceiptEvent)
            instanceof MessageDeliveryReceiptEvent);
  }

  @Test
  void checkParsedInboundEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonInboundEvent) instanceof InboundEvent);
  }

  @Test
  void checkMessageInboundEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonMessageInboundEvent) instanceof MessageInboundEvent);
  }

  @Test
  void checkMessageObservedEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonMessageObservedEvent) instanceof MessageObservedEvent);
  }

  @Test
  void checkMessageSubmitEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonMessageSubmitEvent) instanceof MessageSubmitEvent);
  }

  @Test
  void checkOptInEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonOptInEvent) instanceof OptInEvent);
  }

  @Test
  void checkOptOutEventDto() throws ApiException {
    assertTrue(serverService.parseEvent(jsonOptOutEvent) instanceof OptOutEvent);
  }

  @Test
  void checkRecordNotificationEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonRecordNotificationEvent) instanceof RecordNotificationEvent);
  }

  @Test
  void checkMessageInboundSmartConversationRedactionEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonMessageInboundSmartConversationRedactionEvent)
            instanceof MessageInboundSmartConversationRedactionEvent);
  }

  @Test
  void checkSmartConversationsEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonSmartConversationsEvent) instanceof SmartConversationsEvent);
  }

  @Test
  void checkUnsupportedCallbackEventDto() throws ApiException {
    assertTrue(
        serverService.parseEvent(jsonUnsupportedCallbackEvent) instanceof UnsupportedCallbackEvent);
  }
}
