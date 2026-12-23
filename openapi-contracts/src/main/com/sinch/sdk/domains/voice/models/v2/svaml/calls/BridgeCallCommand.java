package com.sinch.sdk.domains.voice.models.v2.svaml.calls;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlCommand;

/**
 * Adds the current call to a bridge, enabling bidirectional audio communication with other calls in
 * the same session. This is a non-blocking command — execution continues to the next command in the
 * sequence immediately after the call joins the bridge.
 *
 * <p>Bridges are created automatically when referenced by name. If a bridge with the specified name
 * already exists, the call joins that bridge; otherwise, a new bridge is created.
 */
@JsonDeserialize(builder = BridgeCallCommandImpl.Builder.class)
public interface BridgeCallCommand extends SvamlCommand {

  /**
   * Name of the bridge to join. If no bridge with this name exists in the session, a new one is
   * created automatically.
   *
   * <p>Field is required
   *
   * @return bridgeName
   */
  String getBridgeName();

  /**
   * Name of the call leg to add to the bridge, as set by <code>callName</code> in the <code>dial
   * </code> command.
   *
   * <p>If omitted, the current call leg is added to the bridge.
   *
   * @return callName
   */
  String getCallName();

  /**
   * Create a bridgeCall command joining the given bridge
   *
   * @param bridgeName see {@link #getBridgeName()}
   * @return A new BridgeCallCommand
   */
  static BridgeCallCommand of(String bridgeName) {
    return builder().setBridgeName(bridgeName).build();
  }

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new BridgeCallCommandImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param bridgeName see getter
     * @return Current builder
     * @see #getBridgeName
     */
    Builder setBridgeName(String bridgeName);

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
    BridgeCallCommand build();
  }
}
