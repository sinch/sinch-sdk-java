package com.sinch.sdk.domains.voice.models.v2.calls.logs;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * The audio codec negotiated for a stream call (<code>stream.streamOptions.codec</code> in the
 * request).
 */
public class CallLogStreamCodec extends EnumDynamic<String, CallLogStreamCodec> {

  /** Uncompressed raw audio. */
  public static final CallLogStreamCodec PCM = new CallLogStreamCodec("PCM");

  private static final EnumSupportDynamic<String, CallLogStreamCodec> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          CallLogStreamCodec.class, CallLogStreamCodec::new, Arrays.asList(PCM));

  private CallLogStreamCodec(String value) {
    super(value);
  }

  public static Stream<CallLogStreamCodec> values() {
    return ENUM_SUPPORT.values();
  }

  public static CallLogStreamCodec from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(CallLogStreamCodec e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
