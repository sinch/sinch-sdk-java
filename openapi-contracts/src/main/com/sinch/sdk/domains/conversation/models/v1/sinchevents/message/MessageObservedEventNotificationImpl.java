package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import java.util.Objects;

@JsonPropertyOrder({
  MessageObservedEventNotificationImpl.JSON_PROPERTY_MESSAGE,
  MessageObservedEventNotificationImpl.JSON_PROPERTY_ORIGIN
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class MessageObservedEventNotificationImpl implements MessageObservedEventNotification {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_MESSAGE = "message";

  private OptionalValue<MessageObservedEventMessage> message;

  public static final String JSON_PROPERTY_ORIGIN = "origin";

  private OptionalValue<OriginEnum> origin;

  public MessageObservedEventNotificationImpl() {}

  protected MessageObservedEventNotificationImpl(
      OptionalValue<MessageObservedEventMessage> message, OptionalValue<OriginEnum> origin) {
    this.message = message;
    this.origin = origin;
  }

  @JsonIgnore
  public MessageObservedEventMessage getMessage() {
    return message.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<MessageObservedEventMessage> message() {
    return message;
  }

  @JsonIgnore
  public OriginEnum getOrigin() {
    return origin.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ORIGIN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<OriginEnum> origin() {
    return origin;
  }

  /** Return true if this MessageObservedEventNotification object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MessageObservedEventNotificationImpl notification = (MessageObservedEventNotificationImpl) o;
    return Objects.equals(this.message, notification.message)
        && Objects.equals(this.origin, notification.origin);
  }

  @Override
  public int hashCode() {
    return Objects.hash(message, origin);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MessageObservedEventNotificationImpl {\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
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
  static class Builder implements MessageObservedEventNotification.Builder {
    OptionalValue<MessageObservedEventMessage> message = OptionalValue.empty();
    OptionalValue<OriginEnum> origin = OptionalValue.empty();

    @JsonProperty(JSON_PROPERTY_MESSAGE)
    public Builder setMessage(MessageObservedEventMessage message) {
      this.message = OptionalValue.of(message);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_ORIGIN)
    public Builder setOrigin(OriginEnum origin) {
      this.origin = OptionalValue.of(origin);
      return this;
    }

    public MessageObservedEventNotification build() {
      return new MessageObservedEventNotificationImpl(message, origin);
    }
  }
}
