package com.sinch.sdk.domains.verification.models.v1;

import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import java.util.Arrays;
import java.util.stream.Stream;

/** Selects type of code which will be sent to customer */
public class EmailCodeType extends EnumDynamic<String, EmailCodeType> {

  /** Code contains numbers only. */
  public static final EmailCodeType NUMERIC = new EmailCodeType("Numeric");

  /** Code contains letters only. */
  public static final EmailCodeType ALPHA = new EmailCodeType("Alpha");

  /** Code contains both numbers and letters. */
  public static final EmailCodeType ALPHANUMERIC = new EmailCodeType("Alphanumeric");

  private static final EnumSupportDynamic<String, EmailCodeType> ENUM_SUPPORT =
      new EnumSupportDynamic<>(
          EmailCodeType.class, EmailCodeType::new, Arrays.asList(NUMERIC, ALPHA, ALPHANUMERIC));

  private EmailCodeType(String value) {
    super(value);
  }

  public static Stream<EmailCodeType> values() {
    return ENUM_SUPPORT.values();
  }

  public static EmailCodeType from(String value) {
    return ENUM_SUPPORT.from(value);
  }

  public static String valueOf(EmailCodeType e) {
    return ENUM_SUPPORT.valueOf(e);
  }
}
