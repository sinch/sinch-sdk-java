package com.sinch.sdk.domains.voice.models.v2.svaml.calls;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlCommand;

/**
 * Sends a single DTMF (Dual-Tone Multi-Frequency) tone or a sequence of DTMF tones over the audio
 * channel of a call leg.
 *
 * <p>This is a non-blocking command — execution continues to the next command in the sequence
 * immediately while the tones, including any <code>w</code> delays, are played in parallel.
 */
@JsonDeserialize(builder = SendDtmfCommandImpl.Builder.class)
public interface SendDtmfCommand extends SvamlCommand {

  /**
   * A single or multiple DTMF tones. Valid tones are the digits <code>0</code>-<code>9</code>,
   * <code>*</code> and <code>#</code>.
   *
   * <p>The character <code>w</code> adds a 500 ms delay before the next tone in the sequence.
   * Multiple <code>w</code> characters can be combined to create longer delays, e.g. <code>ww
   * </code> adds a 1000 ms delay. The total number of <code>w</code> characters in a sequence must
   * not exceed 10.
   *
   * <p>The sequence must be between 1 and 30 characters long, including <code>w</code> characters,
   * and must contain at least one DTMF tone. A sequence consisting only of <code>w</code>
   * characters is not valid.
   *
   * <p>Field is required
   *
   * @return sequence
   */
  String getSequence();

  /**
   * Name of the call leg to send the tones to, as set by <code>callName</code> in the <code>dial
   * </code> command.
   *
   * <p>If omitted, the tones are sent to the current call leg.
   *
   * @return callName
   */
  String getCallName();

  /**
   * Create a sendDtmf command sending the given tones to the current call leg
   *
   * @param sequence see {@link #getSequence()}
   * @return A new SendDtmfCommand
   */
  static SendDtmfCommand of(String sequence) {
    return builder().setSequence(sequence).build();
  }

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new SendDtmfCommandImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param sequence see getter
     * @return Current builder
     * @see #getSequence
     */
    Builder setSequence(String sequence);

    /**
     * see getter
     *
     * @param callName see getter
     * @return Current builder
     * @see #getCallName
     */
    Builder setCallName(String callName);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    SendDtmfCommand build();
  }
}
