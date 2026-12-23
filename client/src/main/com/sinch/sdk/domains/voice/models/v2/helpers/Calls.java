package com.sinch.sdk.domains.voice.models.v2.helpers;

import com.sinch.sdk.domains.voice.models.v2.destination.CallDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.AnswerCommand;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.BridgeCallCommand;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.HangupCommand;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.PauseCommand;
import com.sinch.sdk.domains.voice.models.v2.svaml.calls.SendDtmfCommand;
import java.util.Objects;

/**
 * Helpers to build the call control SVAML commands
 *
 * @since 2.4
 */
public final class Calls {

  private Calls() {}

  /**
   * Answer the current call leg
   *
   * @return The <code>answer</code> command
   * @since 2.4
   */
  public static AnswerCommand answer() {
    return AnswerCommand.ANSWER_COMMAND;
  }

  /**
   * Join a bridge, created if no bridge with this name exists in the session
   *
   * @param name Name of the bridge, sent as <code>bridgeName</code>
   * @return The <code>bridgeCall</code> command
   * @since 2.4
   */
  public static BridgeCallCommand bridgeCall(String name) {
    Objects.requireNonNull(name, "name must not be null");
    return BridgeCallCommand.builder().setBridgeName(name).build();
  }

  /**
   * Add a call leg to a bridge, created if no bridge with this name exists in the session
   *
   * @param name Name of the bridge, sent as <code>bridgeName</code>
   * @param callName Name of the call leg to add, as set by <code>callName</code> in the <code>dial
   *     </code> command. Without it, the current call leg is added
   * @return The <code>bridgeCall</code> command
   * @since 2.6
   */
  public static BridgeCallCommand bridgeCall(String name, String callName) {
    Objects.requireNonNull(name, "name must not be null");
    Objects.requireNonNull(callName, "callName must not be null");
    return BridgeCallCommand.builder().setBridgeName(name).setCallName(callName).build();
  }

  /**
   * Send DTMF tones to the current call leg. The command does not block: the next command runs
   * while the tones are played
   *
   * @param sequence DTMF tones: <code>0</code>-<code>9</code>, <code>*</code>, <code>#</code>, and
   *     <code>w</code> for a 500 ms delay
   * @return The <code>sendDtmf</code> command
   * @since 2.6
   */
  public static SendDtmfCommand sendDtmf(String sequence) {
    Objects.requireNonNull(sequence, "sequence must not be null");
    return SendDtmfCommand.of(sequence);
  }

  /**
   * Send DTMF tones to a named call leg. The command does not block: the next command runs while
   * the tones are played
   *
   * @param sequence DTMF tones: <code>0</code>-<code>9</code>, <code>*</code>, <code>#</code>, and
   *     <code>w</code> for a 500 ms delay
   * @param callName Name of the call leg, as set by <code>callName</code> in the <code>dial</code>
   *     command
   * @return The <code>sendDtmf</code> command
   * @since 2.6
   */
  public static SendDtmfCommand sendDtmf(String sequence, String callName) {
    Objects.requireNonNull(sequence, "sequence must not be null");
    Objects.requireNonNull(callName, "callName must not be null");
    return SendDtmfCommand.builder().setSequence(sequence).setCallName(callName).build();
  }

  /**
   * Start a new outbound call leg
   *
   * @param to Call destination
   * @return The creator of the <code>dial</code> command
   * @since 2.4
   */
  public static DialCreator dial(CallDestination to) {
    return new DialCreator(to);
  }

  /**
   * Start a new outbound call leg
   *
   * @param to Call destination, parsed with {@link Destination#of(String)}
   * @return The creator of the <code>dial</code> command
   * @since 2.4
   */
  public static DialCreator dial(String to) {
    return new DialCreator(Destination.of(to));
  }

  /**
   * End the current call leg
   *
   * @return The <code>hangup</code> command
   * @since 2.4
   */
  public static HangupCommand hangup() {
    return HangupCommand.HANGUP_COMMAND;
  }

  /**
   * End a call leg
   *
   * @param name Name of the call leg to end, sent as <code>callName</code>
   * @return The <code>hangup</code> command
   * @since 2.4
   */
  public static HangupCommand hangup(String name) {
    Objects.requireNonNull(name, "name must not be null");
    return HangupCommand.builder().setCallName(name).build();
  }

  /**
   * Delay the next command in the sequence. The call audio is not affected
   *
   * @param durationMilliseconds Duration of the pause in milliseconds
   * @return The <code>pause</code> command
   * @since 2.4
   */
  public static PauseCommand pause(int durationMilliseconds) {
    return PauseCommand.builder().setDurationMilliseconds(durationMilliseconds).build();
  }
}
