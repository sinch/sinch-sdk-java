package com.sinch.sdk.domains.verification.models.v1.sinchevents.internal;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.core.models.AdditionalProperties;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;

/** VerificationStartEventResponseEmailContent */
@JsonDeserialize(builder = VerificationStartEventResponseEmailContentImpl.Builder.class)
public interface VerificationStartEventResponseEmailContent extends AdditionalProperties {

  /**
   * Get codeType
   *
   * @return codeType
   */
  EmailCodeType getCodeType();

  /**
   * The Email OTP code that should be used. By default, Sinch generates OTP codes for Email
   * verification. If you want to set your own code, you can specify it in the response to the
   * Verification Request Event.
   *
   * @return code
   */
  String getCode();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new VerificationStartEventResponseEmailContentImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder extends AdditionalProperties.Builder {

    /**
     * see getter
     *
     * @param codeType see getter
     * @return Current builder
     * @see #getCodeType
     */
    Builder setCodeType(EmailCodeType codeType);

    /**
     * see getter
     *
     * @param code see getter
     * @return Current builder
     * @see #getCode
     */
    Builder setCode(String code);

    /**
     * see getter
     *
     * @return Current builder
     * @see #get
     */
    Builder put(String key, Object value);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    VerificationStartEventResponseEmailContent build();
  }
}
