package com.sinch.sdk.domains.conversation.models.v1.events.types;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** The thread control action to perform. */
public class ThreadControlAction extends EnumDynamic<String, ThreadControlAction> {

  /**
   * Passes control of the thread to the responder with the <code>target_role</code>. Your app must
   * own the thread. If <code>target_role</code> is not set, WhatsApp uses its default role, which
   * is the escalation responder.
   */
  public static final ThreadControlAction THREAD_CONTROL_ACTION_PASS =
      new ThreadControlAction("THREAD_CONTROL_ACTION_PASS");

  /** Takes control of the thread from its current owner. */
  public static final ThreadControlAction THREAD_CONTROL_ACTION_TAKE =
      new ThreadControlAction("THREAD_CONTROL_ACTION_TAKE");

  /** Releases control of the thread, returning the thread to an idle state. */
  public static final ThreadControlAction THREAD_CONTROL_ACTION_RELEASE =
      new ThreadControlAction("THREAD_CONTROL_ACTION_RELEASE");

  private static final EnumSupportDynamic<String, ThreadControlAction> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          ThreadControlAction.class,
          ThreadControlAction::new,
          Arrays.asList(
              THREAD_CONTROL_ACTION_PASS,
              THREAD_CONTROL_ACTION_TAKE,
              THREAD_CONTROL_ACTION_RELEASE));

  private ThreadControlAction(String value) {
    super(value);
  }

  public static Stream<ThreadControlAction> values() {
    return ENUM_SUPPORT.values();
  }

  public static ThreadControlAction from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(ThreadControlAction e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
