package com.sinch.sdk.domains.voice.models.v2.svaml;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.batches.request.BatchOptions;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * A SVAML v2 (Sinch Voice Application Markup Language) document describing the call flow of a batch
 * of call sessions. Contains the ordered list of commands to execute, the parameter sets applied to
 * those commands, and optional dispatch options for the batch.
 *
 * @since 2.6
 */
@JsonDeserialize(builder = SvamlBatchInputImpl.Builder.class)
public interface SvamlBatchInput {

  /**
   * The ordered list of SVAML commands to execute for each call of the batch. Contains at least one
   * command.
   *
   * <p>Blocking vs. non-blocking: Some commands block execution until they complete (<code>pause
   * </code>, <code>webhook</code>, <code>menu</code>, <code>gotoMenu</code>), while others return
   * immediately and run in parallel (<code>dial</code>, <code>messages</code>, <code>amd</code>,
   * <code>answer</code>, <code>hangup</code>, <code>startRecording</code>, <code>stopRecording
   * </code>, <code>bridgeCall</code>, <code>stopMessages</code>, <code>sendDtmf</code>). Each
   * command's description specifies its behavior.
   *
   * <p>Nesting scope: Commands that appear inside event handlers (e.g., <code>dial.events.onAnswer
   * </code>, <code>messages.events.onFinish</code>) form independent sequences and execute in their
   * own context — they are not continuations of the parent sequence.
   *
   * <p>Field is required
   *
   * @return commands
   */
  List<SvamlCommand> getCommands();

  /**
   * Values applied to the commands, one set per call of the batch.
   *
   * <p>Each set fills the dynamic placeholders (for example <code>&#64;name</code>) of the commands
   * for one call.
   *
   * <p>Field is required
   *
   * @return parameters
   */
  List<Map<String, String>> getParameters();

  /**
   * Dispatch options for the batch.
   *
   * @return batchOptions
   */
  BatchOptions getBatchOptions();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new SvamlBatchInputImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param commands see getter
     * @return Current builder
     * @see #getCommands
     */
    Builder setCommands(List<SvamlCommand> commands);

    /**
     * Set the commands from one or more commands, e.g. a single one
     *
     * @param commands Commands, in the order they run
     * @return Current builder
     * @see #setCommands(List)
     */
    default Builder setCommands(SvamlCommand... commands) {
      return setCommands(Arrays.asList(commands));
    }

    /**
     * see getter
     *
     * @param parameters see getter
     * @return Current builder
     * @see #getParameters
     */
    Builder setParameters(List<Map<String, String>> parameters);

    /**
     * see getter
     *
     * @param batchOptions see getter
     * @return Current builder
     * @see #getBatchOptions
     */
    Builder setBatchOptions(BatchOptions batchOptions);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    SvamlBatchInput build();
  }
}
