import com.sinch.sdk.SinchClient;
import com.sinch.sdk.domains.voice.models.v2.calls.request.StartCallRequest;
import com.sinch.sdk.domains.voice.models.v2.calls.response.StartCallResponse;
import com.sinch.sdk.domains.voice.models.v2.helpers.CommandsSequenceCreator;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAccessKeyPair;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAccountKey;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAwsCredentials;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAwsDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAzureCredentials;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingAzureDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingFormatType;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingGcpCredentials;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingGcpDestination;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.RecordingType;
import com.sinch.sdk.domains.voice.models.v2.svaml.recording.TranscriptionOptions;
import java.util.logging.Logger;

public class TriggerCall {

  private static final Logger LOGGER = Logger.getLogger(TriggerCall.class.getName());

  public static void main(String[] args) {

    String sinchNumber = Settings.get("SINCH_NUMBER", "MY_SINCH_NUMBER");
    String destinationNumber = Settings.get("DESTINATION_NUMBER", "MY_DESTINATION_NUMBER");
    String storageDestinationUrl =
        Settings.get("STORAGE_DESTINATION_URL", "MY_STORAGE_DESTINATION_URL");
    String storageCredentials = Settings.get("STORAGE_CREDENTIALS", "MY_STORAGE_CREDENTIALS");

    RecordingDestination storageDestination =
        storageDestination(storageDestinationUrl, storageCredentials);

    SinchClient sinchClient = Settings.sinchClient();

    // SVAML commands: dial -> on answer start recording and play a recording notice
    // -> on hangup stop recording, which uploads the file to the storage bucket
    StartCallRequest request =
        StartCallRequest.builder()
            .setCommands(
                CommandsSequenceCreator.create()
                    .dial(
                        destinationNumber,
                        dial ->
                            dial.from(sinchNumber)
                                .name("recorded-call")
                                .timeoutDurationSeconds(30)
                                .maxDurationSeconds(3600)
                                .onAnswer(
                                    answered ->
                                        answered
                                            .recording(
                                                storageDestination,
                                                recording ->
                                                    recording
                                                        .name("main-recording")
                                                        .format(RecordingFormatType.MP3)
                                                        .recordingType(RecordingType.COMBINED)
                                                        .transcriptionOptions(
                                                            TranscriptionOptions.builder()
                                                                .setIsEnabled(true)
                                                                .setLocale("en-US")
                                                                .build()))
                                            .text(
                                                "This call is being recorded.",
                                                "Emma",
                                                notice -> notice.name("recording-notice")))
                                .onHangup(hangup -> hangup.stopRecording("main-recording")))
                    .build())
            .build();

    LOGGER.info(String.format("Calling %s with recording enabled ...", destinationNumber));

    StartCallResponse response = sinchClient.voice().v2().calls().start(request);

    LOGGER.info("Call created with recording: " + response);
    LOGGER.info("Recording will be uploaded to: " + storageDestinationUrl);
  }

  // Build the recording destination, inferring the storage from the URL scheme
  private static RecordingDestination storageDestination(String url, String credentials) {
    String[] parts = credentials.split(":");
    if (url.startsWith("s3://")) {
      return RecordingDestination.builder()
          .setAws(
              RecordingAwsDestination.builder()
                  .setUrl(url)
                  .setCredentials(
                      RecordingAwsCredentials.builder()
                          .setAccessKeyPair(accessKeyPair(parts[0], parts[1]))
                          .build())
                  .setRegion(parts[2])
                  .build())
          .build();
    }
    if (url.startsWith("gs://")) {
      return RecordingDestination.builder()
          .setGcp(
              RecordingGcpDestination.builder()
                  .setUrl(url)
                  .setCredentials(
                      RecordingGcpCredentials.builder()
                          .setAccessKeyPair(accessKeyPair(parts[0], parts[1]))
                          .build())
                  .build())
          .build();
    }
    return RecordingDestination.builder()
        .setAzure(
            RecordingAzureDestination.builder()
                .setUrl(url)
                .setCredentials(
                    RecordingAzureCredentials.builder()
                        .setAccountKey(
                            RecordingAccountKey.builder().setSecretKey(credentials).build())
                        .build())
                .build())
        .build();
  }

  private static RecordingAccessKeyPair accessKeyPair(String accessKey, String secretKey) {
    return RecordingAccessKeyPair.builder().setAccessKey(accessKey).setSecretKey(secretKey).build();
  }
}
