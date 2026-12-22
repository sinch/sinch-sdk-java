package com.sinch.sdk.domains.verification.models.v1.status.response;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import com.sinch.sdk.domains.verification.models.v1.Identity;
import com.sinch.sdk.domains.verification.models.v1.VerificationStatus;
import com.sinch.sdk.domains.verification.models.v1.VerificationStatusReason;
import java.time.Instant;
import java.util.Arrays;
import java.util.stream.Stream;

/** Email Verification Status Response */
@JsonDeserialize(builder = VerificationStatusResponseEmailImpl.Builder.class)
public interface VerificationStatusResponseEmail
    extends com.sinch.sdk.domains.verification.models.v1.status.response
        .VerificationStatusResponse {

  /**
   * The unique ID of the verification request.
   *
   * @return id
   */
  String getId();

  /**
   * Get status
   *
   * @return status
   */
  VerificationStatus getStatus();

  /**
   * Get reason
   *
   * @return reason
   */
  VerificationStatusReason getReason();

  /**
   * Used to pass your own reference in the request for tracking purposes. Must be a unique value
   * for each started verification request. The value must be encodable in the URL path segment.
   * This value is passed to all events and returned from the status and report endpoints. The
   * reference can be used to check the <a
   * href="https://developers.sinch.com/docs/verification/api-reference/verification/verification-status/verificationstatusbyreference">status
   * of verifications</a>, like with ID or identity.
   *
   * @return reference
   */
  String getReference();

  /**
   * Get identity
   *
   * @return identity
   */
  Identity getIdentity();

  /**
   * The ID of the country to which the verification was sent.
   *
   * @return countryId
   */
  String getCountryId();

  /**
   * The timestamp in UTC format. <br>
   * <strong>Note:</strong> The formatting does not respect <code>ISO-8601</code> and the returned
   * value has the format <code>YYYY-MM-DDThh:mm:ss.SSS</code>. If you need to parse this value into
   * a specific date object in your programming language, please append <code>Z</code> (Zulu time =
   * UTC) at the end of the date value to match the <code>ISO-8601</code> format: <code>
   * YYYY-MM-DDThh:mm:ss.SSSZ</code>.
   *
   * @return verificationTimestamp
   */
  Instant getVerificationTimestamp();

  /** The method of the verification request. This will always be <code>email</code>. */
  public class MethodEnum extends EnumDynamic<String, MethodEnum> {
    public static final MethodEnum EMAIL = new MethodEnum("email");

    private static final EnumSupportDynamic<String, MethodEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(MethodEnum.class, MethodEnum::new, Arrays.asList(EMAIL));

    private MethodEnum(String value) {
      super(value);
    }

    public static Stream<MethodEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static MethodEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(MethodEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  /**
   * Get price
   *
   * @return price
   */
  VerificationStatusResponseSmsPrice getPrice();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new VerificationStatusResponseEmailImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param id see getter
     * @return Current builder
     * @see #getId
     */
    Builder setId(String id);

    /**
     * see getter
     *
     * @param status see getter
     * @return Current builder
     * @see #getStatus
     */
    Builder setStatus(VerificationStatus status);

    /**
     * see getter
     *
     * @param reason see getter
     * @return Current builder
     * @see #getReason
     */
    Builder setReason(VerificationStatusReason reason);

    /**
     * see getter
     *
     * @param reference see getter
     * @return Current builder
     * @see #getReference
     */
    Builder setReference(String reference);

    /**
     * see getter
     *
     * @param identity see getter
     * @return Current builder
     * @see #getIdentity
     */
    Builder setIdentity(Identity identity);

    /**
     * see getter
     *
     * @param countryId see getter
     * @return Current builder
     * @see #getCountryId
     */
    Builder setCountryId(String countryId);

    /**
     * see getter
     *
     * @param verificationTimestamp see getter
     * @return Current builder
     * @see #getVerificationTimestamp
     */
    Builder setVerificationTimestamp(Instant verificationTimestamp);

    /**
     * see getter
     *
     * @param price see getter
     * @return Current builder
     * @see #getPrice
     */
    Builder setPrice(VerificationStatusResponseSmsPrice price);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    VerificationStatusResponseEmail build();
  }
}
