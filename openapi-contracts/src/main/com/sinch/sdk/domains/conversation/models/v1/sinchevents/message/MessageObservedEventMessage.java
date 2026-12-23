package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import com.sinch.sdk.domains.conversation.models.v1.ChannelIdentity;
import com.sinch.sdk.domains.conversation.models.v1.ProcessingMode;
import com.sinch.sdk.domains.conversation.models.v1.messages.AppMessage;
import java.time.Instant;
import java.util.Arrays;
import java.util.stream.Stream;

/** A message the business sent outside Conversation API, observed and stored by it. */
@JsonDeserialize(builder = MessageObservedEventMessageImpl.Builder.class)
public interface MessageObservedEventMessage {

  /**
   * The ID Conversation API gave the stored message.
   *
   * @return id
   */
  String getId();

  /** The direction of the message, it's always TO_CONTACT for observed messages. */
  public class DirectionEnum extends EnumDynamic<String, DirectionEnum> {
    /** A message sent to a contact. */
    public static final DirectionEnum TO_CONTACT = new DirectionEnum("TO_CONTACT");

    private static final EnumSupportDynamic<String, DirectionEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(
            DirectionEnum.class, DirectionEnum::new, Arrays.asList(TO_CONTACT));

    private DirectionEnum(String value) {
      super(value);
    }

    public static Stream<DirectionEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static DirectionEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(DirectionEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  /**
   * The direction of the message, it's always TO_CONTACT for observed messages.
   *
   * @return direction
   */
  DirectionEnum getDirection();

  /**
   * Get appMessage
   *
   * @return appMessage
   */
  AppMessage<?> getAppMessage();

  /**
   * Get channelIdentity
   *
   * @return channelIdentity
   */
  ChannelIdentity getChannelIdentity();

  /**
   * The ID of the conversation this message is part of.
   *
   * @return conversationId
   */
  String getConversationId();

  /**
   * The ID of the contact.
   *
   * @return contactId
   */
  String getContactId();

  /**
   * Metadata specific to the underlying channel. It's empty for observed messages.
   *
   * @return metadata
   */
  String getMetadata();

  /**
   * Timestamp marking when the business sent the message, as reported by the channel.
   *
   * @return acceptTime
   */
  Instant getAcceptTime();

  /**
   * The sender the business sent the message from. For WhatsApp, the sender ID of the app's
   * WhatsApp channel credentials.
   *
   * @return senderId
   */
  String getSenderId();

  /**
   * Get processingMode
   *
   * @return processingMode
   */
  ProcessingMode getProcessingMode();

  /**
   * Flag for whether this message was injected. It's always false for observed messages.
   *
   * @return injected
   */
  Boolean getInjected();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new MessageObservedEventMessageImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param id see getter
     * @return Current builder
     * @see #getId
     */
    Builder setId(String id);

    /**
     * see getter
     *
     * @param direction see getter
     * @return Current builder
     * @see #getDirection
     */
    Builder setDirection(DirectionEnum direction);

    /**
     * see getter
     *
     * @param appMessage see getter
     * @return Current builder
     * @see #getAppMessage
     */
    Builder setAppMessage(AppMessage<?> appMessage);

    /**
     * see getter
     *
     * @param channelIdentity see getter
     * @return Current builder
     * @see #getChannelIdentity
     */
    Builder setChannelIdentity(ChannelIdentity channelIdentity);

    /**
     * see getter
     *
     * @param conversationId see getter
     * @return Current builder
     * @see #getConversationId
     */
    Builder setConversationId(String conversationId);

    /**
     * see getter
     *
     * @param contactId see getter
     * @return Current builder
     * @see #getContactId
     */
    Builder setContactId(String contactId);

    /**
     * see getter
     *
     * @param metadata see getter
     * @return Current builder
     * @see #getMetadata
     */
    Builder setMetadata(String metadata);

    /**
     * see getter
     *
     * @param acceptTime see getter
     * @return Current builder
     * @see #getAcceptTime
     */
    Builder setAcceptTime(Instant acceptTime);

    /**
     * see getter
     *
     * @param senderId see getter
     * @return Current builder
     * @see #getSenderId
     */
    Builder setSenderId(String senderId);

    /**
     * see getter
     *
     * @param processingMode see getter
     * @return Current builder
     * @see #getProcessingMode
     */
    Builder setProcessingMode(ProcessingMode processingMode);

    /**
     * see getter
     *
     * @param injected see getter
     * @return Current builder
     * @see #getInjected
     */
    Builder setInjected(Boolean injected);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    MessageObservedEventMessage build();
  }
}
