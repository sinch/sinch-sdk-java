package com.sinch.sdk.domains.voice.models.v2.helpers;

import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingDestinationType;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingOptions;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.StopRecordingCommand;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Helpers to build the call recording SVAML commands
 *
 * @since 2.4
 */
public final class Recording {

  private Recording() {}

  /**
   * Create the options to store a recording in a storage
   *
   * <p>Only the destination is set. To set the format, the recording type or the transcription, use
   * {@link #options(RecordingDestination, Consumer)}, or the creator returned by {@link
   * #start(RecordingDestination)}.
   *
   * @param destination The storage the recording is delivered to. The credentials are set inside
   *     the selected storage
   * @return The recording options
   * @since 2.6
   */
  public static RecordingOptions options(RecordingDestination destination) {
    return options(destination, options -> {});
  }

  /**
   * Create the options to store a recording in a storage, with optional fields, e.g. to share them
   * between several recordings
   *
   * @param destination The storage the recording is delivered to. The credentials are set inside
   *     the selected storage
   * @param options Lambda setting the optional fields (format, recording type, transcription) on
   *     the model builder, which already holds the destination
   * @return The recording options
   * @throws IllegalArgumentException if the lambda sets the deprecated <code>destinationUrl</code>
   *     or <code>credentials</code>, or replaces the destination with a string one: the API rejects
   *     the two forms mixed
   * @since 2.6
   */
  @SuppressWarnings("deprecation")
  public static RecordingOptions options(
      RecordingDestination destination, Consumer<RecordingOptions.Builder> options) {
    Objects.requireNonNull(destination, "destination must not be null");
    RecordingOptions.Builder builder = RecordingOptions.builder().setDestination(destination);
    Objects.requireNonNull(options, "options must not be null").accept(builder);
    RecordingOptions built = builder.build();
    if (null != built.getDestinationUrl()
        || null != built.getCredentials()
        || null == built.getDestination()) {
      throw new IllegalArgumentException(
          "destinationUrl, credentials and a string destination cannot be mixed with a"
              + " RecordingDestination");
    }
    return built;
  }

  /**
   * Create the options to store a recording in a third party storage
   *
   * <p>Only the required fields are set. To set the format, the recording type or the
   * transcription, use {@link #options(RecordingDestinationType, String, String, Consumer)}.
   *
   * @param destination Third party storage the recording is delivered to
   * @param url Destination URL, sent as <code>destinationUrl</code>. Its scheme depends on the
   *     destination: <code>s3</code>, <code>gs</code> or <code>azure</code>
   * @param credentials Credentials to the third party storage
   * @return The recording options
   * @since 2.4
   * @deprecated The API no longer accepts a string <code>destination</code>: use {@link
   *     #options(RecordingDestination)} instead.
   */
  @Deprecated
  public static RecordingOptions options(
      RecordingDestinationType destination, String url, String credentials) {
    return options(destination, url, credentials, options -> {});
  }

  /**
   * Create the options to store a recording in a third party storage, with optional fields, e.g. to
   * share them between several recordings
   *
   * @param destination Third party storage the recording is delivered to
   * @param url Destination URL, sent as <code>destinationUrl</code>. Its scheme depends on the
   *     destination: <code>s3</code>, <code>gs</code> or <code>azure</code>
   * @param credentials Credentials to the third party storage
   * @param options Lambda setting the optional fields (format, recording type, transcription) on
   *     the model builder, which already holds the required ones
   * @return The recording options
   * @since 2.4
   * @deprecated The API no longer accepts a string <code>destination</code>: use {@link
   *     #options(RecordingDestination)} instead.
   */
  @Deprecated
  public static RecordingOptions options(
      RecordingDestinationType destination,
      String url,
      String credentials,
      Consumer<RecordingOptions.Builder> options) {
    Objects.requireNonNull(destination, "destination must not be null");
    Objects.requireNonNull(url, "url must not be null");
    Objects.requireNonNull(credentials, "credentials must not be null");
    RecordingOptions.Builder builder =
        RecordingOptions.builder()
            .setDestination(destination)
            .setDestinationUrl(url)
            .setCredentials(credentials);
    Objects.requireNonNull(options, "options must not be null").accept(builder);
    return builder.build();
  }

  /**
   * Start recording the call, stored in a third party storage
   *
   * <p>Set the optional recording options (format, recording type, transcription) on the returned
   * creator.
   *
   * @param destination Third party storage the recording is delivered to
   * @param url Destination URL, sent as <code>destinationUrl</code>. Its scheme depends on the
   *     destination: <code>s3</code>, <code>gs</code> or <code>azure</code>
   * @param credentials Credentials to the third party storage
   * @return The creator of the <code>startRecording</code> command
   * @since 2.4
   * @deprecated The API no longer accepts a string <code>destination</code>: use {@link
   *     #start(RecordingDestination)} instead.
   */
  @Deprecated
  public static RecordingCreator start(
      RecordingDestinationType destination, String url, String credentials) {
    return new RecordingCreator(destination, url, credentials);
  }

  /**
   * Start recording the call, stored in a storage
   *
   * <p>Set the optional recording options (format, recording type, transcription) on the returned
   * creator.
   *
   * @param destination The storage the recording is delivered to. The credentials are set inside
   *     the selected storage
   * @return The creator of the <code>startRecording</code> command
   * @since 2.6
   */
  public static RecordingCreator start(RecordingDestination destination) {
    return new RecordingCreator(destination);
  }

  /**
   * Start recording the call with existing recording options, e.g. shared by several recordings
   *
   * @param options Recording options, see {@link #options(RecordingDestination)}
   * @return The creator of the <code>startRecording</code> command
   * @since 2.4
   */
  public static RecordingCreator start(RecordingOptions options) {
    return new RecordingCreator(options);
  }

  /**
   * Stop a named recording
   *
   * @param name Name of the recording, sent as <code>recordingName</code>
   * @return The <code>stopRecording</code> command
   * @since 2.4
   */
  public static StopRecordingCommand stop(String name) {
    Objects.requireNonNull(name, "name must not be null");
    return StopRecordingCommand.builder().setRecordingName(name).build();
  }
}
