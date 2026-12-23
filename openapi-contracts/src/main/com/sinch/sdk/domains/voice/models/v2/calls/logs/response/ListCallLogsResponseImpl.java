package com.sinch.sdk.domains.voice.models.v2.calls.logs.response;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.CallLogEntry;
import java.util.List;
import java.util.Objects;

@JsonPropertyOrder({ListCallLogsResponseImpl.JSON_PROPERTY_LOGS})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class ListCallLogsResponseImpl implements ListCallLogsResponse {
  private static final long serialVersionUID = 1L;

  public static final String JSON_PROPERTY_LOGS = "logs";

  private OptionalValue<List<CallLogEntry>> logs;

  public ListCallLogsResponseImpl() {}

  protected ListCallLogsResponseImpl(OptionalValue<List<CallLogEntry>> logs) {
    this.logs = logs;
  }

  @JsonIgnore
  public List<CallLogEntry> getLogs() {
    return logs.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LOGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<List<CallLogEntry>> logs() {
    return logs;
  }

  /** Return true if this ListCallLogsResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListCallLogsResponseImpl listCallLogsResponse = (ListCallLogsResponseImpl) o;
    return Objects.equals(this.logs, listCallLogsResponse.logs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(logs);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListCallLogsResponseImpl {\n");
    sb.append("    logs: ").append(toIndentedString(logs)).append("\n");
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
  static class Builder implements ListCallLogsResponse.Builder {
    OptionalValue<List<CallLogEntry>> logs = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_LOGS, required = true)
    public Builder setLogs(List<CallLogEntry> logs) {
      this.logs = OptionalValue.of(logs);
      return this;
    }

    public ListCallLogsResponse build() {
      return new ListCallLogsResponseImpl(logs);
    }
  }
}
