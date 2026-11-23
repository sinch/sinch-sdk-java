package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.conversation.models.v1.ChannelIdentity;
import com.sinch.sdk.domains.conversation.models.v1.ProcessingMode;
import com.sinch.sdk.domains.conversation.models.v1.messages.AppMessage;
import java.time.Instant;
import java.util.Objects;

@JsonPropertyOrder({
  MessageObservedEventMessageImpl.JSON_PROPERTY_ID,
  MessageObservedEventMessageImpl.JSON_PROPERTY_DIRECTION,
  MessageObservedEventMessageImpl.JSON_PROPERTY_APP_MESSAGE,
  MessageObservedEventMessageImpl.JSON_PROPERTY_CHANNEL_IDENTITY,
  MessageObservedEventMessageImpl.JSON_PROPERTY_CONVERSATION_ID,
  MessageObservedEventMessageImpl.JSON_PROPERTY_CONTACT_ID,
  MessageObservedEventMessageImpl.JSON_PROPERTY_METADATA,
  MessageObservedEventMessageImpl.JSON_PROPERTY_ACCEPT_TIME,
  MessageObservedEventMessageImpl.JSON_PROPERTY_SENDER_ID,
  MessageObservedEventMessageImpl.JSON_PROPERTY_PROCESSING_MODE,
  MessageObservedEventMessageImpl.JSON_PROPERTY_INJECTED
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class MessageObservedEventMessageImpl implements MessageObservedEventMessage {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ID = "id";

  private OptionalValue<String> id;

  public static final String JSON_PROPERTY_DIRECTION = "direction";

  private OptionalValue<DirectionEnum> direction;

  public static final String JSON_PROPERTY_APP_MESSAGE = "app_message";

  private OptionalValue<AppMessage<?>> appMessage;

  public static final String JSON_PROPERTY_CHANNEL_IDENTITY = "channel_identity";

  private OptionalValue<ChannelIdentity> channelIdentity;

  public static final String JSON_PROPERTY_CONVERSATION_ID = "conversation_id";

  private OptionalValue<String> conversationId;

  public static final String JSON_PROPERTY_CONTACT_ID = "contact_id";

  private OptionalValue<String> contactId;

  public static final String JSON_PROPERTY_METADATA = "metadata";

  private OptionalValue<String> metadata;

  public static final String JSON_PROPERTY_ACCEPT_TIME = "accept_time";

  private OptionalValue<Instant> acceptTime;

  public static final String JSON_PROPERTY_SENDER_ID = "sender_id";

  private OptionalValue<String> senderId;

  public static final String JSON_PROPERTY_PROCESSING_MODE = "processing_mode";

  private OptionalValue<ProcessingMode> processingMode;

  public static final String JSON_PROPERTY_INJECTED = "injected";

  private OptionalValue<Boolean> injected;

  public MessageObservedEventMessageImpl() {}

  protected MessageObservedEventMessageImpl(
      OptionalValue<String> id,
      OptionalValue<DirectionEnum> direction,
      OptionalValue<AppMessage<?>> appMessage,
      OptionalValue<ChannelIdentity> channelIdentity,
      OptionalValue<String> conversationId,
      OptionalValue<String> contactId,
      OptionalValue<String> metadata,
      OptionalValue<Instant> acceptTime,
      OptionalValue<String> senderId,
      OptionalValue<ProcessingMode> processingMode,
      OptionalValue<Boolean> injected) {
    this.id = id;
    this.direction = direction;
    this.appMessage = appMessage;
    this.channelIdentity = channelIdentity;
    this.conversationId = conversationId;
    this.contactId = contactId;
    this.metadata = metadata;
    this.acceptTime = acceptTime;
    this.senderId = senderId;
    this.processingMode = processingMode;
    this.injected = injected;
  }

  @JsonIgnore
  public String getId() {
    return id.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> id() {
    return id;
  }

  @JsonIgnore
  public DirectionEnum getDirection() {
    return direction.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DIRECTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<DirectionEnum> direction() {
    return direction;
  }

  @JsonIgnore
  public AppMessage<?> getAppMessage() {
    return appMessage.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_APP_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<AppMessage<?>> appMessage() {
    return appMessage;
  }

  @JsonIgnore
  public ChannelIdentity getChannelIdentity() {
    return channelIdentity.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CHANNEL_IDENTITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<ChannelIdentity> channelIdentity() {
    return channelIdentity;
  }

  @JsonIgnore
  public String getConversationId() {
    return conversationId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CONVERSATION_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> conversationId() {
    return conversationId;
  }

  @JsonIgnore
  public String getContactId() {
    return contactId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CONTACT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> contactId() {
    return contactId;
  }

  @JsonIgnore
  public String getMetadata() {
    return metadata.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> metadata() {
    return metadata;
  }

  @JsonIgnore
  public Instant getAcceptTime() {
    return acceptTime.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCEPT_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<Instant> acceptTime() {
    return acceptTime;
  }

  @JsonIgnore
  public String getSenderId() {
    return senderId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SENDER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> senderId() {
    return senderId;
  }

  @JsonIgnore
  public ProcessingMode getProcessingMode() {
    return processingMode.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PROCESSING_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<ProcessingMode> processingMode() {
    return processingMode;
  }

  @JsonIgnore
  public Boolean getInjected() {
    return injected.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_INJECTED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<Boolean> injected() {
    return injected;
  }

  /** Return true if this MessageObservedEventItem object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MessageObservedEventMessageImpl messageObservedEventItem = (MessageObservedEventMessageImpl) o;
    return Objects.equals(this.id, messageObservedEventItem.id)
        && Objects.equals(this.direction, messageObservedEventItem.direction)
        && Objects.equals(this.appMessage, messageObservedEventItem.appMessage)
        && Objects.equals(this.channelIdentity, messageObservedEventItem.channelIdentity)
        && Objects.equals(this.conversationId, messageObservedEventItem.conversationId)
        && Objects.equals(this.contactId, messageObservedEventItem.contactId)
        && Objects.equals(this.metadata, messageObservedEventItem.metadata)
        && Objects.equals(this.acceptTime, messageObservedEventItem.acceptTime)
        && Objects.equals(this.senderId, messageObservedEventItem.senderId)
        && Objects.equals(this.processingMode, messageObservedEventItem.processingMode)
        && Objects.equals(this.injected, messageObservedEventItem.injected);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        id,
        direction,
        appMessage,
        channelIdentity,
        conversationId,
        contactId,
        metadata,
        acceptTime,
        senderId,
        processingMode,
        injected);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MessageObservedEventMessageImpl {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    direction: ").append(toIndentedString(direction)).append("\n");
    sb.append("    appMessage: ").append(toIndentedString(appMessage)).append("\n");
    sb.append("    channelIdentity: ").append(toIndentedString(channelIdentity)).append("\n");
    sb.append("    conversationId: ").append(toIndentedString(conversationId)).append("\n");
    sb.append("    contactId: ").append(toIndentedString(contactId)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    acceptTime: ").append(toIndentedString(acceptTime)).append("\n");
    sb.append("    senderId: ").append(toIndentedString(senderId)).append("\n");
    sb.append("    processingMode: ").append(toIndentedString(processingMode)).append("\n");
    sb.append("    injected: ").append(toIndentedString(injected)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

  @JsonPOJOBuilder(withPrefix = "set")
  static class Builder implements MessageObservedEventMessage.Builder {
    OptionalValue<String> id = OptionalValue.empty();
    OptionalValue<DirectionEnum> direction = OptionalValue.empty();
    OptionalValue<AppMessage<?>> appMessage = OptionalValue.empty();
    OptionalValue<ChannelIdentity> channelIdentity = OptionalValue.empty();
    OptionalValue<String> conversationId = OptionalValue.empty();
    OptionalValue<String> contactId = OptionalValue.empty();
    OptionalValue<String> metadata = OptionalValue.empty();
    OptionalValue<Instant> acceptTime = OptionalValue.empty();
    OptionalValue<String> senderId = OptionalValue.empty();
    OptionalValue<ProcessingMode> processingMode = OptionalValue.empty();
    OptionalValue<Boolean> injected = OptionalValue.empty();

    @JsonProperty(JSON_PROPERTY_ID)
    public Builder setId(String id) {
      this.id = OptionalValue.of(id);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_DIRECTION)
    public Builder setDirection(DirectionEnum direction) {
      this.direction = OptionalValue.of(direction);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_APP_MESSAGE)
    public Builder setAppMessage(AppMessage<?> appMessage) {
      this.appMessage = OptionalValue.of(appMessage);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CHANNEL_IDENTITY)
    public Builder setChannelIdentity(ChannelIdentity channelIdentity) {
      this.channelIdentity = OptionalValue.of(channelIdentity);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CONVERSATION_ID)
    public Builder setConversationId(String conversationId) {
      this.conversationId = OptionalValue.of(conversationId);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CONTACT_ID)
    public Builder setContactId(String contactId) {
      this.contactId = OptionalValue.of(contactId);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_METADATA)
    public Builder setMetadata(String metadata) {
      this.metadata = OptionalValue.of(metadata);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_ACCEPT_TIME)
    public Builder setAcceptTime(Instant acceptTime) {
      this.acceptTime = OptionalValue.of(acceptTime);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_SENDER_ID)
    public Builder setSenderId(String senderId) {
      this.senderId = OptionalValue.of(senderId);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_PROCESSING_MODE)
    public Builder setProcessingMode(ProcessingMode processingMode) {
      this.processingMode = OptionalValue.of(processingMode);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_INJECTED)
    public Builder setInjected(Boolean injected) {
      this.injected = OptionalValue.of(injected);
      return this;
    }

    public MessageObservedEventMessage build() {
      return new MessageObservedEventMessageImpl(
          id,
          direction,
          appMessage,
          channelIdentity,
          conversationId,
          contactId,
          metadata,
          acceptTime,
          senderId,
          processingMode,
          injected);
    }
  }
}
