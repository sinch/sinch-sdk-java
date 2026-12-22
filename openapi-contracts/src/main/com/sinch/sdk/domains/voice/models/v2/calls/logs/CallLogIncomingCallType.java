package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** The type of endpoint an inbound call originates from. */
public class CallLogIncomingCallType extends EnumDynamic<String, CallLogIncomingCallType> {

  /** A call from the telephone network. */
  public static final CallLogIncomingCallType PHONE = new CallLogIncomingCallType("PHONE");

  /** A call from a SIP endpoint. */
  public static final CallLogIncomingCallType SIP = new CallLogIncomingCallType("SIP");

  private static final EnumSupportDynamic<String, CallLogIncomingCallType> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogIncomingCallType.class, CallLogIncomingCallType::new, Arrays.asList(PHONE, SIP));

  private CallLogIncomingCallType(String value) {
    super(value);
  }

  public static Stream<CallLogIncomingCallType> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogIncomingCallType from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogIncomingCallType e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
