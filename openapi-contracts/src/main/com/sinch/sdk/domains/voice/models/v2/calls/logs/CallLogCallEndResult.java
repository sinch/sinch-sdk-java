package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** How a call terminated. Covers the final states of <code>callResult</code> only. */
public class CallLogCallEndResult extends EnumDynamic<String, CallLogCallEndResult> {

  /** The call was answered and ended normally. */
  public static final CallLogCallEndResult COMPLETED = new CallLogCallEndResult("COMPLETED");

  /** The destination was busy. */
  public static final CallLogCallEndResult BUSY = new CallLogCallEndResult("BUSY");

  /** The call was rejected by the destination. */
  public static final CallLogCallEndResult REJECTED = new CallLogCallEndResult("REJECTED");

  /** The destination did not answer. */
  public static final CallLogCallEndResult NOT_ANSWERED = new CallLogCallEndResult("NOT_ANSWERED");

  /** The call was cancelled before it was answered. */
  public static final CallLogCallEndResult CANCELLED = new CallLogCallEndResult("CANCELLED");

  /** The call could not be completed. */
  public static final CallLogCallEndResult FAILED = new CallLogCallEndResult("FAILED");

  private static final EnumSupportDynamic<String, CallLogCallEndResult> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogCallEndResult.class,
          CallLogCallEndResult::new,
          Arrays.asList(COMPLETED, BUSY, REJECTED, NOT_ANSWERED, CANCELLED, FAILED));

  private CallLogCallEndResult(String value) {
    super(value);
  }

  public static Stream<CallLogCallEndResult> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogCallEndResult from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogCallEndResult e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
