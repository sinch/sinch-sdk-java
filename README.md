# Sinch Java SDK

[![Java 8](https://img.shields.io/badge/Java-8-orange.svg)](https://www.oracle.com/java/technologies/javase/javase8u211-later-archive-downloads.html)
[![Java 11](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html)
[![Java 17](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Java 21](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html)
[![Java 25](https://img.shields.io/badge/Java-25-orange.svg)](https://www.oracle.com/java/technologies/downloads/#java25)
[![Latest Release](https://img.shields.io/maven-central/v/com.sinch.sdk/sinch-sdk-java?label=sinch&labelColor=FFC658)](https://central.sonatype.com/artifact/com.sinch.sdk/sinch-sdk-java)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](https://github.com/sinch/sinch-sdk-java/blob/main/LICENSE)

Official Java SDK for the Sinch REST APIs: Conversation API (SMS, RCS, WhatsApp and more), Numbers API, Number Lookup API, Verification API and Voice API.

Here you'll find documentation related to the Sinch Java SDK, including how to install it, initialize it, and start developing Java code using Sinch services.

To use Sinch services, you'll need a Sinch account and access keys. You can sign up for an account and create access keys at [dashboard.sinch.com](https://dashboard.sinch.com).

## Table of contents:

- [Prerequisites](#prerequisites)
- [Version support](#version-support)
- [Documentation](#documentation)
- [Installation](#installation)
- [Supported APIs](#supported-apis)
- [Getting started](#getting-started)
- [Logging](#logging)
- [Handling Exceptions](#handling-exceptions)
- [Proxy configuration](#proxy-configuration)
- [Retry configuration](#retry-configuration)
- [Transport settings](#transport-settings)
- [Low-level HTTP client](#low-level-http-client)
- [Third-party dependencies](#third-party-dependencies)
- [Examples](#examples)
- [Changelog and Migration](#changelog--migration)
- [License](#license)
- [Contact](#contact)

## Prerequisites

- Java in one of the supported versions - [8](https://www.oracle.com/java/technologies/javase/javase8u211-later-archive-downloads.html), [11](https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html), [17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html), [21](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html), [25](https://www.oracle.com/java/technologies/downloads/#java25)
- [Maven](https://maven.apache.org/)
- [Sinch account](https://dashboard.sinch.com/)

> **Warning**:
> This SDK is intended for server-side (backend) use only. Do not use it in front-end or client-side applications (web, mobile, or desktop), regardless of language or framework. Doing so can expose your Sinch credentials to end-users.

## Version support

This SDK follows [Semantic Versioning](https://semver.org/) for version numbering. 
SemVer defines what changes are allowed in each type of release (major, minor, patch) but does not define a support or patching policy.

This section describes the support policy for this project.

**Release cadence**

A new major version will not be released until at least 6 months after the previous major version.

**Support policy**

Patches are published only for the latest minor release within each supported major version. For example: if version 2.0 exists and 2.1.0 is released, patches will be applied to 2.1.x only. Users on 2.0.x will no longer receive patches and must upgrade to 2.1.x to get bug fixes and security updates.

| Version | Status | Support | Timeline |
|---------|--------|---------|----------|
| **Current major** (latest released) | Fully supported | All new features, bug fixes, and security fixes | Ongoing |
| **Previous major** | Maintenance | Critical bug fixes and security fixes only, no new features | Begins when current major is released; ends when next major is released or 1 year from current release, whichever comes first |
| **Older majors** | End-of-Life (EOL) | No patches or support | — |

**What are critical bug fixes?**

For the previous major version, we apply patches for:
- Security vulnerabilities
- Data loss risks
- Breaking compatibility issues

**If you're using an unsupported version**

We recommend upgrading to a supported version to receive ongoing security and stability updates. Bug reports against unsupported versions are not prioritized and may not be addressed.

**Dependency security updates**

We assess dependency vulnerabilities by severity level. High and Critical vulnerabilities (CVSS score ≥ 7.0) are backported to the latest minor release of both the current and previous major versions. Medium and Low severity vulnerabilities (CVSS < 7.0) are applied to the current major version only.

## Documentation

For more information on the SDK, refer to the dedicated [Java SDK documentation](https://developers.sinch.com/docs/sdks/java).

For the SDK's programmatic API surface, see the online [SDK reference](https://developers.sinch.com/sdk/sinch-sdk-java/latest).

For broader Sinch product documentation, including the underlying REST APIs, visit the official [Sinch developer portal](https://developers.sinch.com/).

## Installation

Add the SDK dependency to your `pom.xml` file:
```xml  
<dependencies>
    <dependency>
      <groupId>com.sinch.sdk</groupId>
      <artifactId>sinch-sdk-java</artifactId>
      <version>${sdk.version}</version>
    </dependency>
    ...
</dependencies>
```
Note: The `${sdk.version}` needs to be set according to the released version to be used (see available versions from [Maven Repository](https://central.sonatype.com/artifact/com.sinch.sdk/sinch-sdk-java))


## Supported APIs


| API Category    | API Name                                                                     |
|-----------------|------------------------------------------------------------------------------|
| Messaging       | [Conversation API](https://developers.sinch.com/docs/conversation/)          |
|                 | [SMS API](https://developers.sinch.com/docs/sms/)                            |
| Voice and Video | [Voice API](https://developers.sinch.com/docs/voice/)                        |
|                 | [Voice API v2](https://developers.sinch.com/docs/voice-2.0)                  |
| Numbers         | [Numbers API](https://developers.sinch.com/docs/numbers/)                    |
| Verification    | [Verification API](https://developers.sinch.com/docs/verification/)          |
|                 | [Number Lookup API](https://developers.sinch.com/docs/number-lookup-api-v2/) |

> **Note:** The SMS API is end-of-sale. New integrations should use the [Conversation API](https://developers.sinch.com/docs/conversation/) instead, which supports SMS and many other channels.


## Getting started

### Client initialization

To start using the SDK, initialize the main client class. This client gives you access to all the SDK services:

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;

// Warning: not all APIs support project authentication. Check the section for each API before using this snippet.

Configuration configuration =
    Configuration.builder()
        .setProjectId(PROJECT_ID)
        .setKeyId(KEY_ID)
        .setKeySecret(KEY_SECRET)
        .build();

SinchClient client = new SinchClient(configuration);
```

Get `projectId`, `keyId` and `keySecret` from the [Access keys](https://dashboard.sinch.com/settings/access-keys) page in your Sinch dashboard (`keySecret` is shown only once, at creation time). It's highly recommended to not hardcode these credentials: load them from environment variables for local development, and from a secret manager in production.

This snippet is the common starting point for project-based API. Some APIs need a different initialization or extra parameters (for example, a region or application credentials), see the section for each API below.


### Conversation API

The Conversation API is regionalized. To use this API, the `conversationRegion` parameter is required:

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.ConversationRegion;

Configuration configuration =
    Configuration.builder()
        .setProjectId(PROJECT_ID)
        .setKeyId(KEY_ID)
        .setKeySecret(KEY_SECRET)
        .setConversationRegion(ConversationRegion.EU)
        .build();

SinchClient client = new SinchClient(configuration);
```


#### Sinch Events

The Conversation API delivers asynchronous Sinch Events to the Event Destination URL you configure for your app in the [Conversation dashboard](https://dashboard.sinch.com/convapi/apps). `validateAuthenticationHeader` confirms a request comes from Sinch and `parseEvent` turns its payload into an event object. `headers` and `body` are the incoming request's headers and raw body:

```java
import com.sinch.sdk.domains.conversation.api.v1.SinchEventsService;
import com.sinch.sdk.domains.conversation.models.v1.sinchevents.ConversationSinchEvent;

SinchEventsService sinchEvents = sinchClient.conversation().v1().sinchEvents();

boolean validAuth = sinchEvents.validateAuthenticationHeader(sinchEventsSecret, headers, body);

ConversationSinchEvent event = sinchEvents.parseEvent(body);
```

`sinchEventsSecret` is set per app in the [Conversation dashboard](https://dashboard.sinch.com/convapi/apps). `parseEvent` works without validating the request, but then its origin can't be verified, so validating is recommended in production.

You can find a complete example in [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events).

### SMS API

> **Warning:** the SMS API is end-of-sale. For new integrations, prefer the [Conversation API](#conversation-api).

The SMS API is regionalized: set `smsRegion` to the region where your SMS account is hosted. The accepted values are `US`, `EU`, `AU`, `BR` and `CA`, and the region also determines which credentials you can use:

- **Project access keys** — available only in the `US` and `EU` regions. Use the same `projectId`, `keyId` and `keySecret` as the common client, plus `smsRegion`:

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.SMSRegion;

Configuration configuration =
    Configuration.builder()
        .setProjectId(PROJECT_ID)
        .setKeyId(KEY_ID)
        .setKeySecret(KEY_SECRET)
        .setSmsRegion(SMSRegion.US)
        .build();

SinchClient client = new SinchClient(configuration);
```

> **SMS authentication for new projects**
>
> Projects created after the SMS API end-of-sale (`15/04/26`) cannot use
> project access keys — the SMS API requests return `401 Unauthorized`.
>
> If you encounter this issue, consider the following options:
>
> 1. Use service plan credentials (`smsServicePlanId` + `smsApiToken`)
> 2. Use the Conversation API, which works with project access keys.
> 3. Contact your account manager

- **Service plan** — available in all regions (`US`, `EU`, `AU`, `BR`, `CA`). Use a `smsServicePlanId` and `smsApiToken`, both available on the [Service APIs dashboard](https://dashboard.sinch.com/sms/api/services):

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.SMSRegion;

Configuration configuration =
    Configuration.builder()
        .setSmsServicePlanId(SERVICE_PLAN_ID)
        .setSmsApiToken(API_TOKEN)
        .setSmsRegion(SMSRegion.US)
        .build();

SinchClient client = new SinchClient(configuration);
```

#### Sinch Events

The SMS API delivers asynchronous Sinch Events to an Event Destination, whose URL is set per batch with the `eventDestinationTarget` parameter on the send, update and replace operations. `validateAuthenticationHeader` confirms a request comes from Sinch and `parseEvent` turns its payload into an event object. `headers` and `body` are the incoming request's headers and raw body:

```java
import com.sinch.sdk.domains.sms.api.v1.SinchEventsService;
import com.sinch.sdk.domains.sms.models.v1.sinchevents.SmsSinchEvent;

SinchEventsService sinchEvents = client.sms().v1().sinchEvents();

boolean validAuth = sinchEvents.validateAuthenticationHeader(sinchEventsSecret, headers, body);

SmsSinchEvent event = sinchEvents.parseEvent(body);
```

Signature authentication for SMS events must be enabled for your account by your account manager. Until it is activated, signature headers will not be present and `parseEvent` can be called directly without signature validation. See the [SMS events documentation](https://developers.sinch.com/docs/sms/api-reference/sms/tag/Webhooks/#tag/Webhooks/section/Callbacks).

You can find a complete example in [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events).

### Numbers API

The Numbers API needs no extra parameters, use the [common client](#client-initialization) shown above.

#### Sinch Events

The Numbers API delivers asynchronous Sinch Events to the Event Destination URL you configure for your project through `sinchClient.numbers().v1().eventDestinations()`. `validateAuthenticationHeader` confirms a request comes from Sinch and `parseEvent` turns its payload into an event object. `headers` and `body` are the incoming request's headers and raw body:

```java
import com.sinch.sdk.domains.numbers.api.v1.SinchEventsService;
import com.sinch.sdk.domains.numbers.models.v1.sinchevents.NumberSinchEvent;

SinchEventsService sinchEvents = client.numbers().v1().sinchEvents();

boolean validAuth = sinchEvents.validateAuthenticationHeader(sinchEventsSecret, headers, body);

NumberSinchEvent event = sinchEvents.parseEvent(body);
```

`sinchEventsSecret` is the `HmacSecret` value configured on the Event Destination. `parseEvent` works without validating the request, but then its origin can't be verified, so validating is recommended in production.

You can find a complete example in [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events).

### Number Lookup API

The Number Lookup API needs no extra parameters, use the [common client](#client-initialization) shown above.

### Verification API

The Verification API uses application credentials. Set `applicationKey` and `applicationSecret`, both available on the [Apps dashboard](https://dashboard.sinch.com/verification/apps):

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;

Configuration configuration =
    Configuration.builder()
        .setApplicationKey(APPLICATION_KEY)
        .setApplicationSecret(APPLICATION_SECRET)
        .build();

SinchClient client = new SinchClient(configuration);
```

#### Sinch Events

The Verification API delivers synchronous Sinch Events to the Event Destination URL configured for your app. Requests are signed with your application credentials, so validation requires the HTTP verb and URI of the controller handling the request, in addition to the `headers` and raw `body`:

```java
import com.sinch.sdk.domains.verification.api.v1.SinchEventsService;

SinchEventsService sinchEvents = client.verification().v1().sinchEvents();

boolean validAuth = sinchEvents.validateAuthenticationHeader("POST", "/VerificationEvent", headers, body);

var event = sinchEvents.parseEvent(body);
```

Some events expect a response: build it from the business layer and serialize it with `sinchEvents.serializeResponse(response)` before returning it to Sinch.

You can find a complete example in [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events).

### Voice API

**Note:** For all new projects, please use Voice API v2. This is especially important for projects involving:

- AI capabilities like Streams and Voice Relay
- Voice campaigns like Batch calling

You should only use the older Voice API v1 if one of the following is a strict requirement:

- The project must be in General Availability (GA).
- The project requires In-App voice or Conferencing (until these features are available in v2).

The Voice API v1 uses application credentials. Set `applicationKey` and `applicationSecret` (both available on the [Apps dashboard](https://dashboard.sinch.com/voice/apps)); `voiceRegion` is optional and defaults to a global region:

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.VoiceRegion;

Configuration configuration =
    Configuration.builder()
        .setApplicationKey(APPLICATION_KEY)
        .setApplicationSecret(APPLICATION_SECRET)
        .setVoiceRegion(VoiceRegion.GLOBAL)
        .build();

SinchClient client = new SinchClient(configuration);
```

#### Sinch Events

The Voice API v1 delivers synchronous Sinch Events to the Event Destination URL configured for your app. Requests are signed with your application credentials, so validation requires the HTTP verb and URI of the controller handling the request, in addition to the `headers` and raw `body`:

```java
import com.sinch.sdk.domains.voice.api.v1.SinchEventsService;

SinchEventsService sinchEvents = client.voice().v1().sinchEvents();

boolean validAuth = sinchEvents.validateAuthenticationHeader("POST", "/VoiceEvent", headers, body);

var event = sinchEvents.parseEvent(body);
```

Some events (for example an incoming call) expect a SVAML response: build it from the business layer and serialize it with `sinchEvents.serializeResponse(response)` before returning it to Sinch.

You can find a complete example in [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events).

#### Voice API v2

> **Note:** Support for the Voice API v2 is currently in preview.

The Voice API v2 needs no extra parameters, use the [common client](#client-initialization) shown above.

The helpers in `com.sinch.sdk.domains.voice.models.v2.helpers` build the SVAML commands of a call, the call behavior of a service and the responses to Sinch Events. For example, to call a number, play a greeting once the call is answered, then hang up:

```java
import com.sinch.sdk.domains.voice.models.v2.calls.request.StartCallRequest;
import com.sinch.sdk.domains.voice.models.v2.helpers.Calls;
import com.sinch.sdk.domains.voice.models.v2.helpers.CommandsSequenceCreator;

StartCallRequest request =
    StartCallRequest.builder()
        .setCommands(
            CommandsSequenceCreator.create()
                .dial("RECIPIENT_PHONE_NUMBER", dial -> dial
                    .from("SINCH_VIRTUAL_PHONE_NUMBER")
                    .onAnswer(answered -> answered.text(
                        "Hello from the Sinch Java SDK!",
                        "Emma",
                        greeting -> greeting.onFinish(Calls.hangup()))))
                .build())
        .build();

client.voice().v2().calls().start(request);
```

The same commands answer a Sinch Event, with `SinchEventResponses.response(...)` or, for a `call.incoming` event, `SinchEventResponses.incomingCallResponse(...)`.


### Your first request

Once your client is configured, you can send your first message. The example below uses the Conversation API to send a simple text message over SMS. Replace `CONVERSATION_APP_ID` with your app ID, `SINCH_VIRTUAL_PHONE_NUMBER` with your Sinch number and `RECIPIENT_PHONE_NUMBER` with the recipient's phone number:

```java
import com.sinch.sdk.domains.conversation.models.v1.ChannelRecipientIdentities;
import com.sinch.sdk.domains.conversation.models.v1.ChannelRecipientIdentity;
import com.sinch.sdk.domains.conversation.models.v1.ConversationChannel;
import com.sinch.sdk.domains.conversation.models.v1.messages.AppMessage;
import com.sinch.sdk.domains.conversation.models.v1.messages.request.SendMessageRequest;
import com.sinch.sdk.domains.conversation.models.v1.messages.response.SendMessageResponse;
import com.sinch.sdk.domains.conversation.models.v1.messages.types.text.TextMessage;
import java.util.Collections;

SendMessageRequest<TextMessage> request =
    SendMessageRequest.<TextMessage>builder()
        .setAppId("CONVERSATION_APP_ID")
        .setRecipient(
            ChannelRecipientIdentities.of(
                ChannelRecipientIdentity.builder()
                    .setChannel(ConversationChannel.SMS)
                    .setIdentity("RECIPIENT_PHONE_NUMBER")
                    .build()))
        .setMessage(
            AppMessage.<TextMessage>builder()
                .setBody(TextMessage.builder().setText("Hello from the Sinch Java SDK!").build())
                .build())
        .setChannelProperties(Collections.singletonMap("SMS_SENDER", "SINCH_VIRTUAL_PHONE_NUMBER"))
        .build();

SendMessageResponse response = client.conversation().messages().sendMessage(request);
```


## Logging

The SDK uses the Java 8 logging feature ([java.util.logging](https://docs.oracle.com/javase/8/docs/api/java/util/logging/package-summary.html#package.description))

When using Java logging, Loggers and severity can be configured by using a `logging.properties` file like:
```
# java.util.logging configuration sample
# See https://docs.oracle.com/javase/8/docs/api/java/util/logging/package-summary.html#package.description

#
# Layers logging severity configuration
#

# Sinch SDK 
com.sinch.level = INFO

# Apache HTTP Client
# org.apache.hc.level = 


#
# console output handler sample
#
handlers = java.util.logging.ConsoleHandler
java.util.logging.ConsoleHandler.formatter = java.util.logging.SimpleFormatter
java.util.logging.SimpleFormatter.format=[%1$tF %1$tT] [%4$-7s %2$s] %5$s %n
java.util.logging.ConsoleHandler.level = FINEST
```
If you are using a different logging framework (such as SLF4J or Spring), please refer to the documentation for your specific framework.


## Handling exceptions

When a backend call is unsuccessful, the SDK throws an `ApiException` (from `com.sinch.sdk.core.exceptions`). It is the base class for all Sinch API exceptions and exposes the HTTP status code through `getCode()`.


```java
import com.sinch.sdk.core.exceptions.ApiException;
import com.sinch.sdk.domains.numbers.api.v1.NumbersService;

NumbersService numbersService = sinchClient.numbers().v1();

try {
    AvailableNumbersListResponse response =
        numbersService.searchForAvailableNumbers(
            AvailableNumbersListQueryParameters.builder()
                .setRegionCode("US")
                .setType(NumberType.LOCAL)
                .build());
} catch (ApiException e) {
    // e.getCode() holds the HTTP status code, e.getMessage() the error detail
}
```

`ApiException` is an unchecked exception, so wrapping calls in a `try/catch` is optional but recommended. Catching `ApiException` handles every error raised by an API call, including its more specific subclasses:

- `ApiAuthException`: authentication/authorization failures.
- `ApiMappingException`: the response payload could not be deserialized into the expected type.
- `ApiHttpException`: a [low-level HTTP client](#low-level-http-client) call returned a status >= 400. `getResponse()` gives access to the raw response.

## Proxy configuration

If your network environment routes outbound traffic through an HTTP proxy, provide proxy
configuration via [HttpProxyConfiguration](https://github.com/sinch/sinch-sdk-java/blob/main/client/src/main/com/sinch/sdk/models/HttpProxyConfiguration.java) on the [Configuration](https://github.com/sinch/sinch-sdk-java/blob/main/client/src/main/com/sinch/sdk/models/Configuration.java) builder.

When used, all connections will go through the proxy (including OAuth).

**Unauthenticated proxy:**

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.HttpProxyConfiguration;

...
Configuration configuration = Configuration.builder()
        .setKeyId(PARAM_KEY_ID)
        .setKeySecret(PARAM_KEY_SECRET)
        .setProjectId(PARAM_PROJECT_ID)
        .setHttpProxyConfiguration(
                HttpProxyConfiguration.builder()
                        .setHostname(PARAM_PROXY_HOSTNAME)
                        .setPort(PARAM_PROXY_PORT)
                        .build())
        .build();
SinchClient client = new SinchClient(configuration);
```

**Authenticated proxy:**


```java
Configuration configuration = Configuration.builder()
        .setKeyId(PARAM_KEY_ID)
        .setKeySecret(PARAM_KEY_SECRET)
        .setProjectId(PARAM_PROJECT_ID)
        .setHttpProxyConfiguration(
              HttpProxyConfiguration.builder()
                  .setHostname(PARAM_PROXY_HOSTNAME)
                  .setPort(PARAM_PROXY_PORT)
                  .setUsername(PARAM_PROXY_USERNAME)
                  // prefer char[] over String to reduce password exposure in heap memory    
                  .setPassword(PARAM_PROXY_PASSWORD_AS_CHAR_ARRAY)
                  .build())
        .build();
SinchClient client = new SinchClient(configuration);
```


## Retry configuration

When an API call or OAuth token request returns HTTP 429 (Too Many Requests), the SDK retries automatically. Configure this on `SinchClient`; the same settings apply to product API calls and token fetches.

| Field | Type | Default | Description |
|-------|------|---------|-------------|
| `retryPolicy` | `RetryPolicy` | `DEFAULT` | `DEFAULT`: honor `Retry-After` when present, otherwise exponential backoff. `RETRY_AFTER`: retry only when a usable `Retry-After` header is present. `BACKOFF`: ignore `Retry-After` and use full-jitter exponential backoff. `NONE`: disable automatic retries. |
| `maxRetryCount` | `number` | `3` | Maximum retries after the first attempt before the error is surfaced to the caller. Must be a non-negative integer (`0` is allowed; decimals are rejected). |
| `exponentialBackoff` | `number` | `4` | Growth factor for the backoff ceiling (`1000ms * exponentialBackoff^attempt`). The wait is a random value between 0 and that ceiling. Must be a positive number (`> 0`; decimals are allowed). |

`Retry-After` may be a delay in seconds or an HTTP-date (RFC 7231). A small jitter (0–250 ms) is added so concurrent clients do not retry in lockstep. Invalid values are rejected.

### Retry settings

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.RetryConfiguration;
import com.sinch.sdk.models.RetryPolicy;

...
Configuration configuration = Configuration.builder()
         ...
        .setRetryConfiguration(
                RetryConfiguration.builder()
                        .setRetryPolicy(RetryPolicy.BACKOFF)
                        .setMaxRetryCount(5)
                        .setExponentialBackoff(2)
                        .build())
        .build();
SinchClient client = new SinchClient(configuration);
```

### Disable Retry Policy

To disable automatic retries (for example when an outer HTTP layer already honors `Retry-After`):

```java
Configuration configuration = Configuration.builder()
        ...
        .setRetryConfiguration(
                RetryConfiguration.builder()
                        .setRetryPolicy(RetryPolicy.NONE)
                        .build())
        .build();
SinchClient client = new SinchClient(configuration);
```

## Transport settings

`SinchClient` accepts optional transport-level settings alongside credentials. They apply to product API calls and to OAuth token fetches.

| Field | Type | Default | Description |
|-------|------|---------|-------------|
| `timeoutSeconds` | `int` | `60` | HTTP I/O timeout in seconds. Pass `0` to disable the timeout. Negative values are rejected. |
| `useSinchAuth` | `boolean` | `true` | When `true`, the SDK authenticates the requests (OAuth access token, SMS API token or signed request). Set `false` to disable Sinch authentication, whatever the scheme: no token is fetched and no `Authorization` header is added. Only the identifiers that are part of the URL (`projectId`, `servicePlanId`) are then required. |

### Timeout

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.TransportSettings;

...
Configuration configuration = Configuration.builder()
        ...
        .setTransportSettings(
                TransportSettings.builder()
                        .setTimeoutSeconds(30)
                        .build())
        .build();
SinchClient client = new SinchClient(configuration);
```

### Disable Sinch authentication

```java
Configuration configuration = Configuration.builder()
        ...
        .setTransportSettings(
                TransportSettings.builder()
                        .setUseSinchAuth(false)
                        .build())
        .build();
SinchClient client = new SinchClient(configuration);
```

## Low-level HTTP client

`sinchClient.http()` sends raw HTTP requests to any Sinch API, including the endpoints not covered by the SDK yet (e.g. sources generated from an OpenAPI specification). The SDK still takes care of:
- the authentication: OAuth2 and its token cache when `keyId` and `keySecret` are set (`projectId` is not required: it is part of the URL), otherwise the SMS API token or the signed request of the application credentials
- the HTTP 429 retries (see [Retry configuration](#retry-configuration))
- the timeout and the `User-Agent` header, whose auxiliary flag ends with `http` for these requests

Everything else is up to the caller: the URL, the query parameters and the body are sent **untouched** (only a missing leading `?` is added to the query parameters).

```java
import com.sinch.sdk.SinchClient;
import com.sinch.sdk.core.exceptions.ApiHttpException;
import com.sinch.sdk.core.http.transport.HttpHeaders;
import com.sinch.sdk.core.http.transport.HttpResponse;
import com.sinch.sdk.http.HttpCallParameters;
import com.sinch.sdk.http.HttpRequestOptions;
import com.sinch.sdk.models.Configuration;
import com.sinch.sdk.models.RetryConfiguration;
import com.sinch.sdk.models.RetryPolicy;
import java.util.Map;

SinchClient sinchClient =
    new SinchClient(Configuration.builder().setKeyId(keyId).setKeySecret(keySecret).build());

HttpResponse response =
    sinchClient
        .http()
        .get(
            "https://numbers.api.sinch.com/v1/projects/" + projectId + "/activeNumbers",
            HttpCallParameters.builder()
                // pre-encoded; the leading "?" is added when missing
                .setQueryParameters("?regionCode=US&type=LOCAL&pageSize=5")
                .setHeaders(new HttpHeaders().set("accept", "application/json"))
                .build());
Map<String, Object> activeNumbers = response.getContent().asMap();

sinchClient
    .http()
    .post(
        "https://lookup.api.sinch.com/v2/projects/" + projectId + "/lookups",
        "{\"number\":\"+14045001000\"}",
        HttpCallParameters.builder()
            .setHeaders(new HttpHeaders().set("content-type", "application/json"))
            // request level overrides
            .setOptions(
                HttpRequestOptions.builder()
                    .setTimeoutSeconds(10)
                    .setRetryConfiguration(
                        RetryConfiguration.builder().setRetryPolicy(RetryPolicy.NONE).build())
                    .build())
            .build());

try {
  sinchClient
      .http()
      .get(
          "https://numbers.api.sinch.com/v1/projects/"
              + projectId
              + "/availableNumbers/+12015555555");
} catch (ApiHttpException e) {
  // status >= 400: getCode() is the status, and the response remains readable
  String error = e.getResponse().getContent().asString();
}
```

| Method | Body |
|--------|------|
| `get(url[, parameters])` / `delete(url[, parameters])` | none |
| `post(url, body, parameters)` / `put(...)` / `patch(...)` | `String` (encoded with the charset of the `content-type` header, UTF-8 by default), `byte[]` or `File`, sent untouched. The `content-type` header is required: an `IllegalArgumentException` is thrown without it |
| `postFormData(url, formParameters, parameters)` | `Map<String, ?>` of `String`, `byte[]`, `File` or collections of them, sent as `multipart/form-data` (the SDK sets the `content-type` with its boundary). A `null` value is omitted |

`parameters` (a `HttpCallParameters`, `null` when none) holds the `queryParameters`, the `headers` (an `HttpHeaders`, or a `Map<String, String>` for one value per header) and the `options`. The URL is sent as is; the query parameters are appended to it, with a leading `?` added when missing. The options override the client settings for this call only:

| Option | Default | Description |
|--------|---------|-------------|
| `useSinchAuth` | `TransportSettings.getUseSinchAuth()` | `false` sends the request without `Authorization` header: set your own. Since the client setting is only the default, a single call can enable the authentication as long as credentials are set. |
| `timeoutSeconds` | `TransportSettings.getTimeoutSeconds()` | Timeout waiting for the response, `0` to disable it. The connect timeout remains the client one. |
| `retryConfiguration` | `Configuration.getRetryConfiguration()` | Replaces the whole retry configuration for this call. |

The returned `HttpResponse` (from `com.sinch.sdk.core.http.transport`) exposes `getStatus()`, `getHeaders()` (case-insensitive names, multiple values) and `getContent()`, fully loaded in memory: `asString()`, `asBytes()`, `asMap()` or `asStream()`. A status >= 400 is thrown as an `ApiHttpException`, whose `getResponse()` can still be read.

Known limitations:
- no automatic pagination, and no path segment or query parameter encoding
- field names are the raw ones from the API specification
- a single authentication scheme is used: OAuth2 when `keyId` and `keySecret` are set, otherwise the SMS API token or the application signature. Setting both of them without OAuth2 throws an `IllegalStateException`, as the SDK cannot tell which API is called; so does an authenticated call without any credentials
- a signed request (application credentials) only supports a `String` body
- the response content is loaded in memory, and stream bodies are not supported so that a request can be sent again on retry

## Third-party dependencies
The SDK relies on the following third-party dependencies:
- [Jackson](https://github.com/FasterXML/jackson-jakarta-rs-providers): provides JSON serialization/deserialization functionality.
- [Apache HTTP client](https://hc.apache.org/httpcomponents-client-ga/): manages communication with Sinch products' REST APIs.

### Jackson/Java EE/jaxrs/Jakarta Compatibility Consideration
The transition from `javax` to `jakarta` namespaces with the Java EE to Jakarta EE migration may cause compatibility issues. Refer to [Oracle's note about the transition](https://docslib.org/doc/1185955/transition-from-java-ee-to-jakarta-ee-ee-conclusion-what-happened-and-what-you-need-to-know) for additional details.

Jackson maintainers provide two variants of the library:
> (*) NOTE: Jakarta-RS is the package under jakarta.ws.rs, replacing older JAX-RS which lived under javax.ws.rs. For JAX-RS variant, see repo jackson-jaxrs-providers

By default, the Sinch Java SDK uses the "new" [jackson-jakarta-rs-providers](https://github.com/FasterXML/jackson-jakarta-rs-providers). However, you can switch to the "older" [jackson-jaxrs-providers](https://github.com/FasterXML/jackson-jaxrs-providers) if required.

#### Switching to `jackson-jaxrs-providers`
Depending on your use case, you may need to adjust dependencies to enable `jaxrs` usage.

Add the following dependency to your configuration:
Note: Replace `VERSION-YOU-WANT-TO-BE-USED` with a Jackson version of at least `2.15.2`.
```xml
...
    <dependency>
      <groupId>com.sinch.sdk</groupId>
      <artifactId>sinch-sdk-java</artifactId>
      <version>${sinch.sdk.java.version}</version>
      <exclusions>
        <exclusion>
          <groupId>com.fasterxml.jackson.jaxrs</groupId>
          <artifactId>jackson-jakarta-rs-json-provider</artifactId>
        </exclusion>
      </exclusions>
    </dependency>
    <dependency>
        <groupId>com.fasterxml.jackson.jakarta.rs</groupId>
        <artifactId>jackson-jaxrs-json-provider</artifactId>
        <version>VERSION-YOU-WANT-TO-BE-USED</version>
    </dependency>
...
```

## Examples

You can find:
- self-contained code snippets covering every API operation in the [examples/snippets](https://github.com/sinch/sinch-sdk-java/tree/main/examples/snippets) folder.
- getting started guides for specific use cases in the [examples/getting-started](https://github.com/sinch/sinch-sdk-java/tree/main/examples/getting-started) folder.
- a Spring Boot server template to process received Sinch Events in the [examples/sinch-events](https://github.com/sinch/sinch-sdk-java/tree/main/examples/sinch-events) folder.
- an SDK client template application in the [examples/client](https://github.com/sinch/sinch-sdk-java/tree/main/examples/client) folder.
- step-by-step tutorials combining multiple SDK features in the [examples/tutorials](https://github.com/sinch/sinch-sdk-java/tree/main/examples/tutorials) folder.


## Changelog & Migration
For information about the latest changes in the SDK, please refer to the [CHANGELOG](https://github.com/sinch/sinch-sdk-java/blob/main/CHANGELOG.md) file
and the [MIGRATION-GUIDE](https://github.com/sinch/sinch-sdk-java/blob/main/MIGRATION-GUIDE.md) for instructions on how to update your code when upgrading to a new major version of the SDK.

## License

This project is licensed under the Apache License. See the [LICENSE](https://github.com/sinch/sinch-sdk-java/blob/main/LICENSE) file for the license text.

## Contact

Developer Experience engineering team: [team-developer-experience@sinch.com](mailto:team-developer-experience@sinch.com)
