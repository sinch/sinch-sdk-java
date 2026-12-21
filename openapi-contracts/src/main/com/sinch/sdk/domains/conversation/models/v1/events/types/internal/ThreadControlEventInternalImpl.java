package com.sinch.sdk.domains.conversation.models.v1.events.types.internal;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.conversation.models.v1.events.types.ThreadControlAction;
import com.sinch.sdk.domains.conversation.models.v1.events.types.ThreadControlRole;
import java.util.Objects;

@JsonPropertyOrder({
  ThreadControlEventInternalImpl.JSON_PROPERTY_ACTION,
  ThreadControlEventInternalImpl.JSON_PROPERTY_TARGET_ROLE,
  ThreadControlEventInternalImpl.JSON_PROPERTY_METADATA
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class ThreadControlEventInternalImpl implements ThreadControlEventInternal {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_ACTION = "action";

  private OptionalValue<ThreadControlAction> action;

  public static final String JSON_PROPERTY_TARGET_ROLE = "target_role";

  private OptionalValue<ThreadControlRole> targetRole;

  public static final String JSON_PROPERTY_METADATA = "metadata";

  private OptionalValue<String> metadata;

  public ThreadControlEventInternalImpl() {}

  protected ThreadControlEventInternalImpl(
      OptionalValue<ThreadControlAction> action,
      OptionalValue<ThreadControlRole> targetRole,
      OptionalValue<String> metadata) {
    this.action = action;
    this.targetRole = targetRole;
    this.metadata = metadata;
  }

  @JsonIgnore
  public ThreadControlAction getAction() {
    return action.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<ThreadControlAction> action() {
    return action;
  }

  @JsonIgnore
  public ThreadControlRole getTargetRole() {
    return targetRole.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TARGET_ROLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<ThreadControlRole> targetRole() {
    return targetRole;
  }

  @JsonIgnore
  public String getMetadata() {
    return metadata.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_METADATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> metadata() {
    return metadata;
  }

  /** Return true if this Thread_Control_Event object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ThreadControlEventInternalImpl threadControlEvent = (ThreadControlEventInternalImpl) o;
    return Objects.equals(this.action, threadControlEvent.action)
        && Objects.equals(this.targetRole, threadControlEvent.targetRole)
        && Objects.equals(this.metadata, threadControlEvent.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, targetRole, metadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ThreadControlEventInternalImpl {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    targetRole: ").append(toIndentedString(targetRole)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

  @JsonPOJOBuilder(withPrefix = "set")
  static class Builder implements ThreadControlEventInternal.Builder {
    OptionalValue<ThreadControlAction> action = OptionalValue.empty();
    OptionalValue<ThreadControlRole> targetRole = OptionalValue.empty();
    OptionalValue<String> metadata = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_ACTION, required = true)
    public Builder setAction(ThreadControlAction action) {
      this.action = OptionalValue.of(action);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_TARGET_ROLE)
    public Builder setTargetRole(ThreadControlRole targetRole) {
      this.targetRole = OptionalValue.of(targetRole);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_METADATA)
    public Builder setMetadata(String metadata) {
      this.metadata = OptionalValue.of(metadata);
      return this;
    }

    public ThreadControlEventInternal build() {
      return new ThreadControlEventInternalImpl(action, targetRole, metadata);
    }
  }
}
