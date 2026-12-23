package com.sinch.sdk.domains.voice.models.v2.svaml.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.sinch.sdk.core.utils.EnumDynamic;
import com.sinch.sdk.core.utils.EnumSupportDynamic;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlBatchInput;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Request payload for validating a SVAML Batch document before using it to create a batch of calls.
 *
 * <p><code>validationType</code> controls how strictly the payload is checked.
 */
@JsonDeserialize(builder = ValidateSvamlBatchRequestImpl.Builder.class)
public interface ValidateSvamlBatchRequest {

  /** Controls how strictly the payload is validated. */
  public class ValidationTypeEnum extends EnumDynamic<String, ValidationTypeEnum> {
    public static final ValidationTypeEnum NORMAL = new ValidationTypeEnum("NORMAL");

    public static final ValidationTypeEnum STRICT = new ValidationTypeEnum("STRICT");

    private static final EnumSupportDynamic<String, ValidationTypeEnum> ENUM_SUPPORT =
        new EnumSupportDynamic<>(
            ValidationTypeEnum.class, ValidationTypeEnum::new, Arrays.asList(NORMAL, STRICT));

    private ValidationTypeEnum(String value) {
      super(value);
    }

    public static Stream<ValidationTypeEnum> values() {
      return ENUM_SUPPORT.values();
    }

    public static ValidationTypeEnum from(String value) {
      return ENUM_SUPPORT.from(value);
    }

    public static String valueOf(ValidationTypeEnum e) {
      return ENUM_SUPPORT.valueOf(e);
    }
  }

  /**
   * The SVAML Batch payload to validate. Each parameter set is applied to the commands and the
   * resulting commands are validated. A payload with an empty <code>commands</code> array is
   * rejected with <code>400</code>.
   *
   * <p>Field is required
   *
   * @return svaml
   */
  SvamlBatchInput getSvaml();

  /**
   * Controls how strictly the payload is validated.
   *
   * <p><code>NORMAL</code>: applies the same validation rules used when creating a batch. Unknown
   * or extra properties are ignored.
   *
   * <p><code>STRICT</code>: applies stricter validation rules. Returns errors for any properties
   * that are not recognised or not expected in the given context.
   *
   * <p>If omitted, the server applies <code>NORMAL</code>.
   *
   * @return validationType
   */
  ValidationTypeEnum getValidationType();

  /**
   * Getting builder
   *
   * @return New Builder instance
   */
  static Builder builder() {
    return new ValidateSvamlBatchRequestImpl.Builder();
  }

  /** Dedicated Builder */
  interface Builder {

    /**
     * see getter
     *
     * @param svaml see getter
     * @return Current builder
     * @see #getSvaml
     */
    Builder setSvaml(SvamlBatchInput svaml);

    /**
     * see getter
     *
     * @param validationType see getter
     * @return Current builder
     * @see #getValidationType
     */
    Builder setValidationType(ValidationTypeEnum validationType);

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    ValidateSvamlBatchRequest build();
  }
}
