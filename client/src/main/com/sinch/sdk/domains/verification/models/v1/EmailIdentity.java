package com.sinch.sdk.domains.verification.models.v1;

import java.util.Objects;

/**
 * Identity based onto an email address
 *
 * @apiNote Email verification is in Private Preview. If you want to use email verification, please
 *     contact your account manager.
 * @since 2.6
 */
public class EmailIdentity extends Identity {

  private final String endpoint;

  /**
   * Get related endpoint
   *
   * <p>See {@link Builder#setEndpoint(String)} setter
   *
   * @return Email address value
   */
  public String getEndpoint() {
    return endpoint;
  }

  /**
   * @param endpoint An email address.
   */
  private EmailIdentity(String endpoint) {
    super("email");
    this.endpoint = endpoint;
  }

  @Override
  public String toString() {
    return "EmailIdentity{" + "endpoint='" + endpoint + '\'' + "} " + super.toString();
  }

  /**
   * Create an EmailIdentity from an email address
   *
   * @param emailAddress Email address
   * @return Instance of EmailIdentity
   * @since 2.6
   */
  public static EmailIdentity valueOf(String emailAddress) {
    return builder().setEndpoint(emailAddress).build();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof EmailIdentity)) {
      return false;
    }
    EmailIdentity that = (EmailIdentity) o;
    return Objects.equals(getEndpoint(), that.getEndpoint());
  }

  @Override
  public int hashCode() {
    return Objects.hash(getEndpoint());
  }

  /**
   * Getting Builder
   *
   * @return New Builder instance
   */
  public static Builder builder() {
    return new Builder();
  }

  /** Dedicated Builder */
  public static class Builder {

    String endpoint;

    private Builder() {}

    /**
     * Endpoint to be used for email identity (the email address)
     *
     * @param endpoint Email address value
     * @return Current builder
     */
    public Builder setEndpoint(String endpoint) {
      this.endpoint = endpoint;
      return this;
    }

    /**
     * Create instance
     *
     * @return The instance build with current builder values
     */
    public EmailIdentity build() {
      return new EmailIdentity(endpoint);
    }
  }
}
