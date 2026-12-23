/**
 * Sinch Java Snippet
 *
 * <p>This snippet is available at https://github.com/sinch/sinch-sdk-java
 *
 * <p>See https://github.com/sinch/sinch-sdk-java/blob/main/examples/snippets/README.md for details
 */
package voice.v2.calls.logs;

import com.sinch.sdk.SinchClient;
import com.sinch.sdk.domains.voice.api.v2.CallLogsService;
import com.sinch.sdk.domains.voice.models.v2.calls.logs.response.ListCallLogsResponse;
import com.sinch.sdk.models.Configuration;
import java.util.logging.Logger;
import utils.Settings;

public class List {

  private static final Logger LOGGER = Logger.getLogger(List.class.getName());

  public static void main(String[] args) {

    String projectId = Settings.getProjectId().orElse("MY_PROJECT_ID");
    String keyId = Settings.getKeyId().orElse("MY_KEY_ID");
    String keySecret = Settings.getKeySecret().orElse("MY_KEY_SECRET");

    // The ID of the call to list the logs of
    String callId = "CALL_ID";

    Configuration configuration =
        Configuration.builder()
            .setProjectId(projectId)
            .setKeyId(keyId)
            .setKeySecret(keySecret)
            .build();

    SinchClient client = new SinchClient(configuration);

    CallLogsService callLogsService = client.voice().v2().calls().logs();

    LOGGER.info(String.format("List the logs of the call with ID '%s'", callId));

    ListCallLogsResponse response = callLogsService.list(callId);

    LOGGER.info("Response: " + response);
  }
}
