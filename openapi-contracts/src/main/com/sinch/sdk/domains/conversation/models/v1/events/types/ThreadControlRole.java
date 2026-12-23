package com.sinch.sdk.domains.conversation.models.v1.events.types;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * The role of the responder that receives control of the thread. Only valid with <code>
 * THREAD_CONTROL_ACTION_PASS</code>.
 */
public class ThreadControlRole extends EnumDynamic<String, ThreadControlRole> {

  /** An AI agent responder, such as Meta's Business Agent. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_AI_AGENT =
      new ThreadControlRole("THREAD_CONTROL_ROLE_AI_AGENT");

  /** The responder for Click-to-WhatsApp (CTWA) ads. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_CTWA =
      new ThreadControlRole("THREAD_CONTROL_ROLE_CTWA");

  /** A customer service responder. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_CUSTOMER_SERVICE =
      new ThreadControlRole("THREAD_CONTROL_ROLE_CUSTOMER_SERVICE");

  /** An escalation responder, such as a human agent. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_ESCALATION =
      new ThreadControlRole("THREAD_CONTROL_ROLE_ESCALATION");

  /** A marketing responder. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_MARKETING =
      new ThreadControlRole("THREAD_CONTROL_ROLE_MARKETING");

  /** A utility responder, such as one that sends transactional notifications. */
  public static final ThreadControlRole THREAD_CONTROL_ROLE_UTILITY =
      new ThreadControlRole("THREAD_CONTROL_ROLE_UTILITY");

  private static final EnumSupportDynamic<String, ThreadControlRole> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          ThreadControlRole.class,
          ThreadControlRole::new,
          Arrays.asList(
              THREAD_CONTROL_ROLE_AI_AGENT,
              THREAD_CONTROL_ROLE_CTWA,
              THREAD_CONTROL_ROLE_CUSTOMER_SERVICE,
              THREAD_CONTROL_ROLE_ESCALATION,
              THREAD_CONTROL_ROLE_MARKETING,
              THREAD_CONTROL_ROLE_UTILITY));

  private ThreadControlRole(String value) {
    super(value);
  }

  public static Stream<ThreadControlRole> values() {
    return ENUM_SUPPORT.values();
  }

  public static ThreadControlRole from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(ThreadControlRole e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
