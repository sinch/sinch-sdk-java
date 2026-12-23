/**
 * Sinch Java Snippet
 *
 * <p>This snippet is available at https://github.com/sinch/sinch-sdk-java
 *
 * <p>See https://github.com/sinch/sinch-sdk-java/blob/main/examples/snippets/README.md for details
 */
package voice.v2.svaml;

import com.sinch.sdk.SinchClient;
import com.sinch.sdk.domains.voice.api.v2.SvamlService;
import com.sinch.sdk.domains.voice.models.v2.helpers.Calls;
import com.sinch.sdk.domains.voice.models.v2.helpers.CommandsSequenceCreator;
import com.sinch.sdk.domains.voice.models.v2.svaml.SvamlBatchInput;
import com.sinch.sdk.domains.voice.models.v2.svaml.request.ValidateSvamlBatchRequest;
import com.sinch.sdk.domains.voice.models.v2.svaml.response.ValidateSvamlResponse;
import com.sinch.sdk.models.Configuration;
import java.util.Arrays;
import java.util.Collections;
import java.util.logging.Logger;
import utils.Settings;

public class ValidateBatch {

  private static final Logger LOGGER = Logger.getLogger(ValidateBatch.class.getName());

  public static void main(String[] args) {

    String projectId = Settings.getProjectId().orElse("MY_PROJECT_ID");
    String keyId = Settings.getKeyId().orElse("MY_KEY_ID");
    String keySecret = Settings.getKeySecret().orElse("MY_KEY_SECRET");

    // The number the calls of the batch are placed from
    String sinchNumber = Settings.getPhoneNumber().orElse("MY_SINCH_NUMBER");

    Configuration configuration =
        Configuration.builder()
            .setProjectId(projectId)
            .setKeyId(keyId)
            .setKeySecret(keySecret)
            .build();

    SinchClient client = new SinchClient(configuration);

    SvamlService svamlService = client.voice().v2().svaml();

    ValidateSvamlBatchRequest request =
        ValidateSvamlBatchRequest.builder()
            .setSvaml(
                SvamlBatchInput.builder()
                    // "@toNumber" is replaced with the value of each entry in "parameters"
                    .setCommands(
                        CommandsSequenceCreator.create()
                            .dial(
                                "@toNumber",
                                dial ->
                                    dial.from(sinchNumber)
                                        .onAnswer(
                                            answered ->
                                                answered.text(
                                                    "Hello, this is an automated reminder from"
                                                        + " Sinch. Goodbye.",
                                                    "Emma",
                                                    reminder -> reminder.onFinish(Calls.hangup()))))
                            .build())
                    .setParameters(
                        Arrays.asList(
                            Collections.singletonMap("toNumber", "FIRST_DESTINATION_NUMBER"),
                            Collections.singletonMap("toNumber", "SECOND_DESTINATION_NUMBER")))
                    .build())
            .build();

    LOGGER.info("Validate the SVAML payload of a batch");

    ValidateSvamlResponse response = svamlService.validateBatch(request);

    LOGGER.info("Response: " + response);
  }
}
