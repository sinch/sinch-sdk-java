package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** The outcome reported by answering machine detection. */
public class CallLogAmdResultType extends EnumDynamic<String, CallLogAmdResultType> {

  /** A human answered the call. */
  public static final CallLogAmdResultType HUMAN = new CallLogAmdResultType("HUMAN");

  /** An answering machine answered the call. */
  public static final CallLogAmdResultType MACHINE = new CallLogAmdResultType("MACHINE");

  /** The detection was inconclusive. */
  public static final CallLogAmdResultType UNKNOWN = new CallLogAmdResultType("UNKNOWN");

  private static final EnumSupportDynamic<String, CallLogAmdResultType> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogAmdResultType.class,
          CallLogAmdResultType::new,
          Arrays.asList(HUMAN, MACHINE, UNKNOWN));

  private CallLogAmdResultType(String value) {
    super(value);
  }

  public static Stream<CallLogAmdResultType> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogAmdResultType from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogAmdResultType e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
