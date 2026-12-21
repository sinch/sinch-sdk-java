package com.sinch.sdk.domains.conversation.models.v1.events.types.internal;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.conversation.models.v1.events.types.ThreadControlAction;
import com.sinch.sdk.domains.conversation.models.v1.events.types.ThreadControlRole;

/**
 * Passes, takes, or releases control of the conversation thread with a contact. Only supported on
 * WhatsApp.
 */
@JsonDeserialize(builder = ThreadControlEventInternalImpl.Builder.class)
public interface ThreadControlEventInternal {

  /**
   * The thread control action to perform.
   *
   * <p>Field is required
   *
   * @return action
   */
  ThreadControlAction getAction();

  /**
   * The role of the responder that receives control of the thread. Only valid with {@link
   * ThreadControlAction#THREAD_CONTROL_ACTION_PASS}.
   *
   * @return targetRole
   */
  ThreadControlRole getTargetRole();

  /**
   * Free-form data forwarded as-is to the responder that is notified about the handover. Up to 2000
   * characters long.
   *
   * @return metadata
   */
  String getMetadata();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new ThreadControlEventInternalImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param action see getter
     * @return Current builder
     * @see #getAction
     */
    Builder setAction(ThreadControlAction action);

    /**
     * see getter
     *
     * @param targetRole see getter
     * @return Current builder
     * @see #getTargetRole
     */
    Builder setTargetRole(ThreadControlRole targetRole);

    /**
     * see getter
     *
     * @param metadata see getter
     * @return Current builder
     * @see #getMetadata
     */
    Builder setMetadata(String metadata);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    ThreadControlEventInternal build();
  }
}
