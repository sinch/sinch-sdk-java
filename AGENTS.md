<!-- DRAFT for github.com/sinch/sinch-sdk-java (main @ 047b5f78). Proposed path: /AGENTS.md. Not written to the repo. -->
# AGENTS.md: Sinch Java SDK

Instructions for AI coding agents that use or change this SDK. For the Sinch documentation map, read https://developers.sinch.com/llms.txt. For rules that apply to every Sinch API, read https://developers.sinch.com/AGENTS.md.

## What this SDK covers

`com.sinch.sdk:sinch-sdk-java` (Maven Central) is the Java client for the Sinch REST APIs: Conversation API, Voice API v2, Voice API v1, Numbers API, Verification API and Number Lookup API. It also includes the SMS API, which has reached end of sale. Use the Conversation API for SMS in new work. For new voice builds, use Voice API v2.

## Install and create a client

```xml
<dependency>
  <groupId>com.sinch.sdk</groupId>
  <artifactId>sinch-sdk-java</artifactId>
  <version>${sdk.version}</version>
</dependency>
```

```java
Configuration configuration = Configuration.builder()
    .setProjectId(System.getenv("SINCH_PROJECT_ID"))
    .setKeyId(System.getenv("SINCH_KEY_ID"))
    .setKeySecret(System.getenv("SINCH_KEY_SECRET"))
    .setConversationRegion(ConversationRegion.EU) // required for the Conversation API
    .build();
SinchClient client = new SinchClient(configuration);
```

- Read credentials from environment variables or a secret manager. Never hard-code, print or log the key secret.
- Verification and Voice API v1 use application credentials. See their README sections.

## Lists and pagination

List methods return a `ListResponse<T>` subclass (for example `ActiveNumbersListResponse`). `iterator()` and `stream()` go through every item and fetch the next pages on demand. `getContent()`, `hasNextPage()` and `nextPage()` work one page at a time.

```java
client.numbers().v1().list().iterator()
    .forEachRemaining(n -> System.out.println(n.getPhoneNumber()));
```

## Enum-like parameters

Enum-like values are `EnumDynamic` classes with constants, for example `NumberType.MOBILE`, `NumberType.LOCAL` and `NumberType.TOLL_FREE`. Use the constants. `valueOf(String)` exists only so that new API values keep working.

## Errors, rate limits and retries

- Failed calls throw `com.sinch.sdk.core.exceptions.ApiException` (unchecked). Check its HTTP code.
- On HTTP 429, wait and retry with exponential backoff. If the response has a `Retry-After` header, wait at least that long.
- Don't retry other 4xx errors unchanged.

## Rules

- Ask the user before any call that sends a message, places a call, rents or releases a number, or may cost money.
- Start with a read-only call (for example listing active numbers) to check the credentials.

## Working on this repo

- The modules are `core`, `client` and `openapi-contracts` (generated from the OpenAPI files). See `ARCHITECTURE.md`. Snippets are in `examples/snippets`.
- Don't change public signatures or return types without a major version. See `MIGRATION-GUIDE.md`.
