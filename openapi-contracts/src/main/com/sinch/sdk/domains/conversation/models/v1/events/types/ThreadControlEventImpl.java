package com.sinch.sdk.domains.conversation.models.v1.events.types;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.conversation.models.v1.events.types.internal.ThreadControlEventInternal;
import com.sinch.sdk.domains.conversation.models.v1.events.types.internal.ThreadControlEventInternalImpl;
import java.util.Objects;

@JsonPropertyOrder({ThreadControlEventImpl.JSON_PROPERTY_THREAD_CONTROL_EVENT})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class ThreadControlEventImpl
    implements ThreadControlEvent, com.sinch.sdk.domains.conversation.models.v1.events.AppEvent {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_THREAD_CONTROL_EVENT = "thread_control_event";

  private OptionalValue<ThreadControlEventInternal> threadControlEvent;

  public ThreadControlEventImpl() {}

  protected ThreadControlEventImpl(OptionalValue<ThreadControlEventInternal> threadControlEvent) {
    this.threadControlEvent = threadControlEvent;
  }

  @JsonIgnore
  public ThreadControlEventInternal getThreadControlEvent() {
    return threadControlEvent.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_THREAD_CONTROL_EVENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<ThreadControlEventInternal> threadControlEvent() {
    return threadControlEvent;
  }

  @JsonIgnore
  public ThreadControlAction getAction() {
    if (null == threadControlEvent
        || !threadControlEvent.isPresent()
        || null == threadControlEvent.get().getAction()) {
      return null;
    }
    return threadControlEvent.get().getAction();
  }

  public OptionalValue<ThreadControlAction> action() {
    return null != threadControlEvent && threadControlEvent.isPresent()
        ? threadControlEvent
            .map(f -> ((ThreadControlEventInternalImpl) f).action())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public ThreadControlRole getTargetRole() {
    if (null == threadControlEvent
        || !threadControlEvent.isPresent()
        || null == threadControlEvent.get().getTargetRole()) {
      return null;
    }
    return threadControlEvent.get().getTargetRole();
  }

  public OptionalValue<ThreadControlRole> targetRole() {
    return null != threadControlEvent && threadControlEvent.isPresent()
        ? threadControlEvent
            .map(f -> ((ThreadControlEventInternalImpl) f).targetRole())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  @JsonIgnore
  public String getMetadata() {
    if (null == threadControlEvent
        || !threadControlEvent.isPresent()
        || null == threadControlEvent.get().getMetadata()) {
      return null;
    }
    return threadControlEvent.get().getMetadata();
  }

  public OptionalValue<String> metadata() {
    return null != threadControlEvent && threadControlEvent.isPresent()
        ? threadControlEvent
            .map(f -> ((ThreadControlEventInternalImpl) f).metadata())
            .orElse(OptionalValue.empty())
        : OptionalValue.empty();
  }

  /** Return true if this ThreadControlEventField object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ThreadControlEventImpl threadControlEventField = (ThreadControlEventImpl) o;
    return Objects.equals(this.threadControlEvent, threadControlEventField.threadControlEvent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(threadControlEvent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ThreadControlEventImpl {\n");
    sb.append("    threadControlEvent: ").append(toIndentedString(threadControlEvent)).append("\n");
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
  static class Builder implements ThreadControlEvent.Builder {
    OptionalValue<ThreadControlEventInternal> threadControlEvent = OptionalValue.empty();

    ThreadControlEventInternal.Builder _delegatedBuilder = null;

    @JsonProperty(value = JSON_PROPERTY_THREAD_CONTROL_EVENT, required = true)
    public Builder setThreadControlEvent(ThreadControlEventInternal threadControlEvent) {
      this.threadControlEvent = OptionalValue.of(threadControlEvent);
      return this;
    }

    @JsonIgnore
    public Builder setAction(ThreadControlAction action) {
      getDelegatedBuilder().setAction(action);
      return this;
    }

    @JsonIgnore
    public Builder setTargetRole(ThreadControlRole targetRole) {
      getDelegatedBuilder().setTargetRole(targetRole);
      return this;
    }

    @JsonIgnore
    public Builder setMetadata(String metadata) {
      getDelegatedBuilder().setMetadata(metadata);
      return this;
    }

    private ThreadControlEventInternal.Builder getDelegatedBuilder() {
      if (null == _delegatedBuilder) {
        this._delegatedBuilder = ThreadControlEventInternal.builder();
      }
      return this._delegatedBuilder;
    }

    public ThreadControlEvent build() {
      // delegated builder was used: filling the related source of delegation field
      if (null != this._delegatedBuilder) {
        this.threadControlEvent = OptionalValue.of(this._delegatedBuilder.build());
      }
      return new ThreadControlEventImpl(threadControlEvent);
    }
  }
}
