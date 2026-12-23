package com.sinch.sdk.domains.conversation.models.v1.sinchevents.message;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** MessageObservedEventNotification */
@JsonDeserialize(builder = MessageObservedEventNotificationImpl.Builder.class)
public interface MessageObservedEventNotification {

  /**
   * Get message
   *
   * @return message
   */
  MessageObservedEventMessage getMessage();

  /** Where the business sent the message from. */
  public class OriginEnum extends EnumDynamic<String, OriginEnum> {
    /** The WhatsApp Business App, or one of its companion devices such as WhatsApp Web. */
    public static final OriginEnum WHATSAPP_BUSINESS_APP = new OriginEnum("WHATSAPP_BUSINESS_APP");

    private static final EnumSupportDynamic<String, OriginEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(
            OriginEnum.class, OriginEnum::new, Arrays.asList(WHATSAPP_BUSINESS_APP));

    private OriginEnum(String value) {
      super(value);
    }

    public static Stream<OriginEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static OriginEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(OriginEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  /**
   * Where the business sent the message from.
   *
   * @return origin
   */
  OriginEnum getOrigin();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new MessageObservedEventNotificationImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param message see getter
     * @return Current builder
     * @see #getMessage
     */
    Builder setMessage(MessageObservedEventMessage message);

    /**
     * see getter
     *
     * @param origin see getter
     * @return Current builder
     * @see #getOrigin
     */
    Builder setOrigin(OriginEnum origin);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    MessageObservedEventNotification build();
  }
}
