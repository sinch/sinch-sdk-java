package com.sinch.sdk.domains.voice.models.v2.svaml.playback;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlCommand;
import java.util.List;

/** SVAML commands to execute based on message playback outcomes. */
@JsonDeserialize(builder = MessageEventsImpl.Builder.class)
public interface MessageEvents {

  /**
   * Commands to execute when playback of the message sequence ends.
   *
   * <p><code>onFinish</code> is triggered once playback of the sequence has ended, whether all
   * messages were played or playback was interrupted by a <code>stopMessages</code> command before
   * the whole sequence was played.
   *
   * <p>If a <code>stopMessages</code> command cancels the sequence before its playback starts, the
   * sequence is never played and <code>onFinish</code> is not triggered.
   *
   * @return onFinish
   */
  List<SvamlCommand> getOnFinish();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new MessageEventsImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param onFinish see getter
     * @return Current builder
     * @see #getOnFinish
     */
    Builder setOnFinish(List<SvamlCommand> onFinish);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    MessageEvents build();
  }
}
