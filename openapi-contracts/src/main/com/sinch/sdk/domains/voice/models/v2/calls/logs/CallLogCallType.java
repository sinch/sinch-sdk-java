package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** The type of endpoint an initiated call leg connects to. */
public class CallLogCallType extends EnumDynamic<String, CallLogCallType> {

  /** A call to the telephone network. */
  public static final CallLogCallType PHONE = new CallLogCallType("PHONE");

  /** A call to a SIP endpoint. */
  public static final CallLogCallType SIP = new CallLogCallType("SIP");

  /** A call to the voice relay service. */
  public static final CallLogCallType VOICE_RELAY = new CallLogCallType("VOICE_RELAY");

  /** A call to a media stream (WebSocket). */
  public static final CallLogCallType STREAM = new CallLogCallType("STREAM");

  /** A server-side call leg created through the API. */
  public static final CallLogCallType SERVER = new CallLogCallType("SERVER");

  private static final EnumSupportDynamic<String, CallLogCallType> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogCallType.class,
          CallLogCallType::new,
          Arrays.asList(PHONE, SIP, VOICE_RELAY, STREAM, SERVER));

  private CallLogCallType(String value) {
    super(value);
  }

  public static Stream<CallLogCallType> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogCallType from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogCallType e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
