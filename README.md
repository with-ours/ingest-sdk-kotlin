# Ours Privacy Kotlin API Library

<!-- x-release-please-start-version -->

[![Maven Central](https://img.shields.io/maven-central/v/com.oursprivacy/ours-privacy-kotlin)](https://central.sonatype.com/artifact/com.oursprivacy/ours-privacy-kotlin/1.33.0)
[![javadoc](https://javadoc.io/badge2/com.oursprivacy/ours-privacy-kotlin/javadoc.svg)](https://javadoc.io/doc/com.oursprivacy/ours-privacy-kotlin/1.33.0)

<!-- x-release-please-end -->

The Ours Privacy Kotlin SDK provides convenient access to the [Ours Privacy REST API](https://docs.oursprivacy.com) from applications written in Kotlin.

<!-- x-release-please-start-version -->

The REST API documentation can be found on [docs.oursprivacy.com](https://docs.oursprivacy.com). KDocs are available on [javadoc.io](https://javadoc.io/doc/com.oursprivacy/ours-privacy-kotlin/1.33.0).

<!-- x-release-please-end -->

`token` is the Source token from your Ours Privacy dashboard. Events must be allow-listed: an event that isn't on your [Event Allowlist](https://docs.oursprivacy.com/docs/allow-listing-events) isn't forwarded to your destinations.

See the [SDK guide](https://docs.oursprivacy.com/docs/kotlin) and the runnable code in [`ours-privacy-kotlin-example`](ours-privacy-kotlin-example).

## Installation

<!-- x-release-please-start-version -->

### Gradle

```kotlin
implementation("com.oursprivacy:ours-privacy-kotlin:1.33.0")
```

### Maven

```xml
<dependency>
  <groupId>com.oursprivacy</groupId>
  <artifactId>ours-privacy-kotlin</artifactId>
  <version>1.33.0</version>
</dependency>
```

<!-- x-release-please-end -->

## Requirements

This library requires Java 8 or later. Kotlin projects need Kotlin 2.2 or later.

Version 2.0.0 raised the minimum Kotlin version from 1.8 to 2.2. Projects on Kotlin 1.x can keep using the 1.x releases.

## Usage

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams
import com.oursprivacy.models.track.TrackEventResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()

val params: TrackEventParams = TrackEventParams.builder()
    .token("YOUR_SOURCE_TOKEN")
    .event("signup_completed")
    .distinctId("evt_01J9ZK3Q7X")
    .eventProperties(TrackEventParams.EventProperties.builder()
        .putAdditionalProperty("plan", JsonValue.from("pro"))
        .putAdditionalProperty("value", JsonValue.from(49))
        .putAdditionalProperty("currency", JsonValue.from("USD"))
        .build())
    .externalId("crm_contact_1042")
    .identityContext(TrackEventParams.IdentityContext.builder()
        .ip("203.0.113.10")
        .userAgent("Mozilla/5.0")
        .build())
    .build()
val response: TrackEventResponse = client.track().event(params)
```

### Identify a visitor

Set properties on a visitor, creating the visitor if there's no match.

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.models.visitor.VisitorUpsertParams
import com.oursprivacy.models.visitor.VisitorUpsertResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()

val params: VisitorUpsertParams = VisitorUpsertParams.builder()
    .token("YOUR_SOURCE_TOKEN")
    .userProperties(VisitorUpsertParams.UserProperties.builder()
        .firstName("Sample")
        .lastName("User")
        .build())
    .email("user@example.com")
    .build()
val response: VisitorUpsertResponse = client.visitor().upsert(params)
```

### Send a batch of events

Send many events in one request, each with its own required `distinctId`.

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.models.batch.BatchCreateParams
import com.oursprivacy.models.batch.BatchCreateResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()

val params: BatchCreateParams = BatchCreateParams.builder()
    .token("YOUR_SOURCE_TOKEN")
    .addEvent(BatchCreateParams.Event.builder()
        .event("signup_completed")
        .distinctId("evt_01J9ZK3Q7X")
        .externalId("crm_contact_1042")
        .build())
    .addEvent(BatchCreateParams.Event.builder()
        .event("plan_upgraded")
        .distinctId("evt_01J9ZK3Q8Y")
        .externalId("crm_contact_1042")
        .build())
    .build()
val batch: BatchCreateResponse = client.batch().create(params)
```

A partial success returns HTTP 207 with a result for each row. Retry only the rows whose `code` is `queue_failed`, with the same `distinctId`. You can backfill events up to one year old; older `time` values are clamped.

### Get an experiment assignment

Look up a visitor's variant, using the experiment's `exp_*` token rather than the Source token.

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.models.experiments.ExperimentAssignmentParams
import com.oursprivacy.models.experiments.ExperimentAssignmentResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()

val params: ExperimentAssignmentParams = ExperimentAssignmentParams.builder()
    .experimentKey("checkout_redesign")
    .token("exp_YOUR_EXPERIMENT_TOKEN")
    .visitorId("visitor_1042")
    .build()
val response: ExperimentAssignmentResponse = client.experiments().assignment(params)
```

### Further reading

The docs cover each endpoint in full.

- [Track](https://docs.oursprivacy.com/docs/reference/track)
- [Identify](https://docs.oursprivacy.com/docs/reference/identify)
- [Batch](https://docs.oursprivacy.com/docs/reference/batch)
- [Rate limits](https://docs.oursprivacy.com/docs/reference/rate-limits)
- [Server-side experimentation](https://docs.oursprivacy.com/docs/experimentation/server-side)

## Client configuration

Configure the client using system properties or environment variables:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()
```

Or manually:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()
```

Or using a combination of the two approaches:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()
```

See this table for the available options:

| Setter    | System property       | Environment variable    | Required | Default value                          |
| --------- | --------------------- | ----------------------- | -------- | -------------------------------------- |
| `baseUrl` | `oursprivacy.baseUrl` | `OURS_PRIVACY_BASE_URL` | true     | `"https://api.oursprivacy.com/api/v1"` |

System properties take precedence over environment variables.

> [!TIP]
> Don't create more than one client in the same application. Each client has a connection pool and
> thread pools, which are more efficient to share between requests.

### Modifying configuration

To temporarily use a modified client configuration, while reusing the same connection and thread pools, call `withOptions()` on any client or service:

```kotlin
import com.oursprivacy.client.OursPrivacyClient

val clientWithOptions: OursPrivacyClient = client.withOptions {
    it.baseUrl("https://example.com")
    it.maxRetries(42)
}
```

The `withOptions()` method does not affect the original client or service.

## Requests and responses

To send a request to the Ours Privacy API, build an instance of some `Params` class and pass it to the corresponding client method. When the response is received, it will be deserialized into an instance of a Kotlin class.

For example, `client.track().event(...)` should be called with an instance of `TrackEventParams`, and it will return an instance of `TrackEventResponse`.

## Immutability

Each class in the SDK has an associated [builder](https://blogs.oracle.com/javamagazine/post/exploring-joshua-blochs-builder-design-pattern-in-java) or factory method for constructing it.

Each class is [immutable](https://docs.oracle.com/javase/tutorial/essential/concurrency/immutable.html) once constructed. If the class has an associated builder, then it has a `toBuilder()` method, which can be used to convert it back to a builder for making a modified copy.

Because each class is immutable, builder modification will _never_ affect already built class instances.

## Asynchronous execution

The default client is synchronous. To switch to asynchronous execution, call the `async()` method:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams
import com.oursprivacy.models.track.TrackEventResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClient = OursPrivacyOkHttpClient.fromEnv()

val params: TrackEventParams = TrackEventParams.builder()
    .token("YOUR_SOURCE_TOKEN")
    .event("signup_completed")
    .distinctId("evt_01J9ZK3Q7X")
    .eventProperties(TrackEventParams.EventProperties.builder()
        .putAdditionalProperty("plan", JsonValue.from("pro"))
        .putAdditionalProperty("value", JsonValue.from(49))
        .putAdditionalProperty("currency", JsonValue.from("USD"))
        .build())
    .externalId("crm_contact_1042")
    .identityContext(TrackEventParams.IdentityContext.builder()
        .ip("203.0.113.10")
        .userAgent("Mozilla/5.0")
        .build())
    .build()
val response: TrackEventResponse = client.async().track().event(params)
```

Or create an asynchronous client from the beginning:

```kotlin
import com.oursprivacy.client.OursPrivacyClientAsync
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClientAsync
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams
import com.oursprivacy.models.track.TrackEventResponse

// Configures using the `oursprivacy.baseUrl` system property
// Or configures using the `OURS_PRIVACY_BASE_URL` environment variable
val client: OursPrivacyClientAsync = OursPrivacyOkHttpClientAsync.fromEnv()

val params: TrackEventParams = TrackEventParams.builder()
    .token("YOUR_SOURCE_TOKEN")
    .event("signup_completed")
    .distinctId("evt_01J9ZK3Q7X")
    .eventProperties(TrackEventParams.EventProperties.builder()
        .putAdditionalProperty("plan", JsonValue.from("pro"))
        .putAdditionalProperty("value", JsonValue.from(49))
        .putAdditionalProperty("currency", JsonValue.from("USD"))
        .build())
    .externalId("crm_contact_1042")
    .identityContext(TrackEventParams.IdentityContext.builder()
        .ip("203.0.113.10")
        .userAgent("Mozilla/5.0")
        .build())
    .build()
val response: TrackEventResponse = client.track().event(params)
```

The asynchronous client supports the same options as the synchronous one, except most methods are [suspending](https://kotlinlang.org/docs/coroutines-guide.html).

## Raw responses

The SDK defines methods that deserialize responses into instances of Kotlin classes. However, these methods don't provide access to the response headers, status code, or the raw response body.

To access this data, prefix any HTTP method call on a client or service with `withRawResponse()`:

```kotlin
import com.oursprivacy.core.http.Headers
import com.oursprivacy.core.http.HttpResponseFor
import com.oursprivacy.models.track.TrackEventParams
import com.oursprivacy.models.track.TrackEventResponse

val params: TrackEventParams = TrackEventParams.builder()
    .token("REPLACE_ME")
    .event("REPLACE_ME")
    .build()
val response: HttpResponseFor<TrackEventResponse> = client.track().withRawResponse().event(params)

val statusCode: Int = response.statusCode()
val headers: Headers = response.headers()
```

You can still deserialize the response into an instance of a Kotlin class if needed:

```kotlin
import com.oursprivacy.models.track.TrackEventResponse

val parsedResponse: TrackEventResponse = response.parse()
```

## Error handling

The SDK throws custom unchecked exception types:

- [`OursPrivacyServiceException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyServiceException.kt): Base class for HTTP errors. See this table for which exception subclass is thrown for each HTTP status code:

  | Status | Exception                                                                                                                           |
  | ------ | ----------------------------------------------------------------------------------------------------------------------------------- |
  | 400    | [`BadRequestException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/BadRequestException.kt)                     |
  | 401    | [`UnauthorizedException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/UnauthorizedException.kt)                 |
  | 403    | [`PermissionDeniedException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/PermissionDeniedException.kt)         |
  | 404    | [`NotFoundException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/NotFoundException.kt)                         |
  | 422    | [`UnprocessableEntityException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/UnprocessableEntityException.kt)   |
  | 429    | [`RateLimitException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/RateLimitException.kt)                       |
  | 5xx    | [`InternalServerException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/InternalServerException.kt)             |
  | others | [`UnexpectedStatusCodeException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/UnexpectedStatusCodeException.kt) |

- [`OursPrivacyIoException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyIoException.kt): I/O networking errors.

- [`OursPrivacyRetryableException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyRetryableException.kt): Generic error indicating a failure that could be retried by the client.

- [`OursPrivacyInvalidDataException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyInvalidDataException.kt): Failure to interpret successfully parsed data. For example, when accessing a property that's supposed to be required, but the API unexpectedly omitted it from the response.

- [`OursPrivacyException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyException.kt): Base class for all exceptions. Most errors will result in one of the previously mentioned ones, but completely generic errors may be thrown using the base class.

## Logging

Enable logging by setting the `OURS_PRIVACY_LOG` environment variable to `info`:

```sh
export OURS_PRIVACY_LOG=info
```

Or to `debug` for more verbose logging:

```sh
export OURS_PRIVACY_LOG=debug
```

Or configure the client manually using the `logLevel` method:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.core.LogLevel

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .logLevel(LogLevel.INFO)
    .build()
```

## ProGuard and R8

Although the SDK uses reflection, it is still usable with [ProGuard](https://github.com/Guardsquare/proguard) and [R8](https://developer.android.com/topic/performance/app-optimization/enable-app-optimization) because `ours-privacy-kotlin-core` is published with a [configuration file](ours-privacy-kotlin-core/src/main/resources/META-INF/proguard/ours-privacy-kotlin-core.pro) containing [keep rules](https://www.guardsquare.com/manual/configuration/usage).

ProGuard and R8 should automatically detect and use the published rules, but you can also manually copy the keep rules if necessary.

## Jackson

The SDK depends on [Jackson](https://github.com/FasterXML/jackson) for JSON serialization/deserialization. It is compatible with version 2.13.4 or higher, but depends on version 2.18.2 by default.

The SDK throws an exception if it detects an incompatible Jackson version at runtime (e.g. if the default version was overridden in your Maven or Gradle config).

If the SDK threw an exception, but you're _certain_ the version is compatible, then disable the version check using the `checkJacksonVersionCompatibility` on [`OursPrivacyOkHttpClient`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClient.kt) or [`OursPrivacyOkHttpClientAsync`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClientAsync.kt).

> [!CAUTION]
> We make no guarantee that the SDK works correctly when the Jackson version check is disabled.

Also note that there are bugs in older Jackson versions that can affect the SDK. We don't work around all Jackson bugs ([example](https://github.com/FasterXML/jackson-databind/issues/3240)) and expect users to upgrade Jackson for those instead.

## Network options

### Retries

The SDK automatically retries 2 times by default, with a short exponential backoff between requests.

Only the following error types are retried:

- Connection errors (for example, due to a network connectivity problem)
- 408 Request Timeout
- 409 Conflict
- 429 Rate Limit
- 5xx Internal

The API may also explicitly instruct the SDK to retry or not retry a request.

To set a custom number of retries, configure the client using the `maxRetries` method:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .maxRetries(4)
    .build()
```

### Timeouts

Requests time out after 1 minute by default.

To set a custom timeout, configure the method call using the `timeout` method:

```kotlin
import com.oursprivacy.models.track.TrackEventResponse

val response: TrackEventResponse = client.track().event(
  params, RequestOptions.builder().timeout(Duration.ofSeconds(30)).build()
)
```

Or configure the default for all method calls at the client level:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import java.time.Duration

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .timeout(Duration.ofSeconds(30))
    .build()
```

### Proxies

To route requests through a proxy, configure the client using the `proxy` method:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import java.net.InetSocketAddress
import java.net.Proxy

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .proxy(Proxy(
      Proxy.Type.HTTP, InetSocketAddress(
        "https://example.com", 8080
      )
    ))
    .build()
```

If the proxy responds with `407 Proxy Authentication Required`, supply credentials by also configuring `proxyAuthenticator`:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import com.oursprivacy.core.http.ProxyAuthenticator

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .proxy(...)
    // Or a custom implementation of `ProxyAuthenticator`.
    .proxyAuthenticator(ProxyAuthenticator.basic("username", "password"))
    .build()
```

### Connection pooling

To customize the underlying OkHttp connection pool, configure the client using the `maxIdleConnections` and `keepAliveDuration` methods:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient
import java.time.Duration

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    // If `maxIdleConnections` is set, then `keepAliveDuration` must be set, and vice versa.
    .maxIdleConnections(10)
    .keepAliveDuration(Duration.ofMinutes(2))
    .build()
```

If both options are unset, OkHttp's default connection pool settings are used.

### HTTPS

> [!NOTE]
> Most applications should not call these methods, and instead use the system defaults. The defaults include
> special optimizations that can be lost if the implementations are modified.

To configure how HTTPS connections are secured, configure the client using the `sslSocketFactory`, `trustManager`, and `hostnameVerifier` methods:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    // If `sslSocketFactory` is set, then `trustManager` must be set, and vice versa.
    .sslSocketFactory(yourSSLSocketFactory)
    .trustManager(yourTrustManager)
    .hostnameVerifier(yourHostnameVerifier)
    .build()
```

### Custom HTTP client

The SDK consists of three artifacts:

- `ours-privacy-kotlin-core`
  - Contains core SDK logic
  - Does not depend on [OkHttp](https://lysine.dev/okhttp/)
  - Exposes [`OursPrivacyClient`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClient.kt), [`OursPrivacyClientAsync`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientAsync.kt), [`OursPrivacyClientImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientImpl.kt), and [`OursPrivacyClientAsyncImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientAsyncImpl.kt), all of which can work with any HTTP client
- `ours-privacy-kotlin-client-okhttp`
  - Depends on [OkHttp](https://lysine.dev/okhttp/)
  - Exposes [`OursPrivacyOkHttpClient`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClient.kt) and [`OursPrivacyOkHttpClientAsync`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClientAsync.kt), which provide a way to construct [`OursPrivacyClientImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientImpl.kt) and [`OursPrivacyClientAsyncImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientAsyncImpl.kt), respectively, using OkHttp
- `ours-privacy-kotlin`
  - Depends on and exposes the APIs of both `ours-privacy-kotlin-core` and `ours-privacy-kotlin-client-okhttp`
  - Does not have its own logic

This structure allows replacing the SDK's default HTTP client without pulling in unnecessary dependencies.

#### Customized [`OkHttpClient`](https://lysine.dev/okhttp/4.x/okhttp/okhttp3/-ok-http-client/index.html)

> [!TIP]
> Try the available [network options](#network-options) before replacing the default client.

To use a customized `OkHttpClient`:

1. Replace your [`ours-privacy-kotlin` dependency](#installation) with `ours-privacy-kotlin-core`
2. Copy `ours-privacy-kotlin-client-okhttp`'s [`OkHttpClient`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OkHttpClient.kt) class into your code and customize it
3. Construct [`OursPrivacyClientImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientImpl.kt) or [`OursPrivacyClientAsyncImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientAsyncImpl.kt), similarly to [`OursPrivacyOkHttpClient`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClient.kt) or [`OursPrivacyOkHttpClientAsync`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClientAsync.kt), using your customized client

### Completely custom HTTP client

To use a completely custom HTTP client:

1. Replace your [`ours-privacy-kotlin` dependency](#installation) with `ours-privacy-kotlin-core`
2. Write a class that implements the [`HttpClient`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/core/http/HttpClient.kt) interface
3. Construct [`OursPrivacyClientImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientImpl.kt) or [`OursPrivacyClientAsyncImpl`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/client/OursPrivacyClientAsyncImpl.kt), similarly to [`OursPrivacyOkHttpClient`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClient.kt) or [`OursPrivacyOkHttpClientAsync`](ours-privacy-kotlin-client-okhttp/src/main/kotlin/com/oursprivacy/client/okhttp/OursPrivacyOkHttpClientAsync.kt), using your new client class

## Undocumented API functionality

The SDK is typed for convenient usage of the documented API. However, it also supports working with undocumented or not yet supported parts of the API.

### Parameters

To set undocumented parameters, call the `putAdditionalHeader`, `putAdditionalQueryParam`, or `putAdditionalBodyProperty` methods on any `Params` class:

```kotlin
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams

val params: TrackEventParams = TrackEventParams.builder()
    .putAdditionalHeader("Secret-Header", "42")
    .putAdditionalQueryParam("secret_query_param", "42")
    .putAdditionalBodyProperty("secretProperty", JsonValue.from("42"))
    .build()
```

These can be accessed on the built object later using the `_additionalHeaders()`, `_additionalQueryParams()`, and `_additionalBodyProperties()` methods.

To set undocumented parameters on _nested_ headers, query params, or body classes, call the `putAdditionalProperty` method on the nested class:

```kotlin
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams

val params: TrackEventParams = TrackEventParams.builder()
    .defaultProperties(TrackEventParams.DefaultProperties.builder()
        .putAdditionalProperty("secretProperty", JsonValue.from("42"))
        .build())
    .build()
```

These properties can be accessed on the nested built object later using the `_additionalProperties()` method.

To set a documented parameter or property to an undocumented or not yet supported _value_, pass a [`JsonValue`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/core/Values.kt) object to its setter:

```kotlin
import com.oursprivacy.core.JsonValue
import com.oursprivacy.models.track.TrackEventParams

val params: TrackEventParams = TrackEventParams.builder()
    .token(JsonValue.from(42))
    .event("signup_completed")
    .distinctId("evt_01J9ZK3Q7X")
    .eventProperties(TrackEventParams.EventProperties.builder()
        .putAdditionalProperty("plan", JsonValue.from("pro"))
        .putAdditionalProperty("value", JsonValue.from(49))
        .putAdditionalProperty("currency", JsonValue.from("USD"))
        .build())
    .externalId("crm_contact_1042")
    .identityContext(TrackEventParams.IdentityContext.builder()
        .ip("203.0.113.10")
        .userAgent("Mozilla/5.0")
        .build())
    .build()
```

The most straightforward way to create a [`JsonValue`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/core/Values.kt) is using its `from(...)` method:

```kotlin
import com.oursprivacy.core.JsonValue

// Create primitive JSON values
val nullValue: JsonValue = JsonValue.from(null)
val booleanValue: JsonValue = JsonValue.from(true)
val numberValue: JsonValue = JsonValue.from(42)
val stringValue: JsonValue = JsonValue.from("Hello World!")

// Create a JSON array value equivalent to `["Hello", "World"]`
val arrayValue: JsonValue = JsonValue.from(listOf(
  "Hello", "World"
))

// Create a JSON object value equivalent to `{ "a": 1, "b": 2 }`
val objectValue: JsonValue = JsonValue.from(mapOf(
  "a" to 1, "b" to 2
))

// Create an arbitrarily nested JSON equivalent to:
// {
//   "a": [1, 2],
//   "b": [3, 4]
// }
val complexValue: JsonValue = JsonValue.from(mapOf(
  "a" to listOf(
    1, 2
  ), "b" to listOf(
    3, 4
  )
))
```

Normally a `Builder` class's `build` method will throw [`IllegalStateException`](https://docs.oracle.com/javase/8/docs/api/java/lang/IllegalStateException.html) if any required parameter or property is unset.

To forcibly omit a required parameter or property, pass [`JsonMissing`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/core/Values.kt):

```kotlin
import com.oursprivacy.core.JsonMissing
import com.oursprivacy.models.track.TrackEventParams

val params: TrackEventParams = TrackEventParams.builder()
    .event("P")
    .token(JsonMissing.of())
    .build()
```

### Response properties

To access undocumented response properties, call the `_additionalProperties()` method:

```kotlin
import com.oursprivacy.core.JsonBoolean
import com.oursprivacy.core.JsonNull
import com.oursprivacy.core.JsonNumber
import com.oursprivacy.core.JsonValue

val additionalProperties: Map<String, JsonValue> = client.track().event(params)._additionalProperties()
val secretPropertyValue: JsonValue = additionalProperties.get("secretProperty")

val result = when (secretPropertyValue) {
    is JsonNull -> "It's null!"
    is JsonBoolean -> "It's a boolean!"
    is JsonNumber -> "It's a number!"
    // Other types include `JsonMissing`, `JsonString`, `JsonArray`, and `JsonObject`
    else -> "It's something else!"
}
```

To access a property's raw JSON value, which may be undocumented, call its `_` prefixed method:

```kotlin
import com.oursprivacy.core.JsonField

val token: JsonField<String> = client.track().event(params)._token()

if (token.isMissing()) {
  // The property is absent from the JSON response
} else if (token.isNull()) {
  // The property was set to literal null
} else {
  // Check if value was provided as a string
  // Other methods include `asNumber()`, `asBoolean()`, etc.
  val jsonString: String? = token.asString();

  // Try to deserialize into a custom type
  val myObject: MyClass = token.asUnknown()!!.convert(MyClass::class.java)
}
```

### Response validation

In rare cases, the API may return a response that doesn't match the expected type. For example, the SDK may expect a property to contain a `String`, but the API could return something else.

By default, the SDK will not throw an exception in this case. It will throw [`OursPrivacyInvalidDataException`](ours-privacy-kotlin-core/src/main/kotlin/com/oursprivacy/errors/OursPrivacyInvalidDataException.kt) only if you directly access the property.

Validating the response is _not_ forwards compatible with new types from the API for existing fields.

If you would still prefer to check that the response is completely well-typed upfront, then either call `validate()`:

```kotlin
import com.oursprivacy.models.track.TrackEventResponse

val response: TrackEventResponse = client.track().event(params).validate()
```

Or configure the method call to validate the response using the `responseValidation` method:

```kotlin
import com.oursprivacy.models.track.TrackEventResponse

val response: TrackEventResponse = client.track().event(
  params, RequestOptions.builder().responseValidation(true).build()
)
```

Or configure the default for all method calls at the client level:

```kotlin
import com.oursprivacy.client.OursPrivacyClient
import com.oursprivacy.client.okhttp.OursPrivacyOkHttpClient

val client: OursPrivacyClient = OursPrivacyOkHttpClient.builder()
    .fromEnv()
    .responseValidation(true)
    .build()
```

## FAQ

### Why don't you use plain `enum` classes?

Kotlin `enum` classes are not trivially forwards compatible. Using them in the SDK could cause runtime exceptions if the API is updated to respond with a new enum value.

### Why do you represent fields using `JsonField<T>` instead of just plain `T`?

Using `JsonField<T>` enables a few features:

- Allowing usage of [undocumented API functionality](#undocumented-api-functionality)
- Lazily [validating the API response against the expected shape](#response-validation)
- Representing absent vs explicitly null values

### Why don't you use [`data` classes](https://kotlinlang.org/docs/data-classes.html)?

It is not [backwards compatible to add new fields to a data class](https://kotlinlang.org/docs/api-guidelines-backward-compatibility.html#avoid-using-data-classes-in-your-api) and we don't want to introduce a breaking change every time we add a field to a class.

### Why don't you use checked exceptions?

Checked exceptions are widely considered a mistake in the Java programming language. In fact, they were omitted from Kotlin for this reason.

Checked exceptions:

- Are verbose to handle
- Encourage error handling at the wrong level of abstraction, where nothing can be done about the error
- Are tedious to propagate due to the [function coloring problem](https://journal.stuffwithstuff.com/2015/02/01/what-color-is-your-function)
- Don't play well with lambdas (also due to the function coloring problem)

## Semantic versioning

This package generally follows [SemVer](https://semver.org/spec/v2.0.0.html) conventions, though certain backwards-incompatible changes may be released as minor versions:

1. Changes to library internals which are technically public but not intended or documented for external use. _(Please open a GitHub issue to let us know if you are relying on such internals.)_
2. Changes that we do not expect to impact the vast majority of users in practice.

We take backwards-compatibility seriously and work hard to ensure you can rely on a smooth upgrade experience.

We are keen for your feedback; please open an [issue](https://www.github.com/with-ours/ingest-sdk-kotlin/issues) with questions, bugs, or suggestions.

## Building from source

Use JDK 21 to run the checked-in Gradle wrapper. The SDK targets Java 8 and Kotlin 2.2.

Run `./scripts/lint`, `./scripts/build`, and `./scripts/test`. To also verify the
documentation, local Maven artifacts, and Kotlin 2.2 / Java 8 consumers, install a
JDK 8 alongside JDK 21 and run:

```sh
./gradlew publishAllPublicationsToLocalFileSystemRepository :dokkaGenerate -PpublishLocal
./gradlew -p compatibility check
```

These commands publish only to `build/local-maven-repo` and require no signing or
Maven Central credentials. The consumer checks resolve the published SDK artifacts,
compile with Kotlin 2.2.0 and Java 8 API restrictions, and execute on Java 8.
