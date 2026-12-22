package com.sinch.sdk.domains.verification.models.v1.sinchevents;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.domains.verification.models.v1.EmailCodeType;

/** Email Request Event Response */
@JsonDeserialize(builder = VerificationStartEventResponseEmailImpl.Builder.class)
public interface VerificationStartEventResponseEmail
    extends com.sinch.sdk.domains.verification.models.v1.sinchevents
        .VerificationStartEventResponse {

  /**
   * Get action
   *
   * <p>Field is required
   *
   * @return action
   */
  VerificationStartEventAction getAction();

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
   * Return the additional "email" with the specified name.
   *
   * @param key the name of the property
   * @return the additional property with the specified name
   */
  Object getExtraOption(String key);

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new VerificationStartEventResponseEmailImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder
      extends com.sinch.sdk.domains.verification.models.v1.sinchevents
          .VerificationStartEventResponse.Builder {

    /**
     * see getter
     *
     * @param action see getter
     * @return Current builder
     * @see #getAction
     */
    Builder setAction(VerificationStartEventAction action);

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
     * @see #getExtraOption
     */
    Builder putExtraOption(String key, Object value);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    VerificationStartEventResponseEmail build();
  }
}
