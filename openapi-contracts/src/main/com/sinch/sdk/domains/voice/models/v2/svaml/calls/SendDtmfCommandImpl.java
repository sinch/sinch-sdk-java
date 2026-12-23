package com.sinch.sdk.domains.voice.models.v2.svaml.calls;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.sinch.sdk.core.models.OptionalValue;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlCommand;
import java.util.Arrays;
import java.util.Objects;

@JsonPropertyOrder({
  SendDtmfCommandImpl.JSON_PROPERTY_COMMAND,
  SendDtmfCommandImpl.JSON_PROPERTY_SEQUENCE,
  SendDtmfCommandImpl.JSON_PROPERTY_CALL_NAME
})
@JsonFilter("uninitializedFilter")
@JsonInclude(value = JsonInclude.Include.CUSTOM)
public class SendDtmfCommandImpl implements SendDtmfCommand, SvamlCommand {
  private static final long serialVersionUID = 1L;

  /** The command property. Must have the value <code>sendDtmf</code>. */
  public static class CommandEnum extends EnumDynamic<String, CommandEnum> {
    /** The <code>sendDtmf</code> command. */
    public static final CommandEnum SEND_DTMF = new CommandEnum("sendDtmf");

    private static final EnumSupportDynamic<String, CommandEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(CommandEnum.class, CommandEnum::new, Arrays.asList(SEND_DTMF));

    private CommandEnum(String value) {
      super(value);
    }

    public static java.util.stream.Stream<CommandEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static CommandEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(CommandEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  public static final String JSON_PROPERTY_COMMAND = "command";

  private OptionalValue<CommandEnum> command;

  public static final String JSON_PROPERTY_SEQUENCE = "sequence";

  private OptionalValue<String> sequence;

  public static final String JSON_PROPERTY_CALL_NAME = "callName";

  private OptionalValue<String> callName;

  public SendDtmfCommandImpl() {}

  protected SendDtmfCommandImpl(
      OptionalValue<CommandEnum> command,
      OptionalValue<String> sequence,
      OptionalValue<String> callName) {
    this.command = command;
    this.sequence = sequence;
    this.callName = callName;
  }

  @JsonIgnore
  public CommandEnum getCommand() {
    return command.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_COMMAND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<CommandEnum> command() {
    return command;
  }

  @JsonIgnore
  public String getSequence() {
    return sequence.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SEQUENCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OptionalValue<String> sequence() {
    return sequence;
  }

  @JsonIgnore
  public String getCallName() {
    return callName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CALL_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OptionalValue<String> callName() {
    return callName;
  }

  /** Return true if this SendDtmfCommand object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SendDtmfCommandImpl sendDtmfCommand = (SendDtmfCommandImpl) o;
    return Objects.equals(this.command, sendDtmfCommand.command)
        && Objects.equals(this.sequence, sendDtmfCommand.sequence)
        && Objects.equals(this.callName, sendDtmfCommand.callName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(command, sequence, callName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SendDtmfCommandImpl {\n");
    sb.append("    command: ").append(toIndentedString(command)).append("\n");
    sb.append("    sequence: ").append(toIndentedString(sequence)).append("\n");
    sb.append("    callName: ").append(toIndentedString(callName)).append("\n");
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
  static class Builder implements SendDtmfCommand.Builder {
    OptionalValue<CommandEnum> command = OptionalValue.of(CommandEnum.SEND_DTMF);
    OptionalValue<String> sequence = OptionalValue.empty();
    OptionalValue<String> callName = OptionalValue.empty();

    @JsonProperty(value = JSON_PROPERTY_COMMAND, required = true)
    Builder setCommand(CommandEnum command) {
      if (!Objects.equals(command, CommandEnum.SEND_DTMF)) {
        throw new IllegalArgumentException(
            String.format("'command' must be '%s' (is '%s')", CommandEnum.SEND_DTMF, command));
      }
      return this;
    }

    @JsonProperty(value = JSON_PROPERTY_SEQUENCE, required = true)
    public Builder setSequence(String sequence) {
      this.sequence = OptionalValue.of(sequence);
      return this;
    }

    @JsonProperty(JSON_PROPERTY_CALL_NAME)
    public Builder setCallName(String callName) {
      this.callName = OptionalValue.of(callName);
      return this;
    }

    public SendDtmfCommand build() {
      return new SendDtmfCommandImpl(command, sequence, callName);
    }
  }
}
