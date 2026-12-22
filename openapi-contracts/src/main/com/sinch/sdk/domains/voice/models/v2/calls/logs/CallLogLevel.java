package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** The severity of a log entry. */
public class CallLogLevel extends EnumDynamic<String, CallLogLevel> {

  /** A normal step of the call flow. */
  public static final CallLogLevel INFO = new CallLogLevel("INFO");

  /** The SVAML or request was handled, but not as written (e.g. a command was dropped). */
  public static final CallLogLevel WARNING = new CallLogLevel("WARNING");

  /** An operation failed. */
  public static final CallLogLevel ERROR = new CallLogLevel("ERROR");

  private static final EnumSupportDynamic<String, CallLogLevel> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogLevel.class, CallLogLevel::new, Arrays.asList(INFO, WARNING, ERROR));

  private CallLogLevel(String value) {
    super(value);
  }

  public static Stream<CallLogLevel> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogLevel from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogLevel e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
