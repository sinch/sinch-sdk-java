package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.Instant;

/**
 * This callback notifies the API clients that the business sent a message to a contact outside
 * Conversation API, for example from the WhatsApp Business App on a phone number that is also
 * connected to Conversation API. Conversation API observed the message on the channel and stored it
 * in the contact's conversation. The message was not sent again.
 */
@JsonDeserialize(builder = MessageObservedEventImpl.Builder.class)
public interface MessageObservedEvent
    extends com.sinch.sdk.domains.conversation.models.v1.sinchevents.ConversationSinchEvent {

  /**
   * Id of the subscribed app.
   *
   * <p>Field is required
   *
   * @return appId
   */
  String getAppId();

  /**
   * Timestamp marking when the channel callback was accepted/received by the Conversation API.
   *
   * @return acceptedTime
   */
  Instant getAcceptedTime();

  /**
   * Timestamp of the event as provided by the underlying channels.
   *
   * @return eventTime
   */
  Instant getEventTime();

  /**
   * The project ID of the app which has subscribed for the callback.
   *
   * <p>Field is required
   *
   * @return projectId
   */
  String getProjectId();

  /**
   * Context-dependent metadata. Refer to specific callback's documentation for exact information
   * provided.
   *
   * @return messageMetadata
   */
  String getMessageMetadata();

  /**
   * The value provided in field correlation_id of a send message request.
   *
   * @return correlationId
   */
  String getCorrelationId();

  /**
   * Additional metadata that might be provided by a channel. See specific channel's documentation
   * for details.
   *
   * @return channelMetadata
   */
  Object getChannelMetadata();

  /**
   * Get notification
   *
   * @return notification
   */
  MessageObservedEventNotification getNotification();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new MessageObservedEventImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param appId see getter
     * @return Current builder
     * @see #getAppId
     */
    Builder setAppId(String appId);

    /**
     * see getter
     *
     * @param acceptedTime see getter
     * @return Current builder
     * @see #getAcceptedTime
     */
    Builder setAcceptedTime(Instant acceptedTime);

    /**
     * see getter
     *
     * @param eventTime see getter
     * @return Current builder
     * @see #getEventTime
     */
    Builder setEventTime(Instant eventTime);

    /**
     * see getter
     *
     * @param projectId see getter
     * @return Current builder
     * @see #getProjectId
     */
    Builder setProjectId(String projectId);

    /**
     * see getter
     *
     * @param messageMetadata see getter
     * @return Current builder
     * @see #getMessageMetadata
     */
    Builder setMessageMetadata(String messageMetadata);

    /**
     * see getter
     *
     * @param correlationId see getter
     * @return Current builder
     * @see #getCorrelationId
     */
    Builder setCorrelationId(String correlationId);

    /**
     * see getter
     *
     * @param channelMetadata see getter
     * @return Current builder
     * @see #getChannelMetadata
     */
    Builder setChannelMetadata(Object channelMetadata);

    /**
     * see getter
     *
     * @param notification see getter
     * @return Current builder
     * @see #getNotification
     */
    Builder setNotification(MessageObservedEventNotification notification);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    MessageObservedEvent build();
  }
}
