// File generated from our OpenAPI spec by Stainless.

package com.oursprivacy.models.batch

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.oursprivacy.core.BaseDeserializer
import com.oursprivacy.core.BaseSerializer
import com.oursprivacy.core.ExcludeMissing
import com.oursprivacy.core.JsonField
import com.oursprivacy.core.JsonMissing
import com.oursprivacy.core.JsonValue
import com.oursprivacy.core.Params
import com.oursprivacy.core.allMaxBy
import com.oursprivacy.core.checkKnown
import com.oursprivacy.core.checkRequired
import com.oursprivacy.core.getOrThrow
import com.oursprivacy.core.http.Headers
import com.oursprivacy.core.http.QueryParams
import com.oursprivacy.core.toImmutable
import com.oursprivacy.errors.OursPrivacyInvalidDataException
import java.util.Collections
import java.util.Objects

/**
 * Send multiple `/track`-shaped events in a single request. This endpoint is intended for replay,
 * backfill, and asynchronous bulk delivery. The top-level token is authorized once for the full
 * batch. Each batch row must include `distinctId`, and mixed validation or queue outcomes are
 * reported per row.
 */
class BatchCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The token for your Source. You can find this in the dashboard. Leading and trailing
     * whitespace is removed before validation.
     *
     * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun token(): String = body.token()

    /**
     * A list of `/track`-shaped events to validate and enqueue together.
     *
     * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun events(): List<Event> = body.events()

    /**
     * Returns the raw JSON value of [token].
     *
     * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _token(): JsonField<String> = body._token()

    /**
     * Returns the raw JSON value of [events].
     *
     * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _events(): JsonField<List<Event>> = body._events()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BatchCreateParams].
         *
         * The following fields are required:
         * ```kotlin
         * .token()
         * .events()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [BatchCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(batchCreateParams: BatchCreateParams) = apply {
            body = batchCreateParams.body.toBuilder()
            additionalHeaders = batchCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = batchCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [token]
         * - [events]
         */
        fun body(body: Body) = apply {
            this.body = body.toBuilder()
        }

        /**
         * The token for your Source. You can find this in the dashboard. Leading and trailing
         * whitespace is removed before validation.
         */
        fun token(token: String) = apply {
            body.token(token)
        }

        /**
         * Sets [Builder.token] to an arbitrary JSON value.
         *
         * You should usually call [Builder.token] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun token(token: JsonField<String>) = apply {
            body.token(token)
        }

        /** A list of `/track`-shaped events to validate and enqueue together. */
        fun events(events: List<Event>) = apply {
            body.events(events)
        }

        /**
         * Sets [Builder.events] to an arbitrary JSON value.
         *
         * You should usually call [Builder.events] with a well-typed `List<Event>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun events(events: JsonField<List<Event>>) = apply {
            body.events(events)
        }

        /**
         * Adds a single [Event] to [events].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEvent(event: Event) = apply {
            body.addEvent(event)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(
                key,
                value,
            )
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            body.removeAdditionalProperty(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply {
            additionalHeaders.remove(name)
        }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply {
            additionalQueryParams.remove(key)
        }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [BatchCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .token()
         * .events()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BatchCreateParams =
            BatchCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val token: JsonField<String>,
        private val events: JsonField<List<Event>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("token") @ExcludeMissing token: JsonField<String> = JsonMissing.of(),
            @JsonProperty("events")
            @ExcludeMissing
            events: JsonField<List<Event>> = JsonMissing.of(),
        ) : this(
            token,
            events,
            mutableMapOf(),
        )

        /**
         * The token for your Source. You can find this in the dashboard. Leading and trailing
         * whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun token(): String = token.getRequired("token")

        /**
         * A list of `/track`-shaped events to validate and enqueue together.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun events(): List<Event> = events.getRequired("events")

        /**
         * Returns the raw JSON value of [token].
         *
         * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<String> = token

        /**
         * Returns the raw JSON value of [events].
         *
         * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("events") @ExcludeMissing fun _events(): JsonField<List<Event>> = events

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```kotlin
             * .token()
             * .events()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var token: JsonField<String>? = null
            private var events: JsonField<MutableList<Event>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(body: Body) = apply {
                token = body.token
                events = body.events.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The token for your Source. You can find this in the dashboard. Leading and trailing
             * whitespace is removed before validation.
             */
            fun token(token: String) = token(JsonField.of(token))

            /**
             * Sets [Builder.token] to an arbitrary JSON value.
             *
             * You should usually call [Builder.token] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun token(token: JsonField<String>) = apply {
                this.token = token
            }

            /** A list of `/track`-shaped events to validate and enqueue together. */
            fun events(events: List<Event>) = events(JsonField.of(events))

            /**
             * Sets [Builder.events] to an arbitrary JSON value.
             *
             * You should usually call [Builder.events] with a well-typed `List<Event>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun events(events: JsonField<List<Event>>) = apply {
                this.events = events.map { it.toMutableList() }
            }

            /**
             * Adds a single [Event] to [events].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvent(event: Event) = apply {
                events =
                    (events ?: JsonField.of(mutableListOf())).also {
                        checkKnown("events", it).add(event)
                    }
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply {
                additionalProperties.remove(key)
            }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .token()
             * .events()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired(
                        "token",
                        token,
                    ),
                    checkRequired(
                            "events",
                            events,
                        )
                        .map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OursPrivacyInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            token()
            events().forEach { it.validate() }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OursPrivacyInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (token.asKnown() == null) 0 else 1) +
                (events.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                token == other.token &&
                events == other.events &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(token, events, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{token=██, events=$events, additionalProperties=$additionalProperties}"
    }

    class Event
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val distinctId: JsonField<String>,
        private val event: JsonField<String>,
        private val defaultProperties: JsonField<DefaultProperties>,
        private val email: JsonField<String>,
        private val eventProperties: JsonField<EventProperties>,
        private val externalId: JsonField<String>,
        private val identityContext: JsonField<IdentityContext>,
        private val time: JsonField<Double>,
        private val userId: JsonField<String>,
        private val userProperties: JsonField<UserProperties>,
        private val visitorId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("distinctId")
            @ExcludeMissing
            distinctId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event") @ExcludeMissing event: JsonField<String> = JsonMissing.of(),
            @JsonProperty("defaultProperties")
            @ExcludeMissing
            defaultProperties: JsonField<DefaultProperties> = JsonMissing.of(),
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("eventProperties")
            @ExcludeMissing
            eventProperties: JsonField<EventProperties> = JsonMissing.of(),
            @JsonProperty("externalId")
            @ExcludeMissing
            externalId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("identityContext")
            @ExcludeMissing
            identityContext: JsonField<IdentityContext> = JsonMissing.of(),
            @JsonProperty("time") @ExcludeMissing time: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("userId") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("userProperties")
            @ExcludeMissing
            userProperties: JsonField<UserProperties> = JsonMissing.of(),
            @JsonProperty("visitorId")
            @ExcludeMissing
            visitorId: JsonField<String> = JsonMissing.of(),
        ) : this(
            distinctId,
            event,
            defaultProperties,
            email,
            eventProperties,
            externalId,
            identityContext,
            time,
            userId,
            userProperties,
            visitorId,
            mutableMapOf(),
        )

        /**
         * A unique identifier for this event used for deduplication. Highly recommended — if
         * omitted, Ours will generate one for you, but supplying your own gives you stronger
         * idempotency guarantees (e.g. a Stripe payment intent ID or your internal order ID).
         * Leading and trailing whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun distinctId(): String = distinctId.getRequired("distinctId")

        /**
         * The name of the event you're tracking. This must be whitelisted in the Ours dashboard.
         * Leading and trailing whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun event(): String = event.getRequired("event")

        /**
         * These properties are used throughout the Ours app to pass known values onto destinations
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun defaultProperties(): DefaultProperties? =
            defaultProperties.getNullable("defaultProperties")

        /**
         * The email address of a user. When visitorId is absent and externalId does not resolve a
         * visitor, we search your account for a visitor with this email. If no match is found, we
         * try userProperties.phone_number before creating a new visitor. Leading and trailing
         * whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun email(): String? = email.getNullable("email")

        /**
         * Any additional event properties you want to pass along. Use at most 200 nonempty property
         * keys and five object levels. Array contents do not count toward the object-depth limit.
         * Empty keys are removed recursively, arrays are truncated to 250 entries, and top-level
         * numbers outside the safe integer range become strings. After normalization, the
         * serialized JSON must be shorter than 1,048,576 UTF-16 code units.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun eventProperties(): EventProperties? = eventProperties.getNullable("eventProperties")

        /**
         * Your system's unique identifier for this user. When visitorId is absent, we search your
         * account for an existing visitor with this externalId. If no match is found, we try email
         * and then userProperties.phone_number before creating a new visitor. If you also have the
         * visitorId from cookies or local storage, send both — it removes the lookup round-trip.
         * Non-string input is converted to text before validation; clients should send a string.
         * Leading and trailing whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun externalId(): String? = externalId.getNullable("externalId")

        /**
         * Deprecated and ignored. Accepted so existing clients keep working.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @Deprecated("deprecated")
        fun identityContext(): IdentityContext? = identityContext.getNullable("identityContext")

        /**
         * The time at which the event occurred in milliseconds since UTC epoch. Times older than
         * one year are recorded as exactly one year ago, and future times as now.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun time(): Double? = time.getNullable("time")

        /**
         * The Ours Visitor ID stored in local storage and cookies on your web properties. When
         * present, this is used directly — no lookup by externalId, email, or phone is performed.
         * If you have both a visitorId and an externalId, send both so the event is attached to the
         * right visitor without any lookup overhead. visitorId takes precedence over the deprecated
         * userId alias. Leading and trailing whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        @Deprecated("deprecated") fun userId(): String? = userId.getNullable("userId")

        /**
         * Properties to set on the visitor. (optional) You can also update these properties via the
         * identify endpoint.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun userProperties(): UserProperties? = userProperties.getNullable("userProperties")

        /**
         * The Ours Visitor ID stored in local storage and cookies on your web properties. When
         * present, this is used directly — no lookup by externalId, email, or phone is performed.
         * If you have both a visitorId and an externalId, send both so the event is attached to the
         * right visitor without any lookup overhead. visitorId takes precedence over the deprecated
         * userId alias. Leading and trailing whitespace is removed before validation.
         *
         * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun visitorId(): String? = visitorId.getNullable("visitorId")

        /**
         * Returns the raw JSON value of [distinctId].
         *
         * Unlike [distinctId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("distinctId")
        @ExcludeMissing
        fun _distinctId(): JsonField<String> = distinctId

        /**
         * Returns the raw JSON value of [event].
         *
         * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<String> = event

        /**
         * Returns the raw JSON value of [defaultProperties].
         *
         * Unlike [defaultProperties], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("defaultProperties")
        @ExcludeMissing
        fun _defaultProperties(): JsonField<DefaultProperties> = defaultProperties

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [eventProperties].
         *
         * Unlike [eventProperties], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("eventProperties")
        @ExcludeMissing
        fun _eventProperties(): JsonField<EventProperties> = eventProperties

        /**
         * Returns the raw JSON value of [externalId].
         *
         * Unlike [externalId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("externalId")
        @ExcludeMissing
        fun _externalId(): JsonField<String> = externalId

        /**
         * Returns the raw JSON value of [identityContext].
         *
         * Unlike [identityContext], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @Deprecated("deprecated")
        @JsonProperty("identityContext")
        @ExcludeMissing
        fun _identityContext(): JsonField<IdentityContext> = identityContext

        /**
         * Returns the raw JSON value of [time].
         *
         * Unlike [time], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("time") @ExcludeMissing fun _time(): JsonField<Double> = time

        /**
         * Returns the raw JSON value of [userId].
         *
         * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @Deprecated("deprecated")
        @JsonProperty("userId")
        @ExcludeMissing
        fun _userId(): JsonField<String> = userId

        /**
         * Returns the raw JSON value of [userProperties].
         *
         * Unlike [userProperties], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("userProperties")
        @ExcludeMissing
        fun _userProperties(): JsonField<UserProperties> = userProperties

        /**
         * Returns the raw JSON value of [visitorId].
         *
         * Unlike [visitorId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("visitorId") @ExcludeMissing fun _visitorId(): JsonField<String> = visitorId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Event].
             *
             * The following fields are required:
             * ```kotlin
             * .distinctId()
             * .event()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Event]. */
        class Builder internal constructor() {

            private var distinctId: JsonField<String>? = null
            private var event: JsonField<String>? = null
            private var defaultProperties: JsonField<DefaultProperties> = JsonMissing.of()
            private var email: JsonField<String> = JsonMissing.of()
            private var eventProperties: JsonField<EventProperties> = JsonMissing.of()
            private var externalId: JsonField<String> = JsonMissing.of()
            private var identityContext: JsonField<IdentityContext> = JsonMissing.of()
            private var time: JsonField<Double> = JsonMissing.of()
            private var userId: JsonField<String> = JsonMissing.of()
            private var userProperties: JsonField<UserProperties> = JsonMissing.of()
            private var visitorId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(event: Event) = apply {
                distinctId = event.distinctId
                this.event = event.event
                defaultProperties = event.defaultProperties
                email = event.email
                eventProperties = event.eventProperties
                externalId = event.externalId
                identityContext = event.identityContext
                time = event.time
                userId = event.userId
                userProperties = event.userProperties
                visitorId = event.visitorId
                additionalProperties = event.additionalProperties.toMutableMap()
            }

            /**
             * A unique identifier for this event used for deduplication. Highly recommended — if
             * omitted, Ours will generate one for you, but supplying your own gives you stronger
             * idempotency guarantees (e.g. a Stripe payment intent ID or your internal order ID).
             * Leading and trailing whitespace is removed before validation.
             */
            fun distinctId(distinctId: String) = distinctId(JsonField.of(distinctId))

            /**
             * Sets [Builder.distinctId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.distinctId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun distinctId(distinctId: JsonField<String>) = apply {
                this.distinctId = distinctId
            }

            /**
             * The name of the event you're tracking. This must be whitelisted in the Ours
             * dashboard. Leading and trailing whitespace is removed before validation.
             */
            fun event(event: String) = event(JsonField.of(event))

            /**
             * Sets [Builder.event] to an arbitrary JSON value.
             *
             * You should usually call [Builder.event] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun event(event: JsonField<String>) = apply {
                this.event = event
            }

            /**
             * These properties are used throughout the Ours app to pass known values onto
             * destinations
             */
            fun defaultProperties(defaultProperties: DefaultProperties?) =
                defaultProperties(JsonField.ofNullable(defaultProperties))

            /**
             * Sets [Builder.defaultProperties] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultProperties] with a well-typed
             * [DefaultProperties] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun defaultProperties(defaultProperties: JsonField<DefaultProperties>) = apply {
                this.defaultProperties = defaultProperties
            }

            /**
             * The email address of a user. When visitorId is absent and externalId does not resolve
             * a visitor, we search your account for a visitor with this email. If no match is
             * found, we try userProperties.phone_number before creating a new visitor. Leading and
             * trailing whitespace is removed before validation.
             */
            fun email(email: String?) = email(JsonField.ofNullable(email))

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun email(email: JsonField<String>) = apply {
                this.email = email
            }

            /**
             * Any additional event properties you want to pass along. Use at most 200 nonempty
             * property keys and five object levels. Array contents do not count toward the
             * object-depth limit. Empty keys are removed recursively, arrays are truncated to 250
             * entries, and top-level numbers outside the safe integer range become strings. After
             * normalization, the serialized JSON must be shorter than 1,048,576 UTF-16 code units.
             */
            fun eventProperties(eventProperties: EventProperties?) =
                eventProperties(JsonField.ofNullable(eventProperties))

            /**
             * Sets [Builder.eventProperties] to an arbitrary JSON value.
             *
             * You should usually call [Builder.eventProperties] with a well-typed [EventProperties]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun eventProperties(eventProperties: JsonField<EventProperties>) = apply {
                this.eventProperties = eventProperties
            }

            /**
             * Your system's unique identifier for this user. When visitorId is absent, we search
             * your account for an existing visitor with this externalId. If no match is found, we
             * try email and then userProperties.phone_number before creating a new visitor. If you
             * also have the visitorId from cookies or local storage, send both — it removes the
             * lookup round-trip. Non-string input is converted to text before validation; clients
             * should send a string. Leading and trailing whitespace is removed before validation.
             */
            fun externalId(externalId: String?) = externalId(JsonField.ofNullable(externalId))

            /**
             * Sets [Builder.externalId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.externalId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun externalId(externalId: JsonField<String>) = apply {
                this.externalId = externalId
            }

            /** Deprecated and ignored. Accepted so existing clients keep working. */
            @Deprecated("deprecated")
            fun identityContext(identityContext: IdentityContext?) =
                identityContext(JsonField.ofNullable(identityContext))

            /**
             * Sets [Builder.identityContext] to an arbitrary JSON value.
             *
             * You should usually call [Builder.identityContext] with a well-typed [IdentityContext]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            @Deprecated("deprecated")
            fun identityContext(identityContext: JsonField<IdentityContext>) = apply {
                this.identityContext = identityContext
            }

            /**
             * The time at which the event occurred in milliseconds since UTC epoch. Times older
             * than one year are recorded as exactly one year ago, and future times as now.
             */
            fun time(time: Double?) = time(JsonField.ofNullable(time))

            /**
             * Alias for [Builder.time].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun time(time: Double) = time(time as Double?)

            /**
             * Sets [Builder.time] to an arbitrary JSON value.
             *
             * You should usually call [Builder.time] with a well-typed [Double] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun time(time: JsonField<Double>) = apply {
                this.time = time
            }

            /**
             * The Ours Visitor ID stored in local storage and cookies on your web properties. When
             * present, this is used directly — no lookup by externalId, email, or phone is
             * performed. If you have both a visitorId and an externalId, send both so the event is
             * attached to the right visitor without any lookup overhead. visitorId takes precedence
             * over the deprecated userId alias. Leading and trailing whitespace is removed before
             * validation.
             */
            @Deprecated("deprecated")
            fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

            /**
             * Sets [Builder.userId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            @Deprecated("deprecated")
            fun userId(userId: JsonField<String>) = apply {
                this.userId = userId
            }

            /**
             * Properties to set on the visitor. (optional) You can also update these properties via
             * the identify endpoint.
             */
            fun userProperties(userProperties: UserProperties?) =
                userProperties(JsonField.ofNullable(userProperties))

            /**
             * Sets [Builder.userProperties] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userProperties] with a well-typed [UserProperties]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun userProperties(userProperties: JsonField<UserProperties>) = apply {
                this.userProperties = userProperties
            }

            /**
             * The Ours Visitor ID stored in local storage and cookies on your web properties. When
             * present, this is used directly — no lookup by externalId, email, or phone is
             * performed. If you have both a visitorId and an externalId, send both so the event is
             * attached to the right visitor without any lookup overhead. visitorId takes precedence
             * over the deprecated userId alias. Leading and trailing whitespace is removed before
             * validation.
             */
            fun visitorId(visitorId: String?) = visitorId(JsonField.ofNullable(visitorId))

            /**
             * Sets [Builder.visitorId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.visitorId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun visitorId(visitorId: JsonField<String>) = apply {
                this.visitorId = visitorId
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply {
                additionalProperties.remove(key)
            }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Event].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .distinctId()
             * .event()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Event =
                Event(
                    checkRequired(
                        "distinctId",
                        distinctId,
                    ),
                    checkRequired(
                        "event",
                        event,
                    ),
                    defaultProperties,
                    email,
                    eventProperties,
                    externalId,
                    identityContext,
                    time,
                    userId,
                    userProperties,
                    visitorId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws OursPrivacyInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Event = apply {
            if (validated) {
                return@apply
            }

            distinctId()
            event()
            defaultProperties()?.validate()
            email()
            eventProperties()?.validate()
            externalId()
            identityContext()?.validate()
            time()
            userId()
            userProperties()?.validate()
            visitorId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: OursPrivacyInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (distinctId.asKnown() == null) 0 else 1) +
                (if (event.asKnown() == null) 0 else 1) +
                (defaultProperties.asKnown()?.validity() ?: 0) +
                (if (email.asKnown() == null) 0 else 1) +
                (eventProperties.asKnown()?.validity() ?: 0) +
                (if (externalId.asKnown() == null) 0 else 1) +
                (identityContext.asKnown()?.validity() ?: 0) +
                (if (time.asKnown() == null) 0 else 1) +
                (if (userId.asKnown() == null) 0 else 1) +
                (userProperties.asKnown()?.validity() ?: 0) +
                (if (visitorId.asKnown() == null) 0 else 1)

        /**
         * These properties are used throughout the Ours app to pass known values onto destinations
         */
        class DefaultProperties
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val _efTransactionId: JsonField<String>,
            private val activeDuration: JsonField<Double>,
            private val adId: JsonField<String>,
            private val adTouchAdId: JsonField<String>,
            private val adTouchAdsetId: JsonField<String>,
            private val adTouchCampaignId: JsonField<String>,
            private val adTouchPlatform: JsonField<String>,
            private val adTouchSource: JsonField<String>,
            private val adct: JsonField<String>,
            private val admitadUid: JsonField<String>,
            private val adsetId: JsonField<String>,
            private val affiliatlyV3: JsonField<String>,
            private val alart: JsonField<String>,
            private val aleid: JsonField<String>,
            private val axwrt: JsonField<String>,
            private val basisCid: JsonField<String>,
            private val beeswaxAuctionId: JsonField<String>,
            private val browserLanguage: JsonField<String>,
            private val browserName: JsonField<String>,
            private val browserVersion: JsonField<String>,
            private val campaignId: JsonField<String>,
            private val clickid: JsonField<String>,
            private val clid: JsonField<String>,
            private val cpuArchitecture: JsonField<String>,
            private val currentUrl: JsonField<String>,
            private val dclid: JsonField<String>,
            private val deviceModel: JsonField<String>,
            private val deviceType: JsonField<String>,
            private val deviceVendor: JsonField<String>,
            private val duration: JsonField<Double>,
            private val encoding: JsonField<String>,
            private val engineName: JsonField<String>,
            private val engineVersion: JsonField<String>,
            private val epik: JsonField<String>,
            private val fbc: JsonField<String>,
            private val fbclid: JsonField<String>,
            private val fbp: JsonField<String>,
            private val fv: JsonField<Boolean>,
            private val gadCampaignid: JsonField<String>,
            private val gadSource: JsonField<String>,
            private val gbraid: JsonField<String>,
            private val gcRefId: JsonField<String>,
            private val gclid: JsonField<String>,
            private val graid: JsonField<String>,
            private val grclid: JsonField<String>,
            private val host: JsonField<String>,
            private val iframe: JsonField<Boolean>,
            private val imRef: JsonField<String>,
            private val ip: JsonField<String>,
            private val irclickid: JsonField<String>,
            private val isBot: JsonField<IsBot>,
            private val katalysOfferId: JsonField<String>,
            private val katalysPublisherId: JsonField<String>,
            private val katalysTransactionId: JsonField<String>,
            private val liFatId: JsonField<String>,
            private val msclkid: JsonField<String>,
            private val ndclid: JsonField<String>,
            private val newS: JsonField<Boolean>,
            private val obClickId: JsonField<String>,
            private val oppref: JsonField<String>,
            private val osName: JsonField<String>,
            private val osVersion: JsonField<String>,
            private val oursAd: JsonField<String>,
            private val pageHash: JsonField<Double>,
            private val pathname: JsonField<String>,
            private val qclid: JsonField<String>,
            private val rdtCid: JsonField<String>,
            private val receivedAt: JsonField<String>,
            private val referrer: JsonField<String>,
            private val referringDomain: JsonField<String>,
            private val renshuUid: JsonField<String>,
            private val sacid: JsonField<String>,
            private val sccid: JsonField<String>,
            private val screenHeight: JsonField<Double>,
            private val screenWidth: JsonField<Double>,
            private val sessionCount: JsonField<Double>,
            private val sid: JsonField<String>,
            private val sr: JsonField<String>,
            private val title: JsonField<String>,
            private val ttclid: JsonField<String>,
            private val ttdImpressionId: JsonField<String>,
            private val twclid: JsonField<String>,
            private val uafvl: JsonField<String>,
            private val userAgent: JsonField<String>,
            private val utmCampaign: JsonField<String>,
            private val utmContent: JsonField<String>,
            private val utmId: JsonField<String>,
            private val utmMedium: JsonField<String>,
            private val utmName: JsonField<String>,
            private val utmSource: JsonField<String>,
            private val utmTerm: JsonField<String>,
            private val version: JsonField<String>,
            private val viantClickId: JsonField<String>,
            private val viantImpressionId: JsonField<String>,
            private val wbraid: JsonField<String>,
            private val webview: JsonField<Boolean>,
            private val ylpcid: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("_ef_transaction_id")
                @ExcludeMissing
                _efTransactionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("activeDuration")
                @ExcludeMissing
                activeDuration: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("ad_id") @ExcludeMissing adId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_touch_ad_id")
                @ExcludeMissing
                adTouchAdId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_touch_adset_id")
                @ExcludeMissing
                adTouchAdsetId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_touch_campaign_id")
                @ExcludeMissing
                adTouchCampaignId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_touch_platform")
                @ExcludeMissing
                adTouchPlatform: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_touch_source")
                @ExcludeMissing
                adTouchSource: JsonField<String> = JsonMissing.of(),
                @JsonProperty("adct") @ExcludeMissing adct: JsonField<String> = JsonMissing.of(),
                @JsonProperty("admitad_uid")
                @ExcludeMissing
                admitadUid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("adset_id")
                @ExcludeMissing
                adsetId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("affiliatly_v3")
                @ExcludeMissing
                affiliatlyV3: JsonField<String> = JsonMissing.of(),
                @JsonProperty("alart") @ExcludeMissing alart: JsonField<String> = JsonMissing.of(),
                @JsonProperty("aleid") @ExcludeMissing aleid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("axwrt") @ExcludeMissing axwrt: JsonField<String> = JsonMissing.of(),
                @JsonProperty("basis_cid")
                @ExcludeMissing
                basisCid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("beeswax_auction_id")
                @ExcludeMissing
                beeswaxAuctionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("browser_language")
                @ExcludeMissing
                browserLanguage: JsonField<String> = JsonMissing.of(),
                @JsonProperty("browser_name")
                @ExcludeMissing
                browserName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("browser_version")
                @ExcludeMissing
                browserVersion: JsonField<String> = JsonMissing.of(),
                @JsonProperty("campaign_id")
                @ExcludeMissing
                campaignId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("clickid")
                @ExcludeMissing
                clickid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("clid") @ExcludeMissing clid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("cpu_architecture")
                @ExcludeMissing
                cpuArchitecture: JsonField<String> = JsonMissing.of(),
                @JsonProperty("current_url")
                @ExcludeMissing
                currentUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("dclid") @ExcludeMissing dclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("device_model")
                @ExcludeMissing
                deviceModel: JsonField<String> = JsonMissing.of(),
                @JsonProperty("device_type")
                @ExcludeMissing
                deviceType: JsonField<String> = JsonMissing.of(),
                @JsonProperty("device_vendor")
                @ExcludeMissing
                deviceVendor: JsonField<String> = JsonMissing.of(),
                @JsonProperty("duration")
                @ExcludeMissing
                duration: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("encoding")
                @ExcludeMissing
                encoding: JsonField<String> = JsonMissing.of(),
                @JsonProperty("engine_name")
                @ExcludeMissing
                engineName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("engine_version")
                @ExcludeMissing
                engineVersion: JsonField<String> = JsonMissing.of(),
                @JsonProperty("epik") @ExcludeMissing epik: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbc") @ExcludeMissing fbc: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbclid")
                @ExcludeMissing
                fbclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbp") @ExcludeMissing fbp: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fv") @ExcludeMissing fv: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("gad_campaignid")
                @ExcludeMissing
                gadCampaignid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gad_source")
                @ExcludeMissing
                gadSource: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gbraid")
                @ExcludeMissing
                gbraid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gc_ref_id")
                @ExcludeMissing
                gcRefId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gclid") @ExcludeMissing gclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("graid") @ExcludeMissing graid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("grclid")
                @ExcludeMissing
                grclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("host") @ExcludeMissing host: JsonField<String> = JsonMissing.of(),
                @JsonProperty("iframe")
                @ExcludeMissing
                iframe: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("im_ref") @ExcludeMissing imRef: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ip") @ExcludeMissing ip: JsonField<String> = JsonMissing.of(),
                @JsonProperty("irclickid")
                @ExcludeMissing
                irclickid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("is_bot") @ExcludeMissing isBot: JsonField<IsBot> = JsonMissing.of(),
                @JsonProperty("katalys_offer_id")
                @ExcludeMissing
                katalysOfferId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("katalys_publisher_id")
                @ExcludeMissing
                katalysPublisherId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("katalys_transaction_id")
                @ExcludeMissing
                katalysTransactionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("li_fat_id")
                @ExcludeMissing
                liFatId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("msclkid")
                @ExcludeMissing
                msclkid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ndclid")
                @ExcludeMissing
                ndclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("new_s") @ExcludeMissing newS: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("ob_click_id")
                @ExcludeMissing
                obClickId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("oppref")
                @ExcludeMissing
                oppref: JsonField<String> = JsonMissing.of(),
                @JsonProperty("os_name")
                @ExcludeMissing
                osName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("os_version")
                @ExcludeMissing
                osVersion: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ours_ad")
                @ExcludeMissing
                oursAd: JsonField<String> = JsonMissing.of(),
                @JsonProperty("page_hash")
                @ExcludeMissing
                pageHash: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("pathname")
                @ExcludeMissing
                pathname: JsonField<String> = JsonMissing.of(),
                @JsonProperty("qclid") @ExcludeMissing qclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("rdt_cid")
                @ExcludeMissing
                rdtCid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("received_at")
                @ExcludeMissing
                receivedAt: JsonField<String> = JsonMissing.of(),
                @JsonProperty("referrer")
                @ExcludeMissing
                referrer: JsonField<String> = JsonMissing.of(),
                @JsonProperty("referring_domain")
                @ExcludeMissing
                referringDomain: JsonField<String> = JsonMissing.of(),
                @JsonProperty("renshu_uid")
                @ExcludeMissing
                renshuUid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sacid") @ExcludeMissing sacid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sccid") @ExcludeMissing sccid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("screen_height")
                @ExcludeMissing
                screenHeight: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("screen_width")
                @ExcludeMissing
                screenWidth: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("sessionCount")
                @ExcludeMissing
                sessionCount: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("sid") @ExcludeMissing sid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sr") @ExcludeMissing sr: JsonField<String> = JsonMissing.of(),
                @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ttclid")
                @ExcludeMissing
                ttclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ttd_impression_id")
                @ExcludeMissing
                ttdImpressionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("twclid")
                @ExcludeMissing
                twclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("uafvl") @ExcludeMissing uafvl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("user_agent")
                @ExcludeMissing
                userAgent: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_campaign")
                @ExcludeMissing
                utmCampaign: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_content")
                @ExcludeMissing
                utmContent: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_id") @ExcludeMissing utmId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_medium")
                @ExcludeMissing
                utmMedium: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_name")
                @ExcludeMissing
                utmName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_source")
                @ExcludeMissing
                utmSource: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_term")
                @ExcludeMissing
                utmTerm: JsonField<String> = JsonMissing.of(),
                @JsonProperty("version")
                @ExcludeMissing
                version: JsonField<String> = JsonMissing.of(),
                @JsonProperty("viant_click_id")
                @ExcludeMissing
                viantClickId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("viant_impression_id")
                @ExcludeMissing
                viantImpressionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("wbraid")
                @ExcludeMissing
                wbraid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("webview")
                @ExcludeMissing
                webview: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("ylpcid")
                @ExcludeMissing
                ylpcid: JsonField<String> = JsonMissing.of(),
            ) : this(
                _efTransactionId,
                activeDuration,
                adId,
                adTouchAdId,
                adTouchAdsetId,
                adTouchCampaignId,
                adTouchPlatform,
                adTouchSource,
                adct,
                admitadUid,
                adsetId,
                affiliatlyV3,
                alart,
                aleid,
                axwrt,
                basisCid,
                beeswaxAuctionId,
                browserLanguage,
                browserName,
                browserVersion,
                campaignId,
                clickid,
                clid,
                cpuArchitecture,
                currentUrl,
                dclid,
                deviceModel,
                deviceType,
                deviceVendor,
                duration,
                encoding,
                engineName,
                engineVersion,
                epik,
                fbc,
                fbclid,
                fbp,
                fv,
                gadCampaignid,
                gadSource,
                gbraid,
                gcRefId,
                gclid,
                graid,
                grclid,
                host,
                iframe,
                imRef,
                ip,
                irclickid,
                isBot,
                katalysOfferId,
                katalysPublisherId,
                katalysTransactionId,
                liFatId,
                msclkid,
                ndclid,
                newS,
                obClickId,
                oppref,
                osName,
                osVersion,
                oursAd,
                pageHash,
                pathname,
                qclid,
                rdtCid,
                receivedAt,
                referrer,
                referringDomain,
                renshuUid,
                sacid,
                sccid,
                screenHeight,
                screenWidth,
                sessionCount,
                sid,
                sr,
                title,
                ttclid,
                ttdImpressionId,
                twclid,
                uafvl,
                userAgent,
                utmCampaign,
                utmContent,
                utmId,
                utmMedium,
                utmName,
                utmSource,
                utmTerm,
                version,
                viantClickId,
                viantImpressionId,
                wbraid,
                webview,
                ylpcid,
                mutableMapOf(),
            )

            /**
             * The Everflow affiliate Click (Transaction) ID, captured from the `_ef_transaction_id`
             * URL parameter. Ex: ef_click_abc123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun _efTransactionId(): String? = _efTransactionId.getNullable("_ef_transaction_id")

            /**
             * The total time in milliseconds this tab has been visible since the page loaded
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun activeDuration(): Double? = activeDuration.getNullable("activeDuration")

            /**
             * The ad id detected in the session. This is set by the web sdk automatically. Leading
             * and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adId(): String? = adId.getNullable("ad_id")

            /**
             * The platform ad id resolved by the Ours server for this event. Ex: 120212 Non-string
             * input is converted to text before validation; clients should send a string. Leading
             * and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adTouchAdId(): String? = adTouchAdId.getNullable("ad_touch_ad_id")

            /**
             * The platform ad set or ad group id resolved by the Ours server for this event. Ex:
             * 120211 Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adTouchAdsetId(): String? = adTouchAdsetId.getNullable("ad_touch_adset_id")

            /**
             * The platform campaign id resolved by the Ours server for this event. Ex: 120210
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adTouchCampaignId(): String? = adTouchCampaignId.getNullable("ad_touch_campaign_id")

            /**
             * The ad platform resolved by the Ours server from the ad tag, ad ids, and click ids on
             * this event. Ex: meta, google Non-string input is converted to text before validation;
             * clients should send a string. Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adTouchPlatform(): String? = adTouchPlatform.getNullable("ad_touch_platform")

            /**
             * Which signal the Ours server used to resolve the ad touch: ours_ad, url_ids,
             * gad_campaignid, utm_id, or click_id. Non-string input is converted to text before
             * validation; clients should send a string. Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adTouchSource(): String? = adTouchSource.getNullable("ad_touch_source")

            /**
             * The AdRoll Click ID (adct) from the landing URL. Ex: adct123 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adct(): String? = adct.getNullable("adct")

            /**
             * The Admitad (Mitgo) affiliate Click ID. Ex: admitad_uid_abc123 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun admitadUid(): String? = admitadUid.getNullable("admitad_uid")

            /**
             * The adset id detected in the session. This is set by the web sdk automatically.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adsetId(): String? = adsetId.getNullable("adset_id")

            /**
             * The raw Affiliatly tracking cookie value (affiliatly_v3), set by the Affiliatly
             * script when a visitor lands from an affiliate link. Web-only. Ex:
             * id_hash=abc&id_user=123&aff_uid=45 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun affiliatlyV3(): String? = affiliatlyV3.getNullable("affiliatly_v3")

            /**
             * The AppLovin alart query parameter. Ex: alart123 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun alart(): String? = alart.getNullable("alart")

            /**
             * The AppLovin aleid query parameter. Ex: aleid123 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun aleid(): String? = aleid.getNullable("aleid")

            /**
             * The AppLovin pixel cookie value (_axwrt). Web-only. Leading and trailing whitespace
             * is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun axwrt(): String? = axwrt.getNullable("axwrt")

            /**
             * The Basis DSP Click ID. Ex: basis_cid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun basisCid(): String? = basisCid.getNullable("basis_cid")

            /**
             * The Beeswax (FreeWheel Buyer Cloud) auction ID, captured from the `{{AUCTION_ID}}`
             * macro on creative click URLs. Ex: bx-auc-abc123 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun beeswaxAuctionId(): String? = beeswaxAuctionId.getNullable("beeswax_auction_id")

            /**
             * The language of the browser, lowercased. Ex: en-us Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun browserLanguage(): String? = browserLanguage.getNullable("browser_language")

            /**
             * The name of the browser. Ex: Chrome Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun browserName(): String? = browserName.getNullable("browser_name")

            /**
             * The version of the browser. Ex: 114.0 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun browserVersion(): String? = browserVersion.getNullable("browser_version")

            /**
             * The campaign id detected in the session. This is set by the web sdk automatically.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun campaignId(): String? = campaignId.getNullable("campaign_id")

            /**
             * The Click ID. Ex: clickid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clickid(): String? = clickid.getNullable("clickid")

            /**
             * The Generic Click ID. Ex: clid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clid(): String? = clid.getNullable("clid")

            /**
             * The architecture of the CPU. Ex: amd64 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun cpuArchitecture(): String? = cpuArchitecture.getNullable("cpu_architecture")

            /**
             * The full url (including query params) of the current page Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun currentUrl(): String? = currentUrl.getNullable("current_url")

            /**
             * The DoubleClick Click ID. Ex: dclid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun dclid(): String? = dclid.getNullable("dclid")

            /**
             * The model of the device. Ex: iPhone Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun deviceModel(): String? = deviceModel.getNullable("device_model")

            /**
             * The type of device the user is using. Ex: mobile Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun deviceType(): String? = deviceType.getNullable("device_type")

            /**
             * The vendor of the device. Ex: Apple Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun deviceVendor(): String? = deviceVendor.getNullable("device_vendor")

            /**
             * The time in milliseconds since the previous event on this page, or since the web SDK
             * loaded for the first event. Restarts when a hidden tab becomes visible again.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun duration(): Double? = duration.getNullable("duration")

            /**
             * The browser's encoding. Ex: UTF-8 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun encoding(): String? = encoding.getNullable("encoding")

            /**
             * The name of the browser engine. Ex: Blink Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun engineName(): String? = engineName.getNullable("engine_name")

            /**
             * The version of the browser engine. Ex: 114.0 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun engineVersion(): String? = engineVersion.getNullable("engine_version")

            /**
             * The Pinterest Click ID. Ex: epik456 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun epik(): String? = epik.getNullable("epik")

            /**
             * Facebook Click ID with prefix format for Conversions API tracking. Ex:
             * fb.1.1554763741205.AbCdEfGhIjKlMnOpQrStUvWxYz1234567890 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbc(): String? = fbc.getNullable("fbc")

            /**
             * Raw Facebook Click ID query parameter without prefix from ad clicks. Ex:
             * AbCdEfGhIjKlMnOpQrStUvWxYz1234567890 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbclid(): String? = fbclid.getNullable("fbclid")

            /**
             * Facebook Browser ID parameter for identifying browsers and attributing events. Ex:
             * fb.1.1554763741205.1098115397 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbp(): String? = fbp.getNullable("fbp")

            /**
             * Deprecated
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fv(): Boolean? = fv.getNullable("fv")

            /**
             * The Google Ads campaign id that Google auto-tagging appends to ad clicks. Ex:
             * 21780011223 Non-string input is converted to text before validation; clients should
             * send a string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gadCampaignid(): String? = gadCampaignid.getNullable("gad_campaignid")

            /**
             * The Google Ad Source. Ex: google Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gadSource(): String? = gadSource.getNullable("gad_source")

            /**
             * The Google Braid ID. Ex: gbraid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gbraid(): String? = gbraid.getNullable("gbraid")

            /**
             * The Growth Channel tracking ID, captured from the `gc_ref_id` URL parameter.
             * Advertisers add `?gc_ref_id={TRACKING_ID}` to their Growth Channel landing URLs. Sent
             * as `ref_id` on Growth Channel postbacks. Ex: gc_ref_abc123 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gcRefId(): String? = gcRefId.getNullable("gc_ref_id")

            /**
             * The Google Click ID. Ex: gclid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gclid(): String? = gclid.getNullable("gclid")

            /**
             * The Gravity attribution ID, captured from the `graid` URL parameter on the landing
             * page. Gravity resolves it to the campaign, publisher, and ad IDs server-side. Ex:
             * graid-abc123 Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun graid(): String? = graid.getNullable("graid")

            /**
             * The Gravity click ID, captured from the `grclid` URL parameter that Gravity
             * (trygravity.com) appends to ad click-through URLs on the landing page. Ex:
             * grclid-abc123 Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun grclid(): String? = grclid.getNullable("grclid")

            /**
             * The host of the current page. Ex: example.com Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun host(): String? = host.getNullable("host")

            /**
             * Whether the user is in an iframe. Ex: true
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun iframe(): Boolean? = iframe.getNullable("iframe")

            /**
             * The Impact Click ID reference. Ex: im_ref123 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun imRef(): String? = imRef.getNullable("im_ref")

            /**
             * The IP address of the user. Ex: 127.0.0.1 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ip(): String? = ip.getNullable("ip")

            /**
             * The Impact Click ID. Ex: irclickid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun irclickid(): String? = irclickid.getNullable("irclickid")

            /**
             * Any JSON value: string, number, boolean, array, object, or null.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isBot(): IsBot? = isBot.getNullable("is_bot")

            /**
             * The Katalys offer ID. The Web SDK stores the `offer_id` landing-page parameter under
             * this name only when the link also carries `publisher_id`. Ex: 1001 Leading and
             * trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysOfferId(): String? = katalysOfferId.getNullable("katalys_offer_id")

            /**
             * The Katalys publisher (affiliate) ID, captured from the `publisher_id` landing-page
             * parameter on Katalys links. Sent to Katalys as `aff_id`. Ex: 2002 Leading and
             * trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysPublisherId(): String? =
                katalysPublisherId.getNullable("katalys_publisher_id")

            /**
             * The Katalys click (transaction) ID. The Web SDK stores the `transaction_id`
             * landing-page parameter under this name only when the link also carries
             * `publisher_id`, so another network's `transaction_id` is not captured. Ex:
             * ka_tx_abc123 Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysTransactionId(): String? =
                katalysTransactionId.getNullable("katalys_transaction_id")

            /**
             * The LinkedIn Click ID. Ex: li_fat_id123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun liFatId(): String? = liFatId.getNullable("li_fat_id")

            /**
             * The Microsoft Click ID. Ex: msclkid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun msclkid(): String? = msclkid.getNullable("msclkid")

            /**
             * The NextDoor Click ID. Ex: ndclid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ndclid(): String? = ndclid.getNullable("ndclid")

            /**
             * Deprecated
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun newS(): Boolean? = newS.getNullable("new_s")

            /**
             * The Outbrain click ID, captured from the `ob_click_id` URL parameter (Outbrain
             * `{{ob_click_id}}` macro) on the landing page. Ex: ob_click_abc123 Leading and
             * trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun obClickId(): String? = obClickId.getNullable("ob_click_id")

            /**
             * The OpenAI Ads privacy-preserving reference, captured from the `oppref` URL parameter
             * on landing pages (the OpenAI Pixel also stores it in a `__oppref` cookie). Sent to
             * OpenAI Ads on Conversions API events for attribution. Ex: oppref_abc Leading and
             * trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun oppref(): String? = oppref.getNullable("oppref")

            /**
             * The name of the operating system. Ex: Windows Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun osName(): String? = osName.getNullable("os_name")

            /**
             * The version of the operating system. Ex: 10.0 Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun osVersion(): String? = osVersion.getNullable("os_version")

            /**
             * The Ours ad tag from the ours_ad query parameter, as platform.campaign.adset.ad. Ex:
             * meta.120210.120211.120212 Non-string input is converted to text before validation;
             * clients should send a string. Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun oursAd(): String? = oursAd.getNullable("ours_ad")

            /**
             * A random set of numbers for the page load
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pageHash(): Double? = pageHash.getNullable("page_hash")

            /**
             * The pathname of the current page. Ex: /home Leading and trailing whitespace is
             * removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pathname(): String? = pathname.getNullable("pathname")

            /**
             * The Quora Click ID. Ex: qclid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun qclid(): String? = qclid.getNullable("qclid")

            /**
             * The Reddit Click ID. Ex: rdt_cid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun rdtCid(): String? = rdtCid.getNullable("rdt_cid")

            /**
             * The time an Ours server received the event, in ISO 8601 UTC
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun receivedAt(): String? = receivedAt.getNullable("received_at")

            /**
             * The referrer URL of the current page Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referrer(): String? = referrer.getNullable("referrer")

            /**
             * The referring domain of the current page Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referringDomain(): String? = referringDomain.getNullable("referring_domain")

            /**
             * The Renshu click ID. The Web SDK stores the `uid` landing-page parameter under this
             * name. Sent as `uid` on Renshu postbacks. Ex: rs_click_abc123 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun renshuUid(): String? = renshuUid.getNullable("renshu_uid")

            /**
             * The StackAdapt Tracking ID. Ex: sacid123 Leading and trailing whitespace is removed
             * before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sacid(): String? = sacid.getNullable("sacid")

            /**
             * The Snapchat Click ID. Ex: sccid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sccid(): String? = sccid.getNullable("sccid")

            /**
             * The height of the screen. Ex: 1080
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun screenHeight(): Double? = screenHeight.getNullable("screen_height")

            /**
             * The width of the screen. Ex: 1920
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun screenWidth(): Double? = screenWidth.getNullable("screen_width")

            /**
             * The number of sessions the user has had. Ex: 3
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sessionCount(): Double? = sessionCount.getNullable("sessionCount")

            /**
             * The session ID as assigned automatically by the web SDK. This is required for session
             * replay Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sid(): String? = sid.getNullable("sid")

            /**
             * The screen resolution as width x height in pixels. Ex: 1920x1080 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sr(): String? = sr.getNullable("sr")

            /**
             * The title of the current page Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun title(): String? = title.getNullable("title")

            /**
             * The TikTok Click ID. Ex: ttclid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ttclid(): String? = ttclid.getNullable("ttclid")

            /**
             * The Trade Desk impression ID, captured from a configured ttd_impression_id URL
             * parameter using the %%TTD_IMPRESSIONID%% creative macro. Sent as imp on conversions.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ttdImpressionId(): String? = ttdImpressionId.getNullable("ttd_impression_id")

            /**
             * The Twitter Click ID. Ex: twclid123 Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun twclid(): String? = twclid.getNullable("twclid")

            /**
             * The browser brands and full versions from User-Agent Client Hints, as brand;version
             * pairs separated by |. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun uafvl(): String? = uafvl.getNullable("uafvl")

            /**
             * The user agent of the browser Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun userAgent(): String? = userAgent.getNullable("user_agent")

            /**
             * The UTM Campaign. The web SDK automatically captures this from the query params.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmCampaign(): String? = utmCampaign.getNullable("utm_campaign")

            /**
             * The UTM Content. The web SDK automatically captures this from the query params.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmContent(): String? = utmContent.getNullable("utm_content")

            /**
             * The UTM ID. The web SDK automatically captures this from the query params. Non-string
             * input is converted to text before validation; clients should send a string. Leading
             * and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmId(): String? = utmId.getNullable("utm_id")

            /**
             * The UTM Medium. The web SDK automatically captures this from the query params.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmMedium(): String? = utmMedium.getNullable("utm_medium")

            /**
             * The UTM Name. The web SDK automatically captures this from the query params. Leading
             * and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmName(): String? = utmName.getNullable("utm_name")

            /**
             * The UTM Source. The web SDK automatically captures this from the query params.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmSource(): String? = utmSource.getNullable("utm_source")

            /**
             * The UTM Term. The web SDK automatically captures this from the query params. Leading
             * and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmTerm(): String? = utmTerm.getNullable("utm_term")

            /**
             * The SDK version (e.g., web SDK or ingest-sdk-* via generated SDK headers) Leading and
             * trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun version(): String? = version.getNullable("version")

            /**
             * The Viant (Adelphic) Click ID, captured from the `viant_click_id` URL parameter
             * (Viant `${ADELPHIC_CLICKID}` macro). Sent as `xid` on Viant postbacks. Ex:
             * viant_click_abc123 Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun viantClickId(): String? = viantClickId.getNullable("viant_click_id")

            /**
             * The Viant (Adelphic) Impression ID, captured from the `viant_impression_id` URL
             * parameter (Viant `${ADELPHIC_IMPRESSIONID}` macro). Sent as `imp_id` on Viant
             * postbacks for post-view attribution. Ex: viant_imp_abc123 Leading and trailing
             * whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun viantImpressionId(): String? = viantImpressionId.getNullable("viant_impression_id")

            /**
             * The WBRAID Identifier. The web SDK automatically captures this from the query params.
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun wbraid(): String? = wbraid.getNullable("wbraid")

            /**
             * Whether the user is in a webview. Ex: true
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun webview(): Boolean? = webview.getNullable("webview")

            /**
             * The Yelp Click ID from the landing URL, sent unchanged and unhashed.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ylpcid(): String? = ylpcid.getNullable("ylpcid")

            /**
             * Returns the raw JSON value of [_efTransactionId].
             *
             * Unlike [_efTransactionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("_ef_transaction_id")
            @ExcludeMissing
            fun __efTransactionId(): JsonField<String> = _efTransactionId

            /**
             * Returns the raw JSON value of [activeDuration].
             *
             * Unlike [activeDuration], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("activeDuration")
            @ExcludeMissing
            fun _activeDuration(): JsonField<Double> = activeDuration

            /**
             * Returns the raw JSON value of [adId].
             *
             * Unlike [adId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ad_id") @ExcludeMissing fun _adId(): JsonField<String> = adId

            /**
             * Returns the raw JSON value of [adTouchAdId].
             *
             * Unlike [adTouchAdId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ad_touch_ad_id")
            @ExcludeMissing
            fun _adTouchAdId(): JsonField<String> = adTouchAdId

            /**
             * Returns the raw JSON value of [adTouchAdsetId].
             *
             * Unlike [adTouchAdsetId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("ad_touch_adset_id")
            @ExcludeMissing
            fun _adTouchAdsetId(): JsonField<String> = adTouchAdsetId

            /**
             * Returns the raw JSON value of [adTouchCampaignId].
             *
             * Unlike [adTouchCampaignId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("ad_touch_campaign_id")
            @ExcludeMissing
            fun _adTouchCampaignId(): JsonField<String> = adTouchCampaignId

            /**
             * Returns the raw JSON value of [adTouchPlatform].
             *
             * Unlike [adTouchPlatform], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("ad_touch_platform")
            @ExcludeMissing
            fun _adTouchPlatform(): JsonField<String> = adTouchPlatform

            /**
             * Returns the raw JSON value of [adTouchSource].
             *
             * Unlike [adTouchSource], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ad_touch_source")
            @ExcludeMissing
            fun _adTouchSource(): JsonField<String> = adTouchSource

            /**
             * Returns the raw JSON value of [adct].
             *
             * Unlike [adct], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("adct") @ExcludeMissing fun _adct(): JsonField<String> = adct

            /**
             * Returns the raw JSON value of [admitadUid].
             *
             * Unlike [admitadUid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("admitad_uid")
            @ExcludeMissing
            fun _admitadUid(): JsonField<String> = admitadUid

            /**
             * Returns the raw JSON value of [adsetId].
             *
             * Unlike [adsetId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("adset_id") @ExcludeMissing fun _adsetId(): JsonField<String> = adsetId

            /**
             * Returns the raw JSON value of [affiliatlyV3].
             *
             * Unlike [affiliatlyV3], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("affiliatly_v3")
            @ExcludeMissing
            fun _affiliatlyV3(): JsonField<String> = affiliatlyV3

            /**
             * Returns the raw JSON value of [alart].
             *
             * Unlike [alart], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("alart") @ExcludeMissing fun _alart(): JsonField<String> = alart

            /**
             * Returns the raw JSON value of [aleid].
             *
             * Unlike [aleid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("aleid") @ExcludeMissing fun _aleid(): JsonField<String> = aleid

            /**
             * Returns the raw JSON value of [axwrt].
             *
             * Unlike [axwrt], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("axwrt") @ExcludeMissing fun _axwrt(): JsonField<String> = axwrt

            /**
             * Returns the raw JSON value of [basisCid].
             *
             * Unlike [basisCid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("basis_cid") @ExcludeMissing fun _basisCid(): JsonField<String> = basisCid

            /**
             * Returns the raw JSON value of [beeswaxAuctionId].
             *
             * Unlike [beeswaxAuctionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("beeswax_auction_id")
            @ExcludeMissing
            fun _beeswaxAuctionId(): JsonField<String> = beeswaxAuctionId

            /**
             * Returns the raw JSON value of [browserLanguage].
             *
             * Unlike [browserLanguage], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("browser_language")
            @ExcludeMissing
            fun _browserLanguage(): JsonField<String> = browserLanguage

            /**
             * Returns the raw JSON value of [browserName].
             *
             * Unlike [browserName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("browser_name")
            @ExcludeMissing
            fun _browserName(): JsonField<String> = browserName

            /**
             * Returns the raw JSON value of [browserVersion].
             *
             * Unlike [browserVersion], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("browser_version")
            @ExcludeMissing
            fun _browserVersion(): JsonField<String> = browserVersion

            /**
             * Returns the raw JSON value of [campaignId].
             *
             * Unlike [campaignId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("campaign_id")
            @ExcludeMissing
            fun _campaignId(): JsonField<String> = campaignId

            /**
             * Returns the raw JSON value of [clickid].
             *
             * Unlike [clickid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clickid") @ExcludeMissing fun _clickid(): JsonField<String> = clickid

            /**
             * Returns the raw JSON value of [clid].
             *
             * Unlike [clid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clid") @ExcludeMissing fun _clid(): JsonField<String> = clid

            /**
             * Returns the raw JSON value of [cpuArchitecture].
             *
             * Unlike [cpuArchitecture], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("cpu_architecture")
            @ExcludeMissing
            fun _cpuArchitecture(): JsonField<String> = cpuArchitecture

            /**
             * Returns the raw JSON value of [currentUrl].
             *
             * Unlike [currentUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("current_url")
            @ExcludeMissing
            fun _currentUrl(): JsonField<String> = currentUrl

            /**
             * Returns the raw JSON value of [dclid].
             *
             * Unlike [dclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("dclid") @ExcludeMissing fun _dclid(): JsonField<String> = dclid

            /**
             * Returns the raw JSON value of [deviceModel].
             *
             * Unlike [deviceModel], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("device_model")
            @ExcludeMissing
            fun _deviceModel(): JsonField<String> = deviceModel

            /**
             * Returns the raw JSON value of [deviceType].
             *
             * Unlike [deviceType], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("device_type")
            @ExcludeMissing
            fun _deviceType(): JsonField<String> = deviceType

            /**
             * Returns the raw JSON value of [deviceVendor].
             *
             * Unlike [deviceVendor], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("device_vendor")
            @ExcludeMissing
            fun _deviceVendor(): JsonField<String> = deviceVendor

            /**
             * Returns the raw JSON value of [duration].
             *
             * Unlike [duration], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("duration") @ExcludeMissing fun _duration(): JsonField<Double> = duration

            /**
             * Returns the raw JSON value of [encoding].
             *
             * Unlike [encoding], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("encoding") @ExcludeMissing fun _encoding(): JsonField<String> = encoding

            /**
             * Returns the raw JSON value of [engineName].
             *
             * Unlike [engineName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("engine_name")
            @ExcludeMissing
            fun _engineName(): JsonField<String> = engineName

            /**
             * Returns the raw JSON value of [engineVersion].
             *
             * Unlike [engineVersion], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("engine_version")
            @ExcludeMissing
            fun _engineVersion(): JsonField<String> = engineVersion

            /**
             * Returns the raw JSON value of [epik].
             *
             * Unlike [epik], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("epik") @ExcludeMissing fun _epik(): JsonField<String> = epik

            /**
             * Returns the raw JSON value of [fbc].
             *
             * Unlike [fbc], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbc") @ExcludeMissing fun _fbc(): JsonField<String> = fbc

            /**
             * Returns the raw JSON value of [fbclid].
             *
             * Unlike [fbclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbclid") @ExcludeMissing fun _fbclid(): JsonField<String> = fbclid

            /**
             * Returns the raw JSON value of [fbp].
             *
             * Unlike [fbp], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbp") @ExcludeMissing fun _fbp(): JsonField<String> = fbp

            /**
             * Returns the raw JSON value of [fv].
             *
             * Unlike [fv], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fv") @ExcludeMissing fun _fv(): JsonField<Boolean> = fv

            /**
             * Returns the raw JSON value of [gadCampaignid].
             *
             * Unlike [gadCampaignid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("gad_campaignid")
            @ExcludeMissing
            fun _gadCampaignid(): JsonField<String> = gadCampaignid

            /**
             * Returns the raw JSON value of [gadSource].
             *
             * Unlike [gadSource], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("gad_source")
            @ExcludeMissing
            fun _gadSource(): JsonField<String> = gadSource

            /**
             * Returns the raw JSON value of [gbraid].
             *
             * Unlike [gbraid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gbraid") @ExcludeMissing fun _gbraid(): JsonField<String> = gbraid

            /**
             * Returns the raw JSON value of [gcRefId].
             *
             * Unlike [gcRefId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gc_ref_id") @ExcludeMissing fun _gcRefId(): JsonField<String> = gcRefId

            /**
             * Returns the raw JSON value of [gclid].
             *
             * Unlike [gclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gclid") @ExcludeMissing fun _gclid(): JsonField<String> = gclid

            /**
             * Returns the raw JSON value of [graid].
             *
             * Unlike [graid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("graid") @ExcludeMissing fun _graid(): JsonField<String> = graid

            /**
             * Returns the raw JSON value of [grclid].
             *
             * Unlike [grclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("grclid") @ExcludeMissing fun _grclid(): JsonField<String> = grclid

            /**
             * Returns the raw JSON value of [host].
             *
             * Unlike [host], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("host") @ExcludeMissing fun _host(): JsonField<String> = host

            /**
             * Returns the raw JSON value of [iframe].
             *
             * Unlike [iframe], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("iframe") @ExcludeMissing fun _iframe(): JsonField<Boolean> = iframe

            /**
             * Returns the raw JSON value of [imRef].
             *
             * Unlike [imRef], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("im_ref") @ExcludeMissing fun _imRef(): JsonField<String> = imRef

            /**
             * Returns the raw JSON value of [ip].
             *
             * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<String> = ip

            /**
             * Returns the raw JSON value of [irclickid].
             *
             * Unlike [irclickid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("irclickid")
            @ExcludeMissing
            fun _irclickid(): JsonField<String> = irclickid

            /**
             * Returns the raw JSON value of [isBot].
             *
             * Unlike [isBot], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("is_bot") @ExcludeMissing fun _isBot(): JsonField<IsBot> = isBot

            /**
             * Returns the raw JSON value of [katalysOfferId].
             *
             * Unlike [katalysOfferId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_offer_id")
            @ExcludeMissing
            fun _katalysOfferId(): JsonField<String> = katalysOfferId

            /**
             * Returns the raw JSON value of [katalysPublisherId].
             *
             * Unlike [katalysPublisherId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_publisher_id")
            @ExcludeMissing
            fun _katalysPublisherId(): JsonField<String> = katalysPublisherId

            /**
             * Returns the raw JSON value of [katalysTransactionId].
             *
             * Unlike [katalysTransactionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_transaction_id")
            @ExcludeMissing
            fun _katalysTransactionId(): JsonField<String> = katalysTransactionId

            /**
             * Returns the raw JSON value of [liFatId].
             *
             * Unlike [liFatId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("li_fat_id") @ExcludeMissing fun _liFatId(): JsonField<String> = liFatId

            /**
             * Returns the raw JSON value of [msclkid].
             *
             * Unlike [msclkid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("msclkid") @ExcludeMissing fun _msclkid(): JsonField<String> = msclkid

            /**
             * Returns the raw JSON value of [ndclid].
             *
             * Unlike [ndclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ndclid") @ExcludeMissing fun _ndclid(): JsonField<String> = ndclid

            /**
             * Returns the raw JSON value of [newS].
             *
             * Unlike [newS], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("new_s") @ExcludeMissing fun _newS(): JsonField<Boolean> = newS

            /**
             * Returns the raw JSON value of [obClickId].
             *
             * Unlike [obClickId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ob_click_id")
            @ExcludeMissing
            fun _obClickId(): JsonField<String> = obClickId

            /**
             * Returns the raw JSON value of [oppref].
             *
             * Unlike [oppref], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("oppref") @ExcludeMissing fun _oppref(): JsonField<String> = oppref

            /**
             * Returns the raw JSON value of [osName].
             *
             * Unlike [osName], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("os_name") @ExcludeMissing fun _osName(): JsonField<String> = osName

            /**
             * Returns the raw JSON value of [osVersion].
             *
             * Unlike [osVersion], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("os_version")
            @ExcludeMissing
            fun _osVersion(): JsonField<String> = osVersion

            /**
             * Returns the raw JSON value of [oursAd].
             *
             * Unlike [oursAd], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ours_ad") @ExcludeMissing fun _oursAd(): JsonField<String> = oursAd

            /**
             * Returns the raw JSON value of [pageHash].
             *
             * Unlike [pageHash], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("page_hash") @ExcludeMissing fun _pageHash(): JsonField<Double> = pageHash

            /**
             * Returns the raw JSON value of [pathname].
             *
             * Unlike [pathname], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("pathname") @ExcludeMissing fun _pathname(): JsonField<String> = pathname

            /**
             * Returns the raw JSON value of [qclid].
             *
             * Unlike [qclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("qclid") @ExcludeMissing fun _qclid(): JsonField<String> = qclid

            /**
             * Returns the raw JSON value of [rdtCid].
             *
             * Unlike [rdtCid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("rdt_cid") @ExcludeMissing fun _rdtCid(): JsonField<String> = rdtCid

            /**
             * Returns the raw JSON value of [receivedAt].
             *
             * Unlike [receivedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("received_at")
            @ExcludeMissing
            fun _receivedAt(): JsonField<String> = receivedAt

            /**
             * Returns the raw JSON value of [referrer].
             *
             * Unlike [referrer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("referrer") @ExcludeMissing fun _referrer(): JsonField<String> = referrer

            /**
             * Returns the raw JSON value of [referringDomain].
             *
             * Unlike [referringDomain], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("referring_domain")
            @ExcludeMissing
            fun _referringDomain(): JsonField<String> = referringDomain

            /**
             * Returns the raw JSON value of [renshuUid].
             *
             * Unlike [renshuUid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("renshu_uid")
            @ExcludeMissing
            fun _renshuUid(): JsonField<String> = renshuUid

            /**
             * Returns the raw JSON value of [sacid].
             *
             * Unlike [sacid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sacid") @ExcludeMissing fun _sacid(): JsonField<String> = sacid

            /**
             * Returns the raw JSON value of [sccid].
             *
             * Unlike [sccid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sccid") @ExcludeMissing fun _sccid(): JsonField<String> = sccid

            /**
             * Returns the raw JSON value of [screenHeight].
             *
             * Unlike [screenHeight], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("screen_height")
            @ExcludeMissing
            fun _screenHeight(): JsonField<Double> = screenHeight

            /**
             * Returns the raw JSON value of [screenWidth].
             *
             * Unlike [screenWidth], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("screen_width")
            @ExcludeMissing
            fun _screenWidth(): JsonField<Double> = screenWidth

            /**
             * Returns the raw JSON value of [sessionCount].
             *
             * Unlike [sessionCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("sessionCount")
            @ExcludeMissing
            fun _sessionCount(): JsonField<Double> = sessionCount

            /**
             * Returns the raw JSON value of [sid].
             *
             * Unlike [sid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sid") @ExcludeMissing fun _sid(): JsonField<String> = sid

            /**
             * Returns the raw JSON value of [sr].
             *
             * Unlike [sr], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sr") @ExcludeMissing fun _sr(): JsonField<String> = sr

            /**
             * Returns the raw JSON value of [title].
             *
             * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

            /**
             * Returns the raw JSON value of [ttclid].
             *
             * Unlike [ttclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ttclid") @ExcludeMissing fun _ttclid(): JsonField<String> = ttclid

            /**
             * Returns the raw JSON value of [ttdImpressionId].
             *
             * Unlike [ttdImpressionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("ttd_impression_id")
            @ExcludeMissing
            fun _ttdImpressionId(): JsonField<String> = ttdImpressionId

            /**
             * Returns the raw JSON value of [twclid].
             *
             * Unlike [twclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("twclid") @ExcludeMissing fun _twclid(): JsonField<String> = twclid

            /**
             * Returns the raw JSON value of [uafvl].
             *
             * Unlike [uafvl], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("uafvl") @ExcludeMissing fun _uafvl(): JsonField<String> = uafvl

            /**
             * Returns the raw JSON value of [userAgent].
             *
             * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("user_agent")
            @ExcludeMissing
            fun _userAgent(): JsonField<String> = userAgent

            /**
             * Returns the raw JSON value of [utmCampaign].
             *
             * Unlike [utmCampaign], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_campaign")
            @ExcludeMissing
            fun _utmCampaign(): JsonField<String> = utmCampaign

            /**
             * Returns the raw JSON value of [utmContent].
             *
             * Unlike [utmContent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_content")
            @ExcludeMissing
            fun _utmContent(): JsonField<String> = utmContent

            /**
             * Returns the raw JSON value of [utmId].
             *
             * Unlike [utmId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("utm_id") @ExcludeMissing fun _utmId(): JsonField<String> = utmId

            /**
             * Returns the raw JSON value of [utmMedium].
             *
             * Unlike [utmMedium], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_medium")
            @ExcludeMissing
            fun _utmMedium(): JsonField<String> = utmMedium

            /**
             * Returns the raw JSON value of [utmName].
             *
             * Unlike [utmName], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("utm_name") @ExcludeMissing fun _utmName(): JsonField<String> = utmName

            /**
             * Returns the raw JSON value of [utmSource].
             *
             * Unlike [utmSource], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_source")
            @ExcludeMissing
            fun _utmSource(): JsonField<String> = utmSource

            /**
             * Returns the raw JSON value of [utmTerm].
             *
             * Unlike [utmTerm], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("utm_term") @ExcludeMissing fun _utmTerm(): JsonField<String> = utmTerm

            /**
             * Returns the raw JSON value of [version].
             *
             * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<String> = version

            /**
             * Returns the raw JSON value of [viantClickId].
             *
             * Unlike [viantClickId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("viant_click_id")
            @ExcludeMissing
            fun _viantClickId(): JsonField<String> = viantClickId

            /**
             * Returns the raw JSON value of [viantImpressionId].
             *
             * Unlike [viantImpressionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("viant_impression_id")
            @ExcludeMissing
            fun _viantImpressionId(): JsonField<String> = viantImpressionId

            /**
             * Returns the raw JSON value of [wbraid].
             *
             * Unlike [wbraid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("wbraid") @ExcludeMissing fun _wbraid(): JsonField<String> = wbraid

            /**
             * Returns the raw JSON value of [webview].
             *
             * Unlike [webview], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("webview") @ExcludeMissing fun _webview(): JsonField<Boolean> = webview

            /**
             * Returns the raw JSON value of [ylpcid].
             *
             * Unlike [ylpcid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ylpcid") @ExcludeMissing fun _ylpcid(): JsonField<String> = ylpcid

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [DefaultProperties].
                 */
                fun builder() = Builder()
            }

            /** A builder for [DefaultProperties]. */
            class Builder internal constructor() {

                private var _efTransactionId: JsonField<String> = JsonMissing.of()
                private var activeDuration: JsonField<Double> = JsonMissing.of()
                private var adId: JsonField<String> = JsonMissing.of()
                private var adTouchAdId: JsonField<String> = JsonMissing.of()
                private var adTouchAdsetId: JsonField<String> = JsonMissing.of()
                private var adTouchCampaignId: JsonField<String> = JsonMissing.of()
                private var adTouchPlatform: JsonField<String> = JsonMissing.of()
                private var adTouchSource: JsonField<String> = JsonMissing.of()
                private var adct: JsonField<String> = JsonMissing.of()
                private var admitadUid: JsonField<String> = JsonMissing.of()
                private var adsetId: JsonField<String> = JsonMissing.of()
                private var affiliatlyV3: JsonField<String> = JsonMissing.of()
                private var alart: JsonField<String> = JsonMissing.of()
                private var aleid: JsonField<String> = JsonMissing.of()
                private var axwrt: JsonField<String> = JsonMissing.of()
                private var basisCid: JsonField<String> = JsonMissing.of()
                private var beeswaxAuctionId: JsonField<String> = JsonMissing.of()
                private var browserLanguage: JsonField<String> = JsonMissing.of()
                private var browserName: JsonField<String> = JsonMissing.of()
                private var browserVersion: JsonField<String> = JsonMissing.of()
                private var campaignId: JsonField<String> = JsonMissing.of()
                private var clickid: JsonField<String> = JsonMissing.of()
                private var clid: JsonField<String> = JsonMissing.of()
                private var cpuArchitecture: JsonField<String> = JsonMissing.of()
                private var currentUrl: JsonField<String> = JsonMissing.of()
                private var dclid: JsonField<String> = JsonMissing.of()
                private var deviceModel: JsonField<String> = JsonMissing.of()
                private var deviceType: JsonField<String> = JsonMissing.of()
                private var deviceVendor: JsonField<String> = JsonMissing.of()
                private var duration: JsonField<Double> = JsonMissing.of()
                private var encoding: JsonField<String> = JsonMissing.of()
                private var engineName: JsonField<String> = JsonMissing.of()
                private var engineVersion: JsonField<String> = JsonMissing.of()
                private var epik: JsonField<String> = JsonMissing.of()
                private var fbc: JsonField<String> = JsonMissing.of()
                private var fbclid: JsonField<String> = JsonMissing.of()
                private var fbp: JsonField<String> = JsonMissing.of()
                private var fv: JsonField<Boolean> = JsonMissing.of()
                private var gadCampaignid: JsonField<String> = JsonMissing.of()
                private var gadSource: JsonField<String> = JsonMissing.of()
                private var gbraid: JsonField<String> = JsonMissing.of()
                private var gcRefId: JsonField<String> = JsonMissing.of()
                private var gclid: JsonField<String> = JsonMissing.of()
                private var graid: JsonField<String> = JsonMissing.of()
                private var grclid: JsonField<String> = JsonMissing.of()
                private var host: JsonField<String> = JsonMissing.of()
                private var iframe: JsonField<Boolean> = JsonMissing.of()
                private var imRef: JsonField<String> = JsonMissing.of()
                private var ip: JsonField<String> = JsonMissing.of()
                private var irclickid: JsonField<String> = JsonMissing.of()
                private var isBot: JsonField<IsBot> = JsonMissing.of()
                private var katalysOfferId: JsonField<String> = JsonMissing.of()
                private var katalysPublisherId: JsonField<String> = JsonMissing.of()
                private var katalysTransactionId: JsonField<String> = JsonMissing.of()
                private var liFatId: JsonField<String> = JsonMissing.of()
                private var msclkid: JsonField<String> = JsonMissing.of()
                private var ndclid: JsonField<String> = JsonMissing.of()
                private var newS: JsonField<Boolean> = JsonMissing.of()
                private var obClickId: JsonField<String> = JsonMissing.of()
                private var oppref: JsonField<String> = JsonMissing.of()
                private var osName: JsonField<String> = JsonMissing.of()
                private var osVersion: JsonField<String> = JsonMissing.of()
                private var oursAd: JsonField<String> = JsonMissing.of()
                private var pageHash: JsonField<Double> = JsonMissing.of()
                private var pathname: JsonField<String> = JsonMissing.of()
                private var qclid: JsonField<String> = JsonMissing.of()
                private var rdtCid: JsonField<String> = JsonMissing.of()
                private var receivedAt: JsonField<String> = JsonMissing.of()
                private var referrer: JsonField<String> = JsonMissing.of()
                private var referringDomain: JsonField<String> = JsonMissing.of()
                private var renshuUid: JsonField<String> = JsonMissing.of()
                private var sacid: JsonField<String> = JsonMissing.of()
                private var sccid: JsonField<String> = JsonMissing.of()
                private var screenHeight: JsonField<Double> = JsonMissing.of()
                private var screenWidth: JsonField<Double> = JsonMissing.of()
                private var sessionCount: JsonField<Double> = JsonMissing.of()
                private var sid: JsonField<String> = JsonMissing.of()
                private var sr: JsonField<String> = JsonMissing.of()
                private var title: JsonField<String> = JsonMissing.of()
                private var ttclid: JsonField<String> = JsonMissing.of()
                private var ttdImpressionId: JsonField<String> = JsonMissing.of()
                private var twclid: JsonField<String> = JsonMissing.of()
                private var uafvl: JsonField<String> = JsonMissing.of()
                private var userAgent: JsonField<String> = JsonMissing.of()
                private var utmCampaign: JsonField<String> = JsonMissing.of()
                private var utmContent: JsonField<String> = JsonMissing.of()
                private var utmId: JsonField<String> = JsonMissing.of()
                private var utmMedium: JsonField<String> = JsonMissing.of()
                private var utmName: JsonField<String> = JsonMissing.of()
                private var utmSource: JsonField<String> = JsonMissing.of()
                private var utmTerm: JsonField<String> = JsonMissing.of()
                private var version: JsonField<String> = JsonMissing.of()
                private var viantClickId: JsonField<String> = JsonMissing.of()
                private var viantImpressionId: JsonField<String> = JsonMissing.of()
                private var wbraid: JsonField<String> = JsonMissing.of()
                private var webview: JsonField<Boolean> = JsonMissing.of()
                private var ylpcid: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(defaultProperties: DefaultProperties) = apply {
                    _efTransactionId = defaultProperties._efTransactionId
                    activeDuration = defaultProperties.activeDuration
                    adId = defaultProperties.adId
                    adTouchAdId = defaultProperties.adTouchAdId
                    adTouchAdsetId = defaultProperties.adTouchAdsetId
                    adTouchCampaignId = defaultProperties.adTouchCampaignId
                    adTouchPlatform = defaultProperties.adTouchPlatform
                    adTouchSource = defaultProperties.adTouchSource
                    adct = defaultProperties.adct
                    admitadUid = defaultProperties.admitadUid
                    adsetId = defaultProperties.adsetId
                    affiliatlyV3 = defaultProperties.affiliatlyV3
                    alart = defaultProperties.alart
                    aleid = defaultProperties.aleid
                    axwrt = defaultProperties.axwrt
                    basisCid = defaultProperties.basisCid
                    beeswaxAuctionId = defaultProperties.beeswaxAuctionId
                    browserLanguage = defaultProperties.browserLanguage
                    browserName = defaultProperties.browserName
                    browserVersion = defaultProperties.browserVersion
                    campaignId = defaultProperties.campaignId
                    clickid = defaultProperties.clickid
                    clid = defaultProperties.clid
                    cpuArchitecture = defaultProperties.cpuArchitecture
                    currentUrl = defaultProperties.currentUrl
                    dclid = defaultProperties.dclid
                    deviceModel = defaultProperties.deviceModel
                    deviceType = defaultProperties.deviceType
                    deviceVendor = defaultProperties.deviceVendor
                    duration = defaultProperties.duration
                    encoding = defaultProperties.encoding
                    engineName = defaultProperties.engineName
                    engineVersion = defaultProperties.engineVersion
                    epik = defaultProperties.epik
                    fbc = defaultProperties.fbc
                    fbclid = defaultProperties.fbclid
                    fbp = defaultProperties.fbp
                    fv = defaultProperties.fv
                    gadCampaignid = defaultProperties.gadCampaignid
                    gadSource = defaultProperties.gadSource
                    gbraid = defaultProperties.gbraid
                    gcRefId = defaultProperties.gcRefId
                    gclid = defaultProperties.gclid
                    graid = defaultProperties.graid
                    grclid = defaultProperties.grclid
                    host = defaultProperties.host
                    iframe = defaultProperties.iframe
                    imRef = defaultProperties.imRef
                    ip = defaultProperties.ip
                    irclickid = defaultProperties.irclickid
                    isBot = defaultProperties.isBot
                    katalysOfferId = defaultProperties.katalysOfferId
                    katalysPublisherId = defaultProperties.katalysPublisherId
                    katalysTransactionId = defaultProperties.katalysTransactionId
                    liFatId = defaultProperties.liFatId
                    msclkid = defaultProperties.msclkid
                    ndclid = defaultProperties.ndclid
                    newS = defaultProperties.newS
                    obClickId = defaultProperties.obClickId
                    oppref = defaultProperties.oppref
                    osName = defaultProperties.osName
                    osVersion = defaultProperties.osVersion
                    oursAd = defaultProperties.oursAd
                    pageHash = defaultProperties.pageHash
                    pathname = defaultProperties.pathname
                    qclid = defaultProperties.qclid
                    rdtCid = defaultProperties.rdtCid
                    receivedAt = defaultProperties.receivedAt
                    referrer = defaultProperties.referrer
                    referringDomain = defaultProperties.referringDomain
                    renshuUid = defaultProperties.renshuUid
                    sacid = defaultProperties.sacid
                    sccid = defaultProperties.sccid
                    screenHeight = defaultProperties.screenHeight
                    screenWidth = defaultProperties.screenWidth
                    sessionCount = defaultProperties.sessionCount
                    sid = defaultProperties.sid
                    sr = defaultProperties.sr
                    title = defaultProperties.title
                    ttclid = defaultProperties.ttclid
                    ttdImpressionId = defaultProperties.ttdImpressionId
                    twclid = defaultProperties.twclid
                    uafvl = defaultProperties.uafvl
                    userAgent = defaultProperties.userAgent
                    utmCampaign = defaultProperties.utmCampaign
                    utmContent = defaultProperties.utmContent
                    utmId = defaultProperties.utmId
                    utmMedium = defaultProperties.utmMedium
                    utmName = defaultProperties.utmName
                    utmSource = defaultProperties.utmSource
                    utmTerm = defaultProperties.utmTerm
                    version = defaultProperties.version
                    viantClickId = defaultProperties.viantClickId
                    viantImpressionId = defaultProperties.viantImpressionId
                    wbraid = defaultProperties.wbraid
                    webview = defaultProperties.webview
                    ylpcid = defaultProperties.ylpcid
                    additionalProperties = defaultProperties.additionalProperties.toMutableMap()
                }

                /**
                 * The Everflow affiliate Click (Transaction) ID, captured from the
                 * `_ef_transaction_id` URL parameter. Ex: ef_click_abc123 Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun _efTransactionId(_efTransactionId: String?) =
                    _efTransactionId(JsonField.ofNullable(_efTransactionId))

                /**
                 * Sets [Builder._efTransactionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder._efTransactionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun _efTransactionId(_efTransactionId: JsonField<String>) = apply {
                    this._efTransactionId = _efTransactionId
                }

                /**
                 * The total time in milliseconds this tab has been visible since the page loaded
                 */
                fun activeDuration(activeDuration: Double?) =
                    activeDuration(JsonField.ofNullable(activeDuration))

                /**
                 * Alias for [Builder.activeDuration].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun activeDuration(activeDuration: Double) =
                    activeDuration(activeDuration as Double?)

                /**
                 * Sets [Builder.activeDuration] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.activeDuration] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun activeDuration(activeDuration: JsonField<Double>) = apply {
                    this.activeDuration = activeDuration
                }

                /**
                 * The ad id detected in the session. This is set by the web sdk automatically.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun adId(adId: String?) = adId(JsonField.ofNullable(adId))

                /**
                 * Sets [Builder.adId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adId] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun adId(adId: JsonField<String>) = apply {
                    this.adId = adId
                }

                /**
                 * The platform ad id resolved by the Ours server for this event. Ex: 120212
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun adTouchAdId(adTouchAdId: String?) =
                    adTouchAdId(JsonField.ofNullable(adTouchAdId))

                /**
                 * Sets [Builder.adTouchAdId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adTouchAdId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun adTouchAdId(adTouchAdId: JsonField<String>) = apply {
                    this.adTouchAdId = adTouchAdId
                }

                /**
                 * The platform ad set or ad group id resolved by the Ours server for this event.
                 * Ex: 120211 Non-string input is converted to text before validation; clients
                 * should send a string. Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun adTouchAdsetId(adTouchAdsetId: String?) =
                    adTouchAdsetId(JsonField.ofNullable(adTouchAdsetId))

                /**
                 * Sets [Builder.adTouchAdsetId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adTouchAdsetId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun adTouchAdsetId(adTouchAdsetId: JsonField<String>) = apply {
                    this.adTouchAdsetId = adTouchAdsetId
                }

                /**
                 * The platform campaign id resolved by the Ours server for this event. Ex: 120210
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun adTouchCampaignId(adTouchCampaignId: String?) =
                    adTouchCampaignId(JsonField.ofNullable(adTouchCampaignId))

                /**
                 * Sets [Builder.adTouchCampaignId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adTouchCampaignId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun adTouchCampaignId(adTouchCampaignId: JsonField<String>) = apply {
                    this.adTouchCampaignId = adTouchCampaignId
                }

                /**
                 * The ad platform resolved by the Ours server from the ad tag, ad ids, and click
                 * ids on this event. Ex: meta, google Non-string input is converted to text before
                 * validation; clients should send a string. Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun adTouchPlatform(adTouchPlatform: String?) =
                    adTouchPlatform(JsonField.ofNullable(adTouchPlatform))

                /**
                 * Sets [Builder.adTouchPlatform] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adTouchPlatform] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun adTouchPlatform(adTouchPlatform: JsonField<String>) = apply {
                    this.adTouchPlatform = adTouchPlatform
                }

                /**
                 * Which signal the Ours server used to resolve the ad touch: ours_ad, url_ids,
                 * gad_campaignid, utm_id, or click_id. Non-string input is converted to text before
                 * validation; clients should send a string. Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun adTouchSource(adTouchSource: String?) =
                    adTouchSource(JsonField.ofNullable(adTouchSource))

                /**
                 * Sets [Builder.adTouchSource] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adTouchSource] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun adTouchSource(adTouchSource: JsonField<String>) = apply {
                    this.adTouchSource = adTouchSource
                }

                /**
                 * The AdRoll Click ID (adct) from the landing URL. Ex: adct123 Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun adct(adct: String?) = adct(JsonField.ofNullable(adct))

                /**
                 * Sets [Builder.adct] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adct] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun adct(adct: JsonField<String>) = apply {
                    this.adct = adct
                }

                /**
                 * The Admitad (Mitgo) affiliate Click ID. Ex: admitad_uid_abc123 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun admitadUid(admitadUid: String?) = admitadUid(JsonField.ofNullable(admitadUid))

                /**
                 * Sets [Builder.admitadUid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.admitadUid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun admitadUid(admitadUid: JsonField<String>) = apply {
                    this.admitadUid = admitadUid
                }

                /**
                 * The adset id detected in the session. This is set by the web sdk automatically.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun adsetId(adsetId: String?) = adsetId(JsonField.ofNullable(adsetId))

                /**
                 * Sets [Builder.adsetId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adsetId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun adsetId(adsetId: JsonField<String>) = apply {
                    this.adsetId = adsetId
                }

                /**
                 * The raw Affiliatly tracking cookie value (affiliatly_v3), set by the Affiliatly
                 * script when a visitor lands from an affiliate link. Web-only. Ex:
                 * id_hash=abc&id_user=123&aff_uid=45 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun affiliatlyV3(affiliatlyV3: String?) =
                    affiliatlyV3(JsonField.ofNullable(affiliatlyV3))

                /**
                 * Sets [Builder.affiliatlyV3] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.affiliatlyV3] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun affiliatlyV3(affiliatlyV3: JsonField<String>) = apply {
                    this.affiliatlyV3 = affiliatlyV3
                }

                /**
                 * The AppLovin alart query parameter. Ex: alart123 Leading and trailing whitespace
                 * is removed before validation.
                 */
                fun alart(alart: String?) = alart(JsonField.ofNullable(alart))

                /**
                 * Sets [Builder.alart] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.alart] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun alart(alart: JsonField<String>) = apply {
                    this.alart = alart
                }

                /**
                 * The AppLovin aleid query parameter. Ex: aleid123 Leading and trailing whitespace
                 * is removed before validation.
                 */
                fun aleid(aleid: String?) = aleid(JsonField.ofNullable(aleid))

                /**
                 * Sets [Builder.aleid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.aleid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun aleid(aleid: JsonField<String>) = apply {
                    this.aleid = aleid
                }

                /**
                 * The AppLovin pixel cookie value (_axwrt). Web-only. Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun axwrt(axwrt: String?) = axwrt(JsonField.ofNullable(axwrt))

                /**
                 * Sets [Builder.axwrt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.axwrt] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun axwrt(axwrt: JsonField<String>) = apply {
                    this.axwrt = axwrt
                }

                /**
                 * The Basis DSP Click ID. Ex: basis_cid123 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun basisCid(basisCid: String?) = basisCid(JsonField.ofNullable(basisCid))

                /**
                 * Sets [Builder.basisCid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.basisCid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun basisCid(basisCid: JsonField<String>) = apply {
                    this.basisCid = basisCid
                }

                /**
                 * The Beeswax (FreeWheel Buyer Cloud) auction ID, captured from the
                 * `{{AUCTION_ID}}` macro on creative click URLs. Ex: bx-auc-abc123 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun beeswaxAuctionId(beeswaxAuctionId: String?) =
                    beeswaxAuctionId(JsonField.ofNullable(beeswaxAuctionId))

                /**
                 * Sets [Builder.beeswaxAuctionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.beeswaxAuctionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun beeswaxAuctionId(beeswaxAuctionId: JsonField<String>) = apply {
                    this.beeswaxAuctionId = beeswaxAuctionId
                }

                /**
                 * The language of the browser, lowercased. Ex: en-us Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun browserLanguage(browserLanguage: String?) =
                    browserLanguage(JsonField.ofNullable(browserLanguage))

                /**
                 * Sets [Builder.browserLanguage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.browserLanguage] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun browserLanguage(browserLanguage: JsonField<String>) = apply {
                    this.browserLanguage = browserLanguage
                }

                /**
                 * The name of the browser. Ex: Chrome Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun browserName(browserName: String?) =
                    browserName(JsonField.ofNullable(browserName))

                /**
                 * Sets [Builder.browserName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.browserName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun browserName(browserName: JsonField<String>) = apply {
                    this.browserName = browserName
                }

                /**
                 * The version of the browser. Ex: 114.0 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun browserVersion(browserVersion: String?) =
                    browserVersion(JsonField.ofNullable(browserVersion))

                /**
                 * Sets [Builder.browserVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.browserVersion] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun browserVersion(browserVersion: JsonField<String>) = apply {
                    this.browserVersion = browserVersion
                }

                /**
                 * The campaign id detected in the session. This is set by the web sdk
                 * automatically. Leading and trailing whitespace is removed before validation.
                 */
                fun campaignId(campaignId: String?) = campaignId(JsonField.ofNullable(campaignId))

                /**
                 * Sets [Builder.campaignId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.campaignId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun campaignId(campaignId: JsonField<String>) = apply {
                    this.campaignId = campaignId
                }

                /**
                 * The Click ID. Ex: clickid123 Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun clickid(clickid: String?) = clickid(JsonField.ofNullable(clickid))

                /**
                 * Sets [Builder.clickid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clickid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun clickid(clickid: JsonField<String>) = apply {
                    this.clickid = clickid
                }

                /**
                 * The Generic Click ID. Ex: clid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun clid(clid: String?) = clid(JsonField.ofNullable(clid))

                /**
                 * Sets [Builder.clid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun clid(clid: JsonField<String>) = apply {
                    this.clid = clid
                }

                /**
                 * The architecture of the CPU. Ex: amd64 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun cpuArchitecture(cpuArchitecture: String?) =
                    cpuArchitecture(JsonField.ofNullable(cpuArchitecture))

                /**
                 * Sets [Builder.cpuArchitecture] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cpuArchitecture] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun cpuArchitecture(cpuArchitecture: JsonField<String>) = apply {
                    this.cpuArchitecture = cpuArchitecture
                }

                /**
                 * The full url (including query params) of the current page Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun currentUrl(currentUrl: String?) = currentUrl(JsonField.ofNullable(currentUrl))

                /**
                 * Sets [Builder.currentUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currentUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currentUrl(currentUrl: JsonField<String>) = apply {
                    this.currentUrl = currentUrl
                }

                /**
                 * The DoubleClick Click ID. Ex: dclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun dclid(dclid: String?) = dclid(JsonField.ofNullable(dclid))

                /**
                 * Sets [Builder.dclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun dclid(dclid: JsonField<String>) = apply {
                    this.dclid = dclid
                }

                /**
                 * The model of the device. Ex: iPhone Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun deviceModel(deviceModel: String?) =
                    deviceModel(JsonField.ofNullable(deviceModel))

                /**
                 * Sets [Builder.deviceModel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deviceModel] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun deviceModel(deviceModel: JsonField<String>) = apply {
                    this.deviceModel = deviceModel
                }

                /**
                 * The type of device the user is using. Ex: mobile Leading and trailing whitespace
                 * is removed before validation.
                 */
                fun deviceType(deviceType: String?) = deviceType(JsonField.ofNullable(deviceType))

                /**
                 * Sets [Builder.deviceType] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deviceType] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun deviceType(deviceType: JsonField<String>) = apply {
                    this.deviceType = deviceType
                }

                /**
                 * The vendor of the device. Ex: Apple Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun deviceVendor(deviceVendor: String?) =
                    deviceVendor(JsonField.ofNullable(deviceVendor))

                /**
                 * Sets [Builder.deviceVendor] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deviceVendor] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun deviceVendor(deviceVendor: JsonField<String>) = apply {
                    this.deviceVendor = deviceVendor
                }

                /**
                 * The time in milliseconds since the previous event on this page, or since the web
                 * SDK loaded for the first event. Restarts when a hidden tab becomes visible again.
                 */
                fun duration(duration: Double?) = duration(JsonField.ofNullable(duration))

                /**
                 * Alias for [Builder.duration].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun duration(duration: Double) = duration(duration as Double?)

                /**
                 * Sets [Builder.duration] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.duration] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun duration(duration: JsonField<Double>) = apply {
                    this.duration = duration
                }

                /**
                 * The browser's encoding. Ex: UTF-8 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun encoding(encoding: String?) = encoding(JsonField.ofNullable(encoding))

                /**
                 * Sets [Builder.encoding] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.encoding] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun encoding(encoding: JsonField<String>) = apply {
                    this.encoding = encoding
                }

                /**
                 * The name of the browser engine. Ex: Blink Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun engineName(engineName: String?) = engineName(JsonField.ofNullable(engineName))

                /**
                 * Sets [Builder.engineName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.engineName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun engineName(engineName: JsonField<String>) = apply {
                    this.engineName = engineName
                }

                /**
                 * The version of the browser engine. Ex: 114.0 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun engineVersion(engineVersion: String?) =
                    engineVersion(JsonField.ofNullable(engineVersion))

                /**
                 * Sets [Builder.engineVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.engineVersion] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun engineVersion(engineVersion: JsonField<String>) = apply {
                    this.engineVersion = engineVersion
                }

                /**
                 * The Pinterest Click ID. Ex: epik456 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun epik(epik: String?) = epik(JsonField.ofNullable(epik))

                /**
                 * Sets [Builder.epik] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.epik] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun epik(epik: JsonField<String>) = apply {
                    this.epik = epik
                }

                /**
                 * Facebook Click ID with prefix format for Conversions API tracking. Ex:
                 * fb.1.1554763741205.AbCdEfGhIjKlMnOpQrStUvWxYz1234567890 Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun fbc(fbc: String?) = fbc(JsonField.ofNullable(fbc))

                /**
                 * Sets [Builder.fbc] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbc] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fbc(fbc: JsonField<String>) = apply {
                    this.fbc = fbc
                }

                /**
                 * Raw Facebook Click ID query parameter without prefix from ad clicks. Ex:
                 * AbCdEfGhIjKlMnOpQrStUvWxYz1234567890 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun fbclid(fbclid: String?) = fbclid(JsonField.ofNullable(fbclid))

                /**
                 * Sets [Builder.fbclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fbclid(fbclid: JsonField<String>) = apply {
                    this.fbclid = fbclid
                }

                /**
                 * Facebook Browser ID parameter for identifying browsers and attributing events.
                 * Ex: fb.1.1554763741205.1098115397 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun fbp(fbp: String?) = fbp(JsonField.ofNullable(fbp))

                /**
                 * Sets [Builder.fbp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbp] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fbp(fbp: JsonField<String>) = apply {
                    this.fbp = fbp
                }

                /** Deprecated */
                fun fv(fv: Boolean?) = fv(JsonField.ofNullable(fv))

                /**
                 * Alias for [Builder.fv].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun fv(fv: Boolean) = fv(fv as Boolean?)

                /**
                 * Sets [Builder.fv] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fv] with a well-typed [Boolean] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fv(fv: JsonField<Boolean>) = apply {
                    this.fv = fv
                }

                /**
                 * The Google Ads campaign id that Google auto-tagging appends to ad clicks. Ex:
                 * 21780011223 Non-string input is converted to text before validation; clients
                 * should send a string. Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun gadCampaignid(gadCampaignid: String?) =
                    gadCampaignid(JsonField.ofNullable(gadCampaignid))

                /**
                 * Sets [Builder.gadCampaignid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gadCampaignid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gadCampaignid(gadCampaignid: JsonField<String>) = apply {
                    this.gadCampaignid = gadCampaignid
                }

                /**
                 * The Google Ad Source. Ex: google Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun gadSource(gadSource: String?) = gadSource(JsonField.ofNullable(gadSource))

                /**
                 * Sets [Builder.gadSource] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gadSource] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gadSource(gadSource: JsonField<String>) = apply {
                    this.gadSource = gadSource
                }

                /**
                 * The Google Braid ID. Ex: gbraid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun gbraid(gbraid: String?) = gbraid(JsonField.ofNullable(gbraid))

                /**
                 * Sets [Builder.gbraid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gbraid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gbraid(gbraid: JsonField<String>) = apply {
                    this.gbraid = gbraid
                }

                /**
                 * The Growth Channel tracking ID, captured from the `gc_ref_id` URL parameter.
                 * Advertisers add `?gc_ref_id={TRACKING_ID}` to their Growth Channel landing URLs.
                 * Sent as `ref_id` on Growth Channel postbacks. Ex: gc_ref_abc123 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun gcRefId(gcRefId: String?) = gcRefId(JsonField.ofNullable(gcRefId))

                /**
                 * Sets [Builder.gcRefId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gcRefId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gcRefId(gcRefId: JsonField<String>) = apply {
                    this.gcRefId = gcRefId
                }

                /**
                 * The Google Click ID. Ex: gclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun gclid(gclid: String?) = gclid(JsonField.ofNullable(gclid))

                /**
                 * Sets [Builder.gclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun gclid(gclid: JsonField<String>) = apply {
                    this.gclid = gclid
                }

                /**
                 * The Gravity attribution ID, captured from the `graid` URL parameter on the
                 * landing page. Gravity resolves it to the campaign, publisher, and ad IDs
                 * server-side. Ex: graid-abc123 Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun graid(graid: String?) = graid(JsonField.ofNullable(graid))

                /**
                 * Sets [Builder.graid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.graid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun graid(graid: JsonField<String>) = apply {
                    this.graid = graid
                }

                /**
                 * The Gravity click ID, captured from the `grclid` URL parameter that Gravity
                 * (trygravity.com) appends to ad click-through URLs on the landing page. Ex:
                 * grclid-abc123 Leading and trailing whitespace is removed before validation.
                 */
                fun grclid(grclid: String?) = grclid(JsonField.ofNullable(grclid))

                /**
                 * Sets [Builder.grclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.grclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun grclid(grclid: JsonField<String>) = apply {
                    this.grclid = grclid
                }

                /**
                 * The host of the current page. Ex: example.com Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun host(host: String?) = host(JsonField.ofNullable(host))

                /**
                 * Sets [Builder.host] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.host] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun host(host: JsonField<String>) = apply {
                    this.host = host
                }

                /** Whether the user is in an iframe. Ex: true */
                fun iframe(iframe: Boolean?) = iframe(JsonField.ofNullable(iframe))

                /**
                 * Alias for [Builder.iframe].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun iframe(iframe: Boolean) = iframe(iframe as Boolean?)

                /**
                 * Sets [Builder.iframe] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.iframe] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun iframe(iframe: JsonField<Boolean>) = apply {
                    this.iframe = iframe
                }

                /**
                 * The Impact Click ID reference. Ex: im_ref123 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun imRef(imRef: String?) = imRef(JsonField.ofNullable(imRef))

                /**
                 * Sets [Builder.imRef] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.imRef] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun imRef(imRef: JsonField<String>) = apply {
                    this.imRef = imRef
                }

                /**
                 * The IP address of the user. Ex: 127.0.0.1 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun ip(ip: String?) = ip(JsonField.ofNullable(ip))

                /**
                 * Sets [Builder.ip] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ip] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun ip(ip: JsonField<String>) = apply {
                    this.ip = ip
                }

                /**
                 * The Impact Click ID. Ex: irclickid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun irclickid(irclickid: String?) = irclickid(JsonField.ofNullable(irclickid))

                /**
                 * Sets [Builder.irclickid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.irclickid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun irclickid(irclickid: JsonField<String>) = apply {
                    this.irclickid = irclickid
                }

                /** Any JSON value: string, number, boolean, array, object, or null. */
                fun isBot(isBot: IsBot?) = isBot(JsonField.ofNullable(isBot))

                /**
                 * Sets [Builder.isBot] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isBot] with a well-typed [IsBot] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun isBot(isBot: JsonField<IsBot>) = apply {
                    this.isBot = isBot
                }

                /** Alias for calling [isBot] with `IsBot.ofString(string)`. */
                fun isBot(string: String) = isBot(IsBot.ofString(string))

                /** Alias for calling [isBot] with `IsBot.ofDouble(double)`. */
                fun isBot(double: Double) = isBot(IsBot.ofDouble(double))

                /** Alias for calling [isBot] with `IsBot.ofBoolean(boolean)`. */
                fun isBot(boolean: Boolean) = isBot(IsBot.ofBoolean(boolean))

                /** Alias for calling [isBot] with `IsBot.ofJsonValues(jsonValues)`. */
                fun isBotOfJsonValues(jsonValues: List<JsonValue>) =
                    isBot(IsBot.ofJsonValues(jsonValues))

                /** Alias for calling [isBot] with `IsBot.ofUnionMember4(unionMember4)`. */
                fun isBot(unionMember4: IsBot.UnionMember4) =
                    isBot(IsBot.ofUnionMember4(unionMember4))

                /**
                 * The Katalys offer ID. The Web SDK stores the `offer_id` landing-page parameter
                 * under this name only when the link also carries `publisher_id`. Ex: 1001 Leading
                 * and trailing whitespace is removed before validation.
                 */
                fun katalysOfferId(katalysOfferId: String?) =
                    katalysOfferId(JsonField.ofNullable(katalysOfferId))

                /**
                 * Sets [Builder.katalysOfferId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysOfferId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun katalysOfferId(katalysOfferId: JsonField<String>) = apply {
                    this.katalysOfferId = katalysOfferId
                }

                /**
                 * The Katalys publisher (affiliate) ID, captured from the `publisher_id`
                 * landing-page parameter on Katalys links. Sent to Katalys as `aff_id`. Ex: 2002
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun katalysPublisherId(katalysPublisherId: String?) =
                    katalysPublisherId(JsonField.ofNullable(katalysPublisherId))

                /**
                 * Sets [Builder.katalysPublisherId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysPublisherId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun katalysPublisherId(katalysPublisherId: JsonField<String>) = apply {
                    this.katalysPublisherId = katalysPublisherId
                }

                /**
                 * The Katalys click (transaction) ID. The Web SDK stores the `transaction_id`
                 * landing-page parameter under this name only when the link also carries
                 * `publisher_id`, so another network's `transaction_id` is not captured. Ex:
                 * ka_tx_abc123 Leading and trailing whitespace is removed before validation.
                 */
                fun katalysTransactionId(katalysTransactionId: String?) =
                    katalysTransactionId(JsonField.ofNullable(katalysTransactionId))

                /**
                 * Sets [Builder.katalysTransactionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysTransactionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun katalysTransactionId(katalysTransactionId: JsonField<String>) = apply {
                    this.katalysTransactionId = katalysTransactionId
                }

                /**
                 * The LinkedIn Click ID. Ex: li_fat_id123 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun liFatId(liFatId: String?) = liFatId(JsonField.ofNullable(liFatId))

                /**
                 * Sets [Builder.liFatId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.liFatId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun liFatId(liFatId: JsonField<String>) = apply {
                    this.liFatId = liFatId
                }

                /**
                 * The Microsoft Click ID. Ex: msclkid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun msclkid(msclkid: String?) = msclkid(JsonField.ofNullable(msclkid))

                /**
                 * Sets [Builder.msclkid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.msclkid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun msclkid(msclkid: JsonField<String>) = apply {
                    this.msclkid = msclkid
                }

                /**
                 * The NextDoor Click ID. Ex: ndclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun ndclid(ndclid: String?) = ndclid(JsonField.ofNullable(ndclid))

                /**
                 * Sets [Builder.ndclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ndclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ndclid(ndclid: JsonField<String>) = apply {
                    this.ndclid = ndclid
                }

                /** Deprecated */
                fun newS(newS: Boolean?) = newS(JsonField.ofNullable(newS))

                /**
                 * Alias for [Builder.newS].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun newS(newS: Boolean) = newS(newS as Boolean?)

                /**
                 * Sets [Builder.newS] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.newS] with a well-typed [Boolean] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun newS(newS: JsonField<Boolean>) = apply {
                    this.newS = newS
                }

                /**
                 * The Outbrain click ID, captured from the `ob_click_id` URL parameter (Outbrain
                 * `{{ob_click_id}}` macro) on the landing page. Ex: ob_click_abc123 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun obClickId(obClickId: String?) = obClickId(JsonField.ofNullable(obClickId))

                /**
                 * Sets [Builder.obClickId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.obClickId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun obClickId(obClickId: JsonField<String>) = apply {
                    this.obClickId = obClickId
                }

                /**
                 * The OpenAI Ads privacy-preserving reference, captured from the `oppref` URL
                 * parameter on landing pages (the OpenAI Pixel also stores it in a `__oppref`
                 * cookie). Sent to OpenAI Ads on Conversions API events for attribution. Ex:
                 * oppref_abc Leading and trailing whitespace is removed before validation.
                 */
                fun oppref(oppref: String?) = oppref(JsonField.ofNullable(oppref))

                /**
                 * Sets [Builder.oppref] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.oppref] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun oppref(oppref: JsonField<String>) = apply {
                    this.oppref = oppref
                }

                /**
                 * The name of the operating system. Ex: Windows Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun osName(osName: String?) = osName(JsonField.ofNullable(osName))

                /**
                 * Sets [Builder.osName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.osName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun osName(osName: JsonField<String>) = apply {
                    this.osName = osName
                }

                /**
                 * The version of the operating system. Ex: 10.0 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun osVersion(osVersion: String?) = osVersion(JsonField.ofNullable(osVersion))

                /**
                 * Sets [Builder.osVersion] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.osVersion] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun osVersion(osVersion: JsonField<String>) = apply {
                    this.osVersion = osVersion
                }

                /**
                 * The Ours ad tag from the ours_ad query parameter, as platform.campaign.adset.ad.
                 * Ex: meta.120210.120211.120212 Non-string input is converted to text before
                 * validation; clients should send a string. Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun oursAd(oursAd: String?) = oursAd(JsonField.ofNullable(oursAd))

                /**
                 * Sets [Builder.oursAd] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.oursAd] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun oursAd(oursAd: JsonField<String>) = apply {
                    this.oursAd = oursAd
                }

                /** A random set of numbers for the page load */
                fun pageHash(pageHash: Double?) = pageHash(JsonField.ofNullable(pageHash))

                /**
                 * Alias for [Builder.pageHash].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun pageHash(pageHash: Double) = pageHash(pageHash as Double?)

                /**
                 * Sets [Builder.pageHash] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageHash] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pageHash(pageHash: JsonField<Double>) = apply {
                    this.pageHash = pageHash
                }

                /**
                 * The pathname of the current page. Ex: /home Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun pathname(pathname: String?) = pathname(JsonField.ofNullable(pathname))

                /**
                 * Sets [Builder.pathname] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pathname] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pathname(pathname: JsonField<String>) = apply {
                    this.pathname = pathname
                }

                /**
                 * The Quora Click ID. Ex: qclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun qclid(qclid: String?) = qclid(JsonField.ofNullable(qclid))

                /**
                 * Sets [Builder.qclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.qclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun qclid(qclid: JsonField<String>) = apply {
                    this.qclid = qclid
                }

                /**
                 * The Reddit Click ID. Ex: rdt_cid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun rdtCid(rdtCid: String?) = rdtCid(JsonField.ofNullable(rdtCid))

                /**
                 * Sets [Builder.rdtCid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.rdtCid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun rdtCid(rdtCid: JsonField<String>) = apply {
                    this.rdtCid = rdtCid
                }

                /** The time an Ours server received the event, in ISO 8601 UTC */
                fun receivedAt(receivedAt: String?) = receivedAt(JsonField.ofNullable(receivedAt))

                /**
                 * Sets [Builder.receivedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.receivedAt] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun receivedAt(receivedAt: JsonField<String>) = apply {
                    this.receivedAt = receivedAt
                }

                /**
                 * The referrer URL of the current page Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun referrer(referrer: String?) = referrer(JsonField.ofNullable(referrer))

                /**
                 * Sets [Builder.referrer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referrer] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun referrer(referrer: JsonField<String>) = apply {
                    this.referrer = referrer
                }

                /**
                 * The referring domain of the current page Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun referringDomain(referringDomain: String?) =
                    referringDomain(JsonField.ofNullable(referringDomain))

                /**
                 * Sets [Builder.referringDomain] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referringDomain] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun referringDomain(referringDomain: JsonField<String>) = apply {
                    this.referringDomain = referringDomain
                }

                /**
                 * The Renshu click ID. The Web SDK stores the `uid` landing-page parameter under
                 * this name. Sent as `uid` on Renshu postbacks. Ex: rs_click_abc123 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun renshuUid(renshuUid: String?) = renshuUid(JsonField.ofNullable(renshuUid))

                /**
                 * Sets [Builder.renshuUid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.renshuUid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun renshuUid(renshuUid: JsonField<String>) = apply {
                    this.renshuUid = renshuUid
                }

                /**
                 * The StackAdapt Tracking ID. Ex: sacid123 Leading and trailing whitespace is
                 * removed before validation.
                 */
                fun sacid(sacid: String?) = sacid(JsonField.ofNullable(sacid))

                /**
                 * Sets [Builder.sacid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sacid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sacid(sacid: JsonField<String>) = apply {
                    this.sacid = sacid
                }

                /**
                 * The Snapchat Click ID. Ex: sccid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun sccid(sccid: String?) = sccid(JsonField.ofNullable(sccid))

                /**
                 * Sets [Builder.sccid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sccid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sccid(sccid: JsonField<String>) = apply {
                    this.sccid = sccid
                }

                /** The height of the screen. Ex: 1080 */
                fun screenHeight(screenHeight: Double?) =
                    screenHeight(JsonField.ofNullable(screenHeight))

                /**
                 * Alias for [Builder.screenHeight].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun screenHeight(screenHeight: Double) = screenHeight(screenHeight as Double?)

                /**
                 * Sets [Builder.screenHeight] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.screenHeight] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun screenHeight(screenHeight: JsonField<Double>) = apply {
                    this.screenHeight = screenHeight
                }

                /** The width of the screen. Ex: 1920 */
                fun screenWidth(screenWidth: Double?) =
                    screenWidth(JsonField.ofNullable(screenWidth))

                /**
                 * Alias for [Builder.screenWidth].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun screenWidth(screenWidth: Double) = screenWidth(screenWidth as Double?)

                /**
                 * Sets [Builder.screenWidth] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.screenWidth] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun screenWidth(screenWidth: JsonField<Double>) = apply {
                    this.screenWidth = screenWidth
                }

                /** The number of sessions the user has had. Ex: 3 */
                fun sessionCount(sessionCount: Double?) =
                    sessionCount(JsonField.ofNullable(sessionCount))

                /**
                 * Alias for [Builder.sessionCount].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun sessionCount(sessionCount: Double) = sessionCount(sessionCount as Double?)

                /**
                 * Sets [Builder.sessionCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sessionCount] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sessionCount(sessionCount: JsonField<Double>) = apply {
                    this.sessionCount = sessionCount
                }

                /**
                 * The session ID as assigned automatically by the web SDK. This is required for
                 * session replay Leading and trailing whitespace is removed before validation.
                 */
                fun sid(sid: String?) = sid(JsonField.ofNullable(sid))

                /**
                 * Sets [Builder.sid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sid(sid: JsonField<String>) = apply {
                    this.sid = sid
                }

                /**
                 * The screen resolution as width x height in pixels. Ex: 1920x1080 Leading and
                 * trailing whitespace is removed before validation.
                 */
                fun sr(sr: String?) = sr(JsonField.ofNullable(sr))

                /**
                 * Sets [Builder.sr] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sr] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sr(sr: JsonField<String>) = apply {
                    this.sr = sr
                }

                /**
                 * The title of the current page Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun title(title: String?) = title(JsonField.ofNullable(title))

                /**
                 * Sets [Builder.title] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.title] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun title(title: JsonField<String>) = apply {
                    this.title = title
                }

                /**
                 * The TikTok Click ID. Ex: ttclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun ttclid(ttclid: String?) = ttclid(JsonField.ofNullable(ttclid))

                /**
                 * Sets [Builder.ttclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ttclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ttclid(ttclid: JsonField<String>) = apply {
                    this.ttclid = ttclid
                }

                /**
                 * The Trade Desk impression ID, captured from a configured ttd_impression_id URL
                 * parameter using the %%TTD_IMPRESSIONID%% creative macro. Sent as imp on
                 * conversions. Leading and trailing whitespace is removed before validation.
                 */
                fun ttdImpressionId(ttdImpressionId: String?) =
                    ttdImpressionId(JsonField.ofNullable(ttdImpressionId))

                /**
                 * Sets [Builder.ttdImpressionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ttdImpressionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun ttdImpressionId(ttdImpressionId: JsonField<String>) = apply {
                    this.ttdImpressionId = ttdImpressionId
                }

                /**
                 * The Twitter Click ID. Ex: twclid123 Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun twclid(twclid: String?) = twclid(JsonField.ofNullable(twclid))

                /**
                 * Sets [Builder.twclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.twclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun twclid(twclid: JsonField<String>) = apply {
                    this.twclid = twclid
                }

                /**
                 * The browser brands and full versions from User-Agent Client Hints, as
                 * brand;version pairs separated by |. Leading and trailing whitespace is removed
                 * before validation.
                 */
                fun uafvl(uafvl: String?) = uafvl(JsonField.ofNullable(uafvl))

                /**
                 * Sets [Builder.uafvl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.uafvl] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun uafvl(uafvl: JsonField<String>) = apply {
                    this.uafvl = uafvl
                }

                /**
                 * The user agent of the browser Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun userAgent(userAgent: String?) = userAgent(JsonField.ofNullable(userAgent))

                /**
                 * Sets [Builder.userAgent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.userAgent] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun userAgent(userAgent: JsonField<String>) = apply {
                    this.userAgent = userAgent
                }

                /**
                 * The UTM Campaign. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmCampaign(utmCampaign: String?) =
                    utmCampaign(JsonField.ofNullable(utmCampaign))

                /**
                 * Sets [Builder.utmCampaign] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmCampaign] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmCampaign(utmCampaign: JsonField<String>) = apply {
                    this.utmCampaign = utmCampaign
                }

                /**
                 * The UTM Content. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmContent(utmContent: String?) = utmContent(JsonField.ofNullable(utmContent))

                /**
                 * Sets [Builder.utmContent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmContent] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmContent(utmContent: JsonField<String>) = apply {
                    this.utmContent = utmContent
                }

                /**
                 * The UTM ID. The web SDK automatically captures this from the query params.
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun utmId(utmId: String?) = utmId(JsonField.ofNullable(utmId))

                /**
                 * Sets [Builder.utmId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmId] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun utmId(utmId: JsonField<String>) = apply {
                    this.utmId = utmId
                }

                /**
                 * The UTM Medium. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmMedium(utmMedium: String?) = utmMedium(JsonField.ofNullable(utmMedium))

                /**
                 * Sets [Builder.utmMedium] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmMedium] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmMedium(utmMedium: JsonField<String>) = apply {
                    this.utmMedium = utmMedium
                }

                /**
                 * The UTM Name. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmName(utmName: String?) = utmName(JsonField.ofNullable(utmName))

                /**
                 * Sets [Builder.utmName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmName(utmName: JsonField<String>) = apply {
                    this.utmName = utmName
                }

                /**
                 * The UTM Source. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmSource(utmSource: String?) = utmSource(JsonField.ofNullable(utmSource))

                /**
                 * Sets [Builder.utmSource] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmSource] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmSource(utmSource: JsonField<String>) = apply {
                    this.utmSource = utmSource
                }

                /**
                 * The UTM Term. The web SDK automatically captures this from the query params.
                 * Leading and trailing whitespace is removed before validation.
                 */
                fun utmTerm(utmTerm: String?) = utmTerm(JsonField.ofNullable(utmTerm))

                /**
                 * Sets [Builder.utmTerm] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmTerm] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmTerm(utmTerm: JsonField<String>) = apply {
                    this.utmTerm = utmTerm
                }

                /**
                 * The SDK version (e.g., web SDK or ingest-sdk-* via generated SDK headers) Leading
                 * and trailing whitespace is removed before validation.
                 */
                fun version(version: String?) = version(JsonField.ofNullable(version))

                /**
                 * Sets [Builder.version] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.version] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun version(version: JsonField<String>) = apply {
                    this.version = version
                }

                /**
                 * The Viant (Adelphic) Click ID, captured from the `viant_click_id` URL parameter
                 * (Viant `${ADELPHIC_CLICKID}` macro). Sent as `xid` on Viant postbacks. Ex:
                 * viant_click_abc123 Leading and trailing whitespace is removed before validation.
                 */
                fun viantClickId(viantClickId: String?) =
                    viantClickId(JsonField.ofNullable(viantClickId))

                /**
                 * Sets [Builder.viantClickId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.viantClickId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun viantClickId(viantClickId: JsonField<String>) = apply {
                    this.viantClickId = viantClickId
                }

                /**
                 * The Viant (Adelphic) Impression ID, captured from the `viant_impression_id` URL
                 * parameter (Viant `${ADELPHIC_IMPRESSIONID}` macro). Sent as `imp_id` on Viant
                 * postbacks for post-view attribution. Ex: viant_imp_abc123 Leading and trailing
                 * whitespace is removed before validation.
                 */
                fun viantImpressionId(viantImpressionId: String?) =
                    viantImpressionId(JsonField.ofNullable(viantImpressionId))

                /**
                 * Sets [Builder.viantImpressionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.viantImpressionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun viantImpressionId(viantImpressionId: JsonField<String>) = apply {
                    this.viantImpressionId = viantImpressionId
                }

                /**
                 * The WBRAID Identifier. The web SDK automatically captures this from the query
                 * params. Leading and trailing whitespace is removed before validation.
                 */
                fun wbraid(wbraid: String?) = wbraid(JsonField.ofNullable(wbraid))

                /**
                 * Sets [Builder.wbraid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.wbraid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun wbraid(wbraid: JsonField<String>) = apply {
                    this.wbraid = wbraid
                }

                /** Whether the user is in a webview. Ex: true */
                fun webview(webview: Boolean?) = webview(JsonField.ofNullable(webview))

                /**
                 * Alias for [Builder.webview].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun webview(webview: Boolean) = webview(webview as Boolean?)

                /**
                 * Sets [Builder.webview] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.webview] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun webview(webview: JsonField<Boolean>) = apply {
                    this.webview = webview
                }

                /** The Yelp Click ID from the landing URL, sent unchanged and unhashed. */
                fun ylpcid(ylpcid: String?) = ylpcid(JsonField.ofNullable(ylpcid))

                /**
                 * Sets [Builder.ylpcid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ylpcid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ylpcid(ylpcid: JsonField<String>) = apply {
                    this.ylpcid = ylpcid
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [DefaultProperties].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): DefaultProperties =
                    DefaultProperties(
                        _efTransactionId,
                        activeDuration,
                        adId,
                        adTouchAdId,
                        adTouchAdsetId,
                        adTouchCampaignId,
                        adTouchPlatform,
                        adTouchSource,
                        adct,
                        admitadUid,
                        adsetId,
                        affiliatlyV3,
                        alart,
                        aleid,
                        axwrt,
                        basisCid,
                        beeswaxAuctionId,
                        browserLanguage,
                        browserName,
                        browserVersion,
                        campaignId,
                        clickid,
                        clid,
                        cpuArchitecture,
                        currentUrl,
                        dclid,
                        deviceModel,
                        deviceType,
                        deviceVendor,
                        duration,
                        encoding,
                        engineName,
                        engineVersion,
                        epik,
                        fbc,
                        fbclid,
                        fbp,
                        fv,
                        gadCampaignid,
                        gadSource,
                        gbraid,
                        gcRefId,
                        gclid,
                        graid,
                        grclid,
                        host,
                        iframe,
                        imRef,
                        ip,
                        irclickid,
                        isBot,
                        katalysOfferId,
                        katalysPublisherId,
                        katalysTransactionId,
                        liFatId,
                        msclkid,
                        ndclid,
                        newS,
                        obClickId,
                        oppref,
                        osName,
                        osVersion,
                        oursAd,
                        pageHash,
                        pathname,
                        qclid,
                        rdtCid,
                        receivedAt,
                        referrer,
                        referringDomain,
                        renshuUid,
                        sacid,
                        sccid,
                        screenHeight,
                        screenWidth,
                        sessionCount,
                        sid,
                        sr,
                        title,
                        ttclid,
                        ttdImpressionId,
                        twclid,
                        uafvl,
                        userAgent,
                        utmCampaign,
                        utmContent,
                        utmId,
                        utmMedium,
                        utmName,
                        utmSource,
                        utmTerm,
                        version,
                        viantClickId,
                        viantImpressionId,
                        wbraid,
                        webview,
                        ylpcid,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): DefaultProperties = apply {
                if (validated) {
                    return@apply
                }

                _efTransactionId()
                activeDuration()
                adId()
                adTouchAdId()
                adTouchAdsetId()
                adTouchCampaignId()
                adTouchPlatform()
                adTouchSource()
                adct()
                admitadUid()
                adsetId()
                affiliatlyV3()
                alart()
                aleid()
                axwrt()
                basisCid()
                beeswaxAuctionId()
                browserLanguage()
                browserName()
                browserVersion()
                campaignId()
                clickid()
                clid()
                cpuArchitecture()
                currentUrl()
                dclid()
                deviceModel()
                deviceType()
                deviceVendor()
                duration()
                encoding()
                engineName()
                engineVersion()
                epik()
                fbc()
                fbclid()
                fbp()
                fv()
                gadCampaignid()
                gadSource()
                gbraid()
                gcRefId()
                gclid()
                graid()
                grclid()
                host()
                iframe()
                imRef()
                ip()
                irclickid()
                isBot()?.validate()
                katalysOfferId()
                katalysPublisherId()
                katalysTransactionId()
                liFatId()
                msclkid()
                ndclid()
                newS()
                obClickId()
                oppref()
                osName()
                osVersion()
                oursAd()
                pageHash()
                pathname()
                qclid()
                rdtCid()
                receivedAt()
                referrer()
                referringDomain()
                renshuUid()
                sacid()
                sccid()
                screenHeight()
                screenWidth()
                sessionCount()
                sid()
                sr()
                title()
                ttclid()
                ttdImpressionId()
                twclid()
                uafvl()
                userAgent()
                utmCampaign()
                utmContent()
                utmId()
                utmMedium()
                utmName()
                utmSource()
                utmTerm()
                version()
                viantClickId()
                viantImpressionId()
                wbraid()
                webview()
                ylpcid()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OursPrivacyInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (_efTransactionId.asKnown() == null) 0 else 1) +
                    (if (activeDuration.asKnown() == null) 0 else 1) +
                    (if (adId.asKnown() == null) 0 else 1) +
                    (if (adTouchAdId.asKnown() == null) 0 else 1) +
                    (if (adTouchAdsetId.asKnown() == null) 0 else 1) +
                    (if (adTouchCampaignId.asKnown() == null) 0 else 1) +
                    (if (adTouchPlatform.asKnown() == null) 0 else 1) +
                    (if (adTouchSource.asKnown() == null) 0 else 1) +
                    (if (adct.asKnown() == null) 0 else 1) +
                    (if (admitadUid.asKnown() == null) 0 else 1) +
                    (if (adsetId.asKnown() == null) 0 else 1) +
                    (if (affiliatlyV3.asKnown() == null) 0 else 1) +
                    (if (alart.asKnown() == null) 0 else 1) +
                    (if (aleid.asKnown() == null) 0 else 1) +
                    (if (axwrt.asKnown() == null) 0 else 1) +
                    (if (basisCid.asKnown() == null) 0 else 1) +
                    (if (beeswaxAuctionId.asKnown() == null) 0 else 1) +
                    (if (browserLanguage.asKnown() == null) 0 else 1) +
                    (if (browserName.asKnown() == null) 0 else 1) +
                    (if (browserVersion.asKnown() == null) 0 else 1) +
                    (if (campaignId.asKnown() == null) 0 else 1) +
                    (if (clickid.asKnown() == null) 0 else 1) +
                    (if (clid.asKnown() == null) 0 else 1) +
                    (if (cpuArchitecture.asKnown() == null) 0 else 1) +
                    (if (currentUrl.asKnown() == null) 0 else 1) +
                    (if (dclid.asKnown() == null) 0 else 1) +
                    (if (deviceModel.asKnown() == null) 0 else 1) +
                    (if (deviceType.asKnown() == null) 0 else 1) +
                    (if (deviceVendor.asKnown() == null) 0 else 1) +
                    (if (duration.asKnown() == null) 0 else 1) +
                    (if (encoding.asKnown() == null) 0 else 1) +
                    (if (engineName.asKnown() == null) 0 else 1) +
                    (if (engineVersion.asKnown() == null) 0 else 1) +
                    (if (epik.asKnown() == null) 0 else 1) +
                    (if (fbc.asKnown() == null) 0 else 1) +
                    (if (fbclid.asKnown() == null) 0 else 1) +
                    (if (fbp.asKnown() == null) 0 else 1) +
                    (if (fv.asKnown() == null) 0 else 1) +
                    (if (gadCampaignid.asKnown() == null) 0 else 1) +
                    (if (gadSource.asKnown() == null) 0 else 1) +
                    (if (gbraid.asKnown() == null) 0 else 1) +
                    (if (gcRefId.asKnown() == null) 0 else 1) +
                    (if (gclid.asKnown() == null) 0 else 1) +
                    (if (graid.asKnown() == null) 0 else 1) +
                    (if (grclid.asKnown() == null) 0 else 1) +
                    (if (host.asKnown() == null) 0 else 1) +
                    (if (iframe.asKnown() == null) 0 else 1) +
                    (if (imRef.asKnown() == null) 0 else 1) +
                    (if (ip.asKnown() == null) 0 else 1) +
                    (if (irclickid.asKnown() == null) 0 else 1) +
                    (isBot.asKnown()?.validity() ?: 0) +
                    (if (katalysOfferId.asKnown() == null) 0 else 1) +
                    (if (katalysPublisherId.asKnown() == null) 0 else 1) +
                    (if (katalysTransactionId.asKnown() == null) 0 else 1) +
                    (if (liFatId.asKnown() == null) 0 else 1) +
                    (if (msclkid.asKnown() == null) 0 else 1) +
                    (if (ndclid.asKnown() == null) 0 else 1) +
                    (if (newS.asKnown() == null) 0 else 1) +
                    (if (obClickId.asKnown() == null) 0 else 1) +
                    (if (oppref.asKnown() == null) 0 else 1) +
                    (if (osName.asKnown() == null) 0 else 1) +
                    (if (osVersion.asKnown() == null) 0 else 1) +
                    (if (oursAd.asKnown() == null) 0 else 1) +
                    (if (pageHash.asKnown() == null) 0 else 1) +
                    (if (pathname.asKnown() == null) 0 else 1) +
                    (if (qclid.asKnown() == null) 0 else 1) +
                    (if (rdtCid.asKnown() == null) 0 else 1) +
                    (if (receivedAt.asKnown() == null) 0 else 1) +
                    (if (referrer.asKnown() == null) 0 else 1) +
                    (if (referringDomain.asKnown() == null) 0 else 1) +
                    (if (renshuUid.asKnown() == null) 0 else 1) +
                    (if (sacid.asKnown() == null) 0 else 1) +
                    (if (sccid.asKnown() == null) 0 else 1) +
                    (if (screenHeight.asKnown() == null) 0 else 1) +
                    (if (screenWidth.asKnown() == null) 0 else 1) +
                    (if (sessionCount.asKnown() == null) 0 else 1) +
                    (if (sid.asKnown() == null) 0 else 1) +
                    (if (sr.asKnown() == null) 0 else 1) +
                    (if (title.asKnown() == null) 0 else 1) +
                    (if (ttclid.asKnown() == null) 0 else 1) +
                    (if (ttdImpressionId.asKnown() == null) 0 else 1) +
                    (if (twclid.asKnown() == null) 0 else 1) +
                    (if (uafvl.asKnown() == null) 0 else 1) +
                    (if (userAgent.asKnown() == null) 0 else 1) +
                    (if (utmCampaign.asKnown() == null) 0 else 1) +
                    (if (utmContent.asKnown() == null) 0 else 1) +
                    (if (utmId.asKnown() == null) 0 else 1) +
                    (if (utmMedium.asKnown() == null) 0 else 1) +
                    (if (utmName.asKnown() == null) 0 else 1) +
                    (if (utmSource.asKnown() == null) 0 else 1) +
                    (if (utmTerm.asKnown() == null) 0 else 1) +
                    (if (version.asKnown() == null) 0 else 1) +
                    (if (viantClickId.asKnown() == null) 0 else 1) +
                    (if (viantImpressionId.asKnown() == null) 0 else 1) +
                    (if (wbraid.asKnown() == null) 0 else 1) +
                    (if (webview.asKnown() == null) 0 else 1) +
                    (if (ylpcid.asKnown() == null) 0 else 1)

            /** Any JSON value: string, number, boolean, array, object, or null. */
            @JsonDeserialize(using = IsBot.Deserializer::class)
            @JsonSerialize(using = IsBot.Serializer::class)
            class IsBot
            private constructor(
                private val string: String? = null,
                private val double: Double? = null,
                private val boolean: Boolean? = null,
                private val jsonValues: List<JsonValue>? = null,
                private val unionMember4: UnionMember4? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): String? = string

                fun double(): Double? = double

                fun boolean(): Boolean? = boolean

                fun jsonValues(): List<JsonValue>? = jsonValues

                fun unionMember4(): UnionMember4? = unionMember4

                fun isString(): Boolean = string != null

                fun isDouble(): Boolean = double != null

                fun isBoolean(): Boolean = boolean != null

                fun isJsonValues(): Boolean = jsonValues != null

                fun isUnionMember4(): Boolean = unionMember4 != null

                fun asString(): String = string.getOrThrow("string")

                fun asDouble(): Double = double.getOrThrow("double")

                fun asBoolean(): Boolean = boolean.getOrThrow("boolean")

                fun asJsonValues(): List<JsonValue> = jsonValues.getOrThrow("jsonValues")

                fun asUnionMember4(): UnionMember4 = unionMember4.getOrThrow("unionMember4")

                fun _json(): JsonValue? = _json

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```kotlin
                 * import com.oursprivacy.core.JsonValue
                 *
                 * val result: String? = isBot.accept(object : IsBot.Visitor<String?> {
                 *     override fun visitString(string: String): String? = string.toString()
                 *
                 *     // ...
                 *
                 *     override fun unknown(json: JsonValue?): String? {
                 *         // Or inspect the `json`.
                 *         return null
                 *     }
                 * })
                 * ```
                 *
                 * @throws OursPrivacyInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        double != null -> visitor.visitDouble(double)
                        boolean != null -> visitor.visitBoolean(boolean)
                        jsonValues != null -> visitor.visitJsonValues(jsonValues)
                        unionMember4 != null -> visitor.visitUnionMember4(unionMember4)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): IsBot = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitDouble(double: Double) {}

                            override fun visitBoolean(boolean: Boolean) {}

                            override fun visitJsonValues(jsonValues: List<JsonValue>) {}

                            override fun visitUnionMember4(unionMember4: UnionMember4) {
                                unionMember4.validate()
                            }
                        }
                    )
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    accept(
                        object : Visitor<Int> {
                            override fun visitString(string: String) = 1

                            override fun visitDouble(double: Double) = 1

                            override fun visitBoolean(boolean: Boolean) = 1

                            override fun visitJsonValues(jsonValues: List<JsonValue>) =
                                jsonValues.size

                            override fun visitUnionMember4(unionMember4: UnionMember4) =
                                unionMember4.validity()

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is IsBot &&
                        string == other.string &&
                        double == other.double &&
                        boolean == other.boolean &&
                        jsonValues == other.jsonValues &&
                        unionMember4 == other.unionMember4
                }

                override fun hashCode(): Int =
                    Objects.hash(string, double, boolean, jsonValues, unionMember4)

                override fun toString(): String =
                    when {
                        string != null -> "IsBot{string=$string}"
                        double != null -> "IsBot{double=$double}"
                        boolean != null -> "IsBot{boolean=$boolean}"
                        jsonValues != null -> "IsBot{jsonValues=$jsonValues}"
                        unionMember4 != null -> "IsBot{unionMember4=$unionMember4}"
                        _json != null -> "IsBot{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid IsBot")
                    }

                companion object {

                    fun ofString(string: String) = IsBot(string = string)

                    fun ofDouble(double: Double) = IsBot(double = double)

                    fun ofBoolean(boolean: Boolean) = IsBot(boolean = boolean)

                    fun ofJsonValues(jsonValues: List<JsonValue>) =
                        IsBot(jsonValues = jsonValues.toImmutable())

                    fun ofUnionMember4(unionMember4: UnionMember4) =
                        IsBot(unionMember4 = unionMember4)
                }

                /**
                 * An interface that defines how to map each variant of [IsBot] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T

                    fun visitDouble(double: Double): T

                    fun visitBoolean(boolean: Boolean): T

                    fun visitJsonValues(jsonValues: List<JsonValue>): T

                    fun visitUnionMember4(unionMember4: UnionMember4): T

                    /**
                     * Maps an unknown variant of [IsBot] to a value of type [T].
                     *
                     * An instance of [IsBot] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * @throws OursPrivacyInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OursPrivacyInvalidDataException("Unknown IsBot: $json")
                    }
                }

                internal class Deserializer : BaseDeserializer<IsBot>(IsBot::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): IsBot {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, jacksonTypeRef<UnionMember4>())?.let {
                                        IsBot(unionMember4 = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                        IsBot(string = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                        IsBot(double = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                                        IsBot(boolean = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<List<JsonValue>>())?.let {
                                        IsBot(jsonValues = it, _json = json)
                                    },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants.
                            0 -> IsBot(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<IsBot>(IsBot::class) {

                    override fun serialize(
                        value: IsBot,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.double != null -> generator.writeObject(value.double)
                            value.boolean != null -> generator.writeObject(value.boolean)
                            value.jsonValues != null -> generator.writeObject(value.jsonValues)
                            value.unionMember4 != null -> generator.writeObject(value.unionMember4)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid IsBot")
                        }
                    }
                }

                class UnionMember4
                @JsonCreator
                private constructor(
                    @com.fasterxml.jackson.annotation.JsonValue
                    private val additionalProperties: Map<String, JsonValue>
                ) {

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [UnionMember4].
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [UnionMember4]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(unionMember4: UnionMember4) = apply {
                            additionalProperties = unionMember4.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [UnionMember4].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): UnionMember4 = UnionMember4(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OursPrivacyInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): UnionMember4 = apply {
                        if (validated) {
                            return@apply
                        }

                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OursPrivacyInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is UnionMember4 &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "UnionMember4{additionalProperties=$additionalProperties}"
                }
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DefaultProperties &&
                    _efTransactionId == other._efTransactionId &&
                    activeDuration == other.activeDuration &&
                    adId == other.adId &&
                    adTouchAdId == other.adTouchAdId &&
                    adTouchAdsetId == other.adTouchAdsetId &&
                    adTouchCampaignId == other.adTouchCampaignId &&
                    adTouchPlatform == other.adTouchPlatform &&
                    adTouchSource == other.adTouchSource &&
                    adct == other.adct &&
                    admitadUid == other.admitadUid &&
                    adsetId == other.adsetId &&
                    affiliatlyV3 == other.affiliatlyV3 &&
                    alart == other.alart &&
                    aleid == other.aleid &&
                    axwrt == other.axwrt &&
                    basisCid == other.basisCid &&
                    beeswaxAuctionId == other.beeswaxAuctionId &&
                    browserLanguage == other.browserLanguage &&
                    browserName == other.browserName &&
                    browserVersion == other.browserVersion &&
                    campaignId == other.campaignId &&
                    clickid == other.clickid &&
                    clid == other.clid &&
                    cpuArchitecture == other.cpuArchitecture &&
                    currentUrl == other.currentUrl &&
                    dclid == other.dclid &&
                    deviceModel == other.deviceModel &&
                    deviceType == other.deviceType &&
                    deviceVendor == other.deviceVendor &&
                    duration == other.duration &&
                    encoding == other.encoding &&
                    engineName == other.engineName &&
                    engineVersion == other.engineVersion &&
                    epik == other.epik &&
                    fbc == other.fbc &&
                    fbclid == other.fbclid &&
                    fbp == other.fbp &&
                    fv == other.fv &&
                    gadCampaignid == other.gadCampaignid &&
                    gadSource == other.gadSource &&
                    gbraid == other.gbraid &&
                    gcRefId == other.gcRefId &&
                    gclid == other.gclid &&
                    graid == other.graid &&
                    grclid == other.grclid &&
                    host == other.host &&
                    iframe == other.iframe &&
                    imRef == other.imRef &&
                    ip == other.ip &&
                    irclickid == other.irclickid &&
                    isBot == other.isBot &&
                    katalysOfferId == other.katalysOfferId &&
                    katalysPublisherId == other.katalysPublisherId &&
                    katalysTransactionId == other.katalysTransactionId &&
                    liFatId == other.liFatId &&
                    msclkid == other.msclkid &&
                    ndclid == other.ndclid &&
                    newS == other.newS &&
                    obClickId == other.obClickId &&
                    oppref == other.oppref &&
                    osName == other.osName &&
                    osVersion == other.osVersion &&
                    oursAd == other.oursAd &&
                    pageHash == other.pageHash &&
                    pathname == other.pathname &&
                    qclid == other.qclid &&
                    rdtCid == other.rdtCid &&
                    receivedAt == other.receivedAt &&
                    referrer == other.referrer &&
                    referringDomain == other.referringDomain &&
                    renshuUid == other.renshuUid &&
                    sacid == other.sacid &&
                    sccid == other.sccid &&
                    screenHeight == other.screenHeight &&
                    screenWidth == other.screenWidth &&
                    sessionCount == other.sessionCount &&
                    sid == other.sid &&
                    sr == other.sr &&
                    title == other.title &&
                    ttclid == other.ttclid &&
                    ttdImpressionId == other.ttdImpressionId &&
                    twclid == other.twclid &&
                    uafvl == other.uafvl &&
                    userAgent == other.userAgent &&
                    utmCampaign == other.utmCampaign &&
                    utmContent == other.utmContent &&
                    utmId == other.utmId &&
                    utmMedium == other.utmMedium &&
                    utmName == other.utmName &&
                    utmSource == other.utmSource &&
                    utmTerm == other.utmTerm &&
                    version == other.version &&
                    viantClickId == other.viantClickId &&
                    viantImpressionId == other.viantImpressionId &&
                    wbraid == other.wbraid &&
                    webview == other.webview &&
                    ylpcid == other.ylpcid &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    _efTransactionId,
                    activeDuration,
                    adId,
                    adTouchAdId,
                    adTouchAdsetId,
                    adTouchCampaignId,
                    adTouchPlatform,
                    adTouchSource,
                    adct,
                    admitadUid,
                    adsetId,
                    affiliatlyV3,
                    alart,
                    aleid,
                    axwrt,
                    basisCid,
                    beeswaxAuctionId,
                    browserLanguage,
                    browserName,
                    browserVersion,
                    campaignId,
                    clickid,
                    clid,
                    cpuArchitecture,
                    currentUrl,
                    dclid,
                    deviceModel,
                    deviceType,
                    deviceVendor,
                    duration,
                    encoding,
                    engineName,
                    engineVersion,
                    epik,
                    fbc,
                    fbclid,
                    fbp,
                    fv,
                    gadCampaignid,
                    gadSource,
                    gbraid,
                    gcRefId,
                    gclid,
                    graid,
                    grclid,
                    host,
                    iframe,
                    imRef,
                    ip,
                    irclickid,
                    isBot,
                    katalysOfferId,
                    katalysPublisherId,
                    katalysTransactionId,
                    liFatId,
                    msclkid,
                    ndclid,
                    newS,
                    obClickId,
                    oppref,
                    osName,
                    osVersion,
                    oursAd,
                    pageHash,
                    pathname,
                    qclid,
                    rdtCid,
                    receivedAt,
                    referrer,
                    referringDomain,
                    renshuUid,
                    sacid,
                    sccid,
                    screenHeight,
                    screenWidth,
                    sessionCount,
                    sid,
                    sr,
                    title,
                    ttclid,
                    ttdImpressionId,
                    twclid,
                    uafvl,
                    userAgent,
                    utmCampaign,
                    utmContent,
                    utmId,
                    utmMedium,
                    utmName,
                    utmSource,
                    utmTerm,
                    version,
                    viantClickId,
                    viantImpressionId,
                    wbraid,
                    webview,
                    ylpcid,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DefaultProperties{_efTransactionId=$_efTransactionId, activeDuration=$activeDuration, adId=$adId, adTouchAdId=$adTouchAdId, adTouchAdsetId=$adTouchAdsetId, adTouchCampaignId=$adTouchCampaignId, adTouchPlatform=$adTouchPlatform, adTouchSource=$adTouchSource, adct=$adct, admitadUid=$admitadUid, adsetId=$adsetId, affiliatlyV3=$affiliatlyV3, alart=$alart, aleid=$aleid, axwrt=$axwrt, basisCid=$basisCid, beeswaxAuctionId=$beeswaxAuctionId, browserLanguage=$browserLanguage, browserName=$browserName, browserVersion=$browserVersion, campaignId=$campaignId, clickid=$clickid, clid=$clid, cpuArchitecture=$cpuArchitecture, currentUrl=$currentUrl, dclid=$dclid, deviceModel=$deviceModel, deviceType=$deviceType, deviceVendor=$deviceVendor, duration=$duration, encoding=$encoding, engineName=$engineName, engineVersion=$engineVersion, epik=$epik, fbc=$fbc, fbclid=$fbclid, fbp=$fbp, fv=$fv, gadCampaignid=$gadCampaignid, gadSource=$gadSource, gbraid=$gbraid, gcRefId=$gcRefId, gclid=$gclid, graid=$graid, grclid=$grclid, host=$host, iframe=$iframe, imRef=$imRef, ip=$ip, irclickid=$irclickid, isBot=$isBot, katalysOfferId=$katalysOfferId, katalysPublisherId=$katalysPublisherId, katalysTransactionId=$katalysTransactionId, liFatId=$liFatId, msclkid=$msclkid, ndclid=$ndclid, newS=$newS, obClickId=$obClickId, oppref=$oppref, osName=$osName, osVersion=$osVersion, oursAd=$oursAd, pageHash=$pageHash, pathname=$pathname, qclid=$qclid, rdtCid=$rdtCid, receivedAt=$receivedAt, referrer=$referrer, referringDomain=$referringDomain, renshuUid=$renshuUid, sacid=$sacid, sccid=$sccid, screenHeight=$screenHeight, screenWidth=$screenWidth, sessionCount=$sessionCount, sid=$sid, sr=$sr, title=$title, ttclid=$ttclid, ttdImpressionId=$ttdImpressionId, twclid=$twclid, uafvl=$uafvl, userAgent=$userAgent, utmCampaign=$utmCampaign, utmContent=$utmContent, utmId=$utmId, utmMedium=$utmMedium, utmName=$utmName, utmSource=$utmSource, utmTerm=$utmTerm, version=$version, viantClickId=$viantClickId, viantImpressionId=$viantImpressionId, wbraid=$wbraid, webview=$webview, ylpcid=$ylpcid, additionalProperties=$additionalProperties}"
        }

        /**
         * Any additional event properties you want to pass along. Use at most 200 nonempty property
         * keys and five object levels. Array contents do not count toward the object-depth limit.
         * Empty keys are removed recursively, arrays are truncated to 250 entries, and top-level
         * numbers outside the safe integer range become strings. After normalization, the
         * serialized JSON must be shorter than 1,048,576 UTF-16 code units.
         */
        class EventProperties
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [EventProperties]. */
                fun builder() = Builder()
            }

            /** A builder for [EventProperties]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(eventProperties: EventProperties) = apply {
                    additionalProperties = eventProperties.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [EventProperties].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): EventProperties = EventProperties(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): EventProperties = apply {
                if (validated) {
                    return@apply
                }

                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OursPrivacyInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int = additionalProperties.count { (_, value) ->
                !value.isNull() && !value.isMissing()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is EventProperties &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "EventProperties{additionalProperties=$additionalProperties}"
        }

        /** Deprecated and ignored. Accepted so existing clients keep working. */
        @Deprecated("deprecated")
        class IdentityContext
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val ip: JsonField<String>,
            private val userAgent: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("ip") @ExcludeMissing ip: JsonField<String> = JsonMissing.of(),
                @JsonProperty("userAgent")
                @ExcludeMissing
                userAgent: JsonField<String> = JsonMissing.of(),
            ) : this(
                ip,
                userAgent,
                mutableMapOf(),
            )

            /**
             * The end-user IP address (not the server IP).
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun ip(): String = ip.getRequired("ip")

            /**
             * The end-user User-Agent string (not the server UA).
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type or
             *   is unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun userAgent(): String = userAgent.getRequired("userAgent")

            /**
             * Returns the raw JSON value of [ip].
             *
             * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<String> = ip

            /**
             * Returns the raw JSON value of [userAgent].
             *
             * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("userAgent")
            @ExcludeMissing
            fun _userAgent(): JsonField<String> = userAgent

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [IdentityContext].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .ip()
                 * .userAgent()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [IdentityContext]. */
            class Builder internal constructor() {

                private var ip: JsonField<String>? = null
                private var userAgent: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(identityContext: IdentityContext) = apply {
                    ip = identityContext.ip
                    userAgent = identityContext.userAgent
                    additionalProperties = identityContext.additionalProperties.toMutableMap()
                }

                /** The end-user IP address (not the server IP). */
                fun ip(ip: String) = ip(JsonField.of(ip))

                /**
                 * Sets [Builder.ip] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ip] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun ip(ip: JsonField<String>) = apply {
                    this.ip = ip
                }

                /** The end-user User-Agent string (not the server UA). */
                fun userAgent(userAgent: String) = userAgent(JsonField.of(userAgent))

                /**
                 * Sets [Builder.userAgent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.userAgent] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun userAgent(userAgent: JsonField<String>) = apply {
                    this.userAgent = userAgent
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [IdentityContext].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .ip()
                 * .userAgent()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): IdentityContext =
                    IdentityContext(
                        checkRequired(
                            "ip",
                            ip,
                        ),
                        checkRequired(
                            "userAgent",
                            userAgent,
                        ),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): IdentityContext = apply {
                if (validated) {
                    return@apply
                }

                ip()
                userAgent()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OursPrivacyInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (ip.asKnown() == null) 0 else 1) + (if (userAgent.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is IdentityContext &&
                    ip == other.ip &&
                    userAgent == other.userAgent &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(ip, userAgent, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "IdentityContext{ip=$ip, userAgent=$userAgent, additionalProperties=$additionalProperties}"
        }

        /**
         * Properties to set on the visitor. (optional) You can also update these properties via the
         * identify endpoint.
         */
        class UserProperties
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val _efTransactionId: JsonField<String>,
            private val adId: JsonField<String>,
            private val adct: JsonField<String>,
            private val admitadUid: JsonField<String>,
            private val adsetId: JsonField<String>,
            private val affiliatlyV3: JsonField<String>,
            private val alart: JsonField<String>,
            private val aleid: JsonField<String>,
            private val axwrt: JsonField<String>,
            private val basisCid: JsonField<String>,
            private val beeswaxAuctionId: JsonField<String>,
            private val campaignId: JsonField<String>,
            private val city: JsonField<String>,
            private val clickid: JsonField<String>,
            private val clid: JsonField<String>,
            private val companyName: JsonField<String>,
            private val consent: JsonField<Consent>,
            private val country: JsonField<String>,
            private val customProperties: JsonField<CustomProperties>,
            private val dateOfBirth: JsonField<String>,
            private val dclid: JsonField<String>,
            private val email: JsonField<String>,
            private val epik: JsonField<String>,
            private val externalId: JsonField<String>,
            private val fbc: JsonField<String>,
            private val fbclid: JsonField<String>,
            private val fbp: JsonField<String>,
            private val firstName: JsonField<String>,
            private val gadSource: JsonField<String>,
            private val gbraid: JsonField<String>,
            private val gcRefId: JsonField<String>,
            private val gclid: JsonField<String>,
            private val gender: JsonField<String>,
            private val graid: JsonField<String>,
            private val grclid: JsonField<String>,
            private val imRef: JsonField<String>,
            private val ip: JsonField<String>,
            private val irclickid: JsonField<String>,
            private val isBot: JsonField<IsBot>,
            private val jobTitle: JsonField<String>,
            private val katalysOfferId: JsonField<String>,
            private val katalysPublisherId: JsonField<String>,
            private val katalysTransactionId: JsonField<String>,
            private val lastName: JsonField<String>,
            private val liFatId: JsonField<String>,
            private val msclkid: JsonField<String>,
            private val ndclid: JsonField<String>,
            private val obClickId: JsonField<String>,
            private val oppref: JsonField<String>,
            private val phoneNumber: JsonField<PhoneNumber>,
            private val qclid: JsonField<String>,
            private val rdtCid: JsonField<String>,
            private val referrer: JsonField<String>,
            private val referringDomain: JsonField<String>,
            private val renshuUid: JsonField<String>,
            private val sacid: JsonField<String>,
            private val sccid: JsonField<String>,
            private val sid: JsonField<String>,
            private val state: JsonField<String>,
            private val ttclid: JsonField<String>,
            private val ttdImpressionId: JsonField<String>,
            private val twclid: JsonField<String>,
            private val userAgent: JsonField<String>,
            private val userAgentFullList: JsonField<String>,
            private val utmCampaign: JsonField<String>,
            private val utmContent: JsonField<String>,
            private val utmMedium: JsonField<String>,
            private val utmName: JsonField<String>,
            private val utmSource: JsonField<String>,
            private val utmTerm: JsonField<String>,
            private val viantClickId: JsonField<String>,
            private val viantImpressionId: JsonField<String>,
            private val wbraid: JsonField<String>,
            private val ylpcid: JsonField<String>,
            private val zip: JsonField<Zip>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("_ef_transaction_id")
                @ExcludeMissing
                _efTransactionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ad_id") @ExcludeMissing adId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("adct") @ExcludeMissing adct: JsonField<String> = JsonMissing.of(),
                @JsonProperty("admitad_uid")
                @ExcludeMissing
                admitadUid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("adset_id")
                @ExcludeMissing
                adsetId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("affiliatly_v3")
                @ExcludeMissing
                affiliatlyV3: JsonField<String> = JsonMissing.of(),
                @JsonProperty("alart") @ExcludeMissing alart: JsonField<String> = JsonMissing.of(),
                @JsonProperty("aleid") @ExcludeMissing aleid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("axwrt") @ExcludeMissing axwrt: JsonField<String> = JsonMissing.of(),
                @JsonProperty("basis_cid")
                @ExcludeMissing
                basisCid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("beeswax_auction_id")
                @ExcludeMissing
                beeswaxAuctionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("campaign_id")
                @ExcludeMissing
                campaignId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("city") @ExcludeMissing city: JsonField<String> = JsonMissing.of(),
                @JsonProperty("clickid")
                @ExcludeMissing
                clickid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("clid") @ExcludeMissing clid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("company_name")
                @ExcludeMissing
                companyName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("consent")
                @ExcludeMissing
                consent: JsonField<Consent> = JsonMissing.of(),
                @JsonProperty("country")
                @ExcludeMissing
                country: JsonField<String> = JsonMissing.of(),
                @JsonProperty("custom_properties")
                @ExcludeMissing
                customProperties: JsonField<CustomProperties> = JsonMissing.of(),
                @JsonProperty("date_of_birth")
                @ExcludeMissing
                dateOfBirth: JsonField<String> = JsonMissing.of(),
                @JsonProperty("dclid") @ExcludeMissing dclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
                @JsonProperty("epik") @ExcludeMissing epik: JsonField<String> = JsonMissing.of(),
                @JsonProperty("external_id")
                @ExcludeMissing
                externalId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbc") @ExcludeMissing fbc: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbclid")
                @ExcludeMissing
                fbclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("fbp") @ExcludeMissing fbp: JsonField<String> = JsonMissing.of(),
                @JsonProperty("first_name")
                @ExcludeMissing
                firstName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gad_source")
                @ExcludeMissing
                gadSource: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gbraid")
                @ExcludeMissing
                gbraid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gc_ref_id")
                @ExcludeMissing
                gcRefId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gclid") @ExcludeMissing gclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("gender")
                @ExcludeMissing
                gender: JsonField<String> = JsonMissing.of(),
                @JsonProperty("graid") @ExcludeMissing graid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("grclid")
                @ExcludeMissing
                grclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("im_ref") @ExcludeMissing imRef: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ip") @ExcludeMissing ip: JsonField<String> = JsonMissing.of(),
                @JsonProperty("irclickid")
                @ExcludeMissing
                irclickid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("is_bot") @ExcludeMissing isBot: JsonField<IsBot> = JsonMissing.of(),
                @JsonProperty("job_title")
                @ExcludeMissing
                jobTitle: JsonField<String> = JsonMissing.of(),
                @JsonProperty("katalys_offer_id")
                @ExcludeMissing
                katalysOfferId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("katalys_publisher_id")
                @ExcludeMissing
                katalysPublisherId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("katalys_transaction_id")
                @ExcludeMissing
                katalysTransactionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("last_name")
                @ExcludeMissing
                lastName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("li_fat_id")
                @ExcludeMissing
                liFatId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("msclkid")
                @ExcludeMissing
                msclkid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ndclid")
                @ExcludeMissing
                ndclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ob_click_id")
                @ExcludeMissing
                obClickId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("oppref")
                @ExcludeMissing
                oppref: JsonField<String> = JsonMissing.of(),
                @JsonProperty("phone_number")
                @ExcludeMissing
                phoneNumber: JsonField<PhoneNumber> = JsonMissing.of(),
                @JsonProperty("qclid") @ExcludeMissing qclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("rdt_cid")
                @ExcludeMissing
                rdtCid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("referrer")
                @ExcludeMissing
                referrer: JsonField<String> = JsonMissing.of(),
                @JsonProperty("referring_domain")
                @ExcludeMissing
                referringDomain: JsonField<String> = JsonMissing.of(),
                @JsonProperty("renshu_uid")
                @ExcludeMissing
                renshuUid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sacid") @ExcludeMissing sacid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sccid") @ExcludeMissing sccid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sid") @ExcludeMissing sid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("state") @ExcludeMissing state: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ttclid")
                @ExcludeMissing
                ttclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ttd_impression_id")
                @ExcludeMissing
                ttdImpressionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("twclid")
                @ExcludeMissing
                twclid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("user_agent")
                @ExcludeMissing
                userAgent: JsonField<String> = JsonMissing.of(),
                @JsonProperty("user_agent_full_list")
                @ExcludeMissing
                userAgentFullList: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_campaign")
                @ExcludeMissing
                utmCampaign: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_content")
                @ExcludeMissing
                utmContent: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_medium")
                @ExcludeMissing
                utmMedium: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_name")
                @ExcludeMissing
                utmName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_source")
                @ExcludeMissing
                utmSource: JsonField<String> = JsonMissing.of(),
                @JsonProperty("utm_term")
                @ExcludeMissing
                utmTerm: JsonField<String> = JsonMissing.of(),
                @JsonProperty("viant_click_id")
                @ExcludeMissing
                viantClickId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("viant_impression_id")
                @ExcludeMissing
                viantImpressionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("wbraid")
                @ExcludeMissing
                wbraid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("ylpcid")
                @ExcludeMissing
                ylpcid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("zip") @ExcludeMissing zip: JsonField<Zip> = JsonMissing.of(),
            ) : this(
                _efTransactionId,
                adId,
                adct,
                admitadUid,
                adsetId,
                affiliatlyV3,
                alart,
                aleid,
                axwrt,
                basisCid,
                beeswaxAuctionId,
                campaignId,
                city,
                clickid,
                clid,
                companyName,
                consent,
                country,
                customProperties,
                dateOfBirth,
                dclid,
                email,
                epik,
                externalId,
                fbc,
                fbclid,
                fbp,
                firstName,
                gadSource,
                gbraid,
                gcRefId,
                gclid,
                gender,
                graid,
                grclid,
                imRef,
                ip,
                irclickid,
                isBot,
                jobTitle,
                katalysOfferId,
                katalysPublisherId,
                katalysTransactionId,
                lastName,
                liFatId,
                msclkid,
                ndclid,
                obClickId,
                oppref,
                phoneNumber,
                qclid,
                rdtCid,
                referrer,
                referringDomain,
                renshuUid,
                sacid,
                sccid,
                sid,
                state,
                ttclid,
                ttdImpressionId,
                twclid,
                userAgent,
                userAgentFullList,
                utmCampaign,
                utmContent,
                utmMedium,
                utmName,
                utmSource,
                utmTerm,
                viantClickId,
                viantImpressionId,
                wbraid,
                ylpcid,
                zip,
                mutableMapOf(),
            )

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun _efTransactionId(): String? = _efTransactionId.getNullable("_ef_transaction_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adId(): String? = adId.getNullable("ad_id")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adct(): String? = adct.getNullable("adct")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun admitadUid(): String? = admitadUid.getNullable("admitad_uid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun adsetId(): String? = adsetId.getNullable("adset_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun affiliatlyV3(): String? = affiliatlyV3.getNullable("affiliatly_v3")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun alart(): String? = alart.getNullable("alart")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun aleid(): String? = aleid.getNullable("aleid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun axwrt(): String? = axwrt.getNullable("axwrt")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun basisCid(): String? = basisCid.getNullable("basis_cid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun beeswaxAuctionId(): String? = beeswaxAuctionId.getNullable("beeswax_auction_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun campaignId(): String? = campaignId.getNullable("campaign_id")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun city(): String? = city.getNullable("city")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clickid(): String? = clickid.getNullable("clickid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clid(): String? = clid.getNullable("clid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun companyName(): String? = companyName.getNullable("company_name")

            /**
             * Use at most 200 nonempty property keys and five object levels. Array contents do not
             * count toward the object-depth limit. Empty keys are removed recursively, arrays are
             * truncated to 250 entries, and top-level numbers outside the safe integer range become
             * strings. After normalization, the serialized JSON must be shorter than 1,048,576
             * UTF-16 code units.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun consent(): Consent? = consent.getNullable("consent")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun country(): String? = country.getNullable("country")

            /**
             * Use at most 200 nonempty property keys and five object levels. Array contents do not
             * count toward the object-depth limit. Empty keys are removed recursively, arrays are
             * truncated to 250 entries, and top-level numbers outside the safe integer range become
             * strings. After normalization, the serialized JSON must be shorter than 1,048,576
             * UTF-16 code units.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun customProperties(): CustomProperties? =
                customProperties.getNullable("custom_properties")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun dateOfBirth(): String? = dateOfBirth.getNullable("date_of_birth")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun dclid(): String? = dclid.getNullable("dclid")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun email(): String? = email.getNullable("email")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun epik(): String? = epik.getNullable("epik")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun externalId(): String? = externalId.getNullable("external_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbc(): String? = fbc.getNullable("fbc")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbclid(): String? = fbclid.getNullable("fbclid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun fbp(): String? = fbp.getNullable("fbp")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun firstName(): String? = firstName.getNullable("first_name")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gadSource(): String? = gadSource.getNullable("gad_source")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gbraid(): String? = gbraid.getNullable("gbraid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gcRefId(): String? = gcRefId.getNullable("gc_ref_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gclid(): String? = gclid.getNullable("gclid")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun gender(): String? = gender.getNullable("gender")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun graid(): String? = graid.getNullable("graid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun grclid(): String? = grclid.getNullable("grclid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun imRef(): String? = imRef.getNullable("im_ref")

            /**
             * The IP address of the user Leading and trailing whitespace is removed before
             * validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ip(): String? = ip.getNullable("ip")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun irclickid(): String? = irclickid.getNullable("irclickid")

            /**
             * Any JSON value: string, number, boolean, array, object, or null.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isBot(): IsBot? = isBot.getNullable("is_bot")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun jobTitle(): String? = jobTitle.getNullable("job_title")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysOfferId(): String? = katalysOfferId.getNullable("katalys_offer_id")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysPublisherId(): String? =
                katalysPublisherId.getNullable("katalys_publisher_id")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun katalysTransactionId(): String? =
                katalysTransactionId.getNullable("katalys_transaction_id")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun lastName(): String? = lastName.getNullable("last_name")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun liFatId(): String? = liFatId.getNullable("li_fat_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun msclkid(): String? = msclkid.getNullable("msclkid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ndclid(): String? = ndclid.getNullable("ndclid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun obClickId(): String? = obClickId.getNullable("ob_click_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun oppref(): String? = oppref.getNullable("oppref")

            /**
             * Any JSON value: string, number, boolean, array, object, or null.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun phoneNumber(): PhoneNumber? = phoneNumber.getNullable("phone_number")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun qclid(): String? = qclid.getNullable("qclid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun rdtCid(): String? = rdtCid.getNullable("rdt_cid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referrer(): String? = referrer.getNullable("referrer")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun referringDomain(): String? = referringDomain.getNullable("referring_domain")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun renshuUid(): String? = renshuUid.getNullable("renshu_uid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sacid(): String? = sacid.getNullable("sacid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sccid(): String? = sccid.getNullable("sccid")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun sid(): String? = sid.getNullable("sid")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string. Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun state(): String? = state.getNullable("state")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ttclid(): String? = ttclid.getNullable("ttclid")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ttdImpressionId(): String? = ttdImpressionId.getNullable("ttd_impression_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun twclid(): String? = twclid.getNullable("twclid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun userAgent(): String? = userAgent.getNullable("user_agent")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun userAgentFullList(): String? = userAgentFullList.getNullable("user_agent_full_list")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmCampaign(): String? = utmCampaign.getNullable("utm_campaign")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmContent(): String? = utmContent.getNullable("utm_content")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmMedium(): String? = utmMedium.getNullable("utm_medium")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmName(): String? = utmName.getNullable("utm_name")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmSource(): String? = utmSource.getNullable("utm_source")

            /**
             * Non-string input is converted to text before validation; clients should send a
             * string.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun utmTerm(): String? = utmTerm.getNullable("utm_term")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun viantClickId(): String? = viantClickId.getNullable("viant_click_id")

            /**
             * Leading and trailing whitespace is removed before validation.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun viantImpressionId(): String? = viantImpressionId.getNullable("viant_impression_id")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun wbraid(): String? = wbraid.getNullable("wbraid")

            /**
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun ylpcid(): String? = ylpcid.getNullable("ylpcid")

            /**
             * Any JSON value: string, number, boolean, array, object, or null.
             *
             * @throws OursPrivacyInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun zip(): Zip? = zip.getNullable("zip")

            /**
             * Returns the raw JSON value of [_efTransactionId].
             *
             * Unlike [_efTransactionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("_ef_transaction_id")
            @ExcludeMissing
            fun __efTransactionId(): JsonField<String> = _efTransactionId

            /**
             * Returns the raw JSON value of [adId].
             *
             * Unlike [adId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ad_id") @ExcludeMissing fun _adId(): JsonField<String> = adId

            /**
             * Returns the raw JSON value of [adct].
             *
             * Unlike [adct], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("adct") @ExcludeMissing fun _adct(): JsonField<String> = adct

            /**
             * Returns the raw JSON value of [admitadUid].
             *
             * Unlike [admitadUid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("admitad_uid")
            @ExcludeMissing
            fun _admitadUid(): JsonField<String> = admitadUid

            /**
             * Returns the raw JSON value of [adsetId].
             *
             * Unlike [adsetId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("adset_id") @ExcludeMissing fun _adsetId(): JsonField<String> = adsetId

            /**
             * Returns the raw JSON value of [affiliatlyV3].
             *
             * Unlike [affiliatlyV3], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("affiliatly_v3")
            @ExcludeMissing
            fun _affiliatlyV3(): JsonField<String> = affiliatlyV3

            /**
             * Returns the raw JSON value of [alart].
             *
             * Unlike [alart], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("alart") @ExcludeMissing fun _alart(): JsonField<String> = alart

            /**
             * Returns the raw JSON value of [aleid].
             *
             * Unlike [aleid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("aleid") @ExcludeMissing fun _aleid(): JsonField<String> = aleid

            /**
             * Returns the raw JSON value of [axwrt].
             *
             * Unlike [axwrt], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("axwrt") @ExcludeMissing fun _axwrt(): JsonField<String> = axwrt

            /**
             * Returns the raw JSON value of [basisCid].
             *
             * Unlike [basisCid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("basis_cid") @ExcludeMissing fun _basisCid(): JsonField<String> = basisCid

            /**
             * Returns the raw JSON value of [beeswaxAuctionId].
             *
             * Unlike [beeswaxAuctionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("beeswax_auction_id")
            @ExcludeMissing
            fun _beeswaxAuctionId(): JsonField<String> = beeswaxAuctionId

            /**
             * Returns the raw JSON value of [campaignId].
             *
             * Unlike [campaignId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("campaign_id")
            @ExcludeMissing
            fun _campaignId(): JsonField<String> = campaignId

            /**
             * Returns the raw JSON value of [city].
             *
             * Unlike [city], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("city") @ExcludeMissing fun _city(): JsonField<String> = city

            /**
             * Returns the raw JSON value of [clickid].
             *
             * Unlike [clickid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clickid") @ExcludeMissing fun _clickid(): JsonField<String> = clickid

            /**
             * Returns the raw JSON value of [clid].
             *
             * Unlike [clid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clid") @ExcludeMissing fun _clid(): JsonField<String> = clid

            /**
             * Returns the raw JSON value of [companyName].
             *
             * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("company_name")
            @ExcludeMissing
            fun _companyName(): JsonField<String> = companyName

            /**
             * Returns the raw JSON value of [consent].
             *
             * Unlike [consent], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("consent") @ExcludeMissing fun _consent(): JsonField<Consent> = consent

            /**
             * Returns the raw JSON value of [country].
             *
             * Unlike [country], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("country") @ExcludeMissing fun _country(): JsonField<String> = country

            /**
             * Returns the raw JSON value of [customProperties].
             *
             * Unlike [customProperties], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("custom_properties")
            @ExcludeMissing
            fun _customProperties(): JsonField<CustomProperties> = customProperties

            /**
             * Returns the raw JSON value of [dateOfBirth].
             *
             * Unlike [dateOfBirth], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("date_of_birth")
            @ExcludeMissing
            fun _dateOfBirth(): JsonField<String> = dateOfBirth

            /**
             * Returns the raw JSON value of [dclid].
             *
             * Unlike [dclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("dclid") @ExcludeMissing fun _dclid(): JsonField<String> = dclid

            /**
             * Returns the raw JSON value of [email].
             *
             * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

            /**
             * Returns the raw JSON value of [epik].
             *
             * Unlike [epik], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("epik") @ExcludeMissing fun _epik(): JsonField<String> = epik

            /**
             * Returns the raw JSON value of [externalId].
             *
             * Unlike [externalId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("external_id")
            @ExcludeMissing
            fun _externalId(): JsonField<String> = externalId

            /**
             * Returns the raw JSON value of [fbc].
             *
             * Unlike [fbc], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbc") @ExcludeMissing fun _fbc(): JsonField<String> = fbc

            /**
             * Returns the raw JSON value of [fbclid].
             *
             * Unlike [fbclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbclid") @ExcludeMissing fun _fbclid(): JsonField<String> = fbclid

            /**
             * Returns the raw JSON value of [fbp].
             *
             * Unlike [fbp], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fbp") @ExcludeMissing fun _fbp(): JsonField<String> = fbp

            /**
             * Returns the raw JSON value of [firstName].
             *
             * Unlike [firstName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("first_name")
            @ExcludeMissing
            fun _firstName(): JsonField<String> = firstName

            /**
             * Returns the raw JSON value of [gadSource].
             *
             * Unlike [gadSource], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("gad_source")
            @ExcludeMissing
            fun _gadSource(): JsonField<String> = gadSource

            /**
             * Returns the raw JSON value of [gbraid].
             *
             * Unlike [gbraid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gbraid") @ExcludeMissing fun _gbraid(): JsonField<String> = gbraid

            /**
             * Returns the raw JSON value of [gcRefId].
             *
             * Unlike [gcRefId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gc_ref_id") @ExcludeMissing fun _gcRefId(): JsonField<String> = gcRefId

            /**
             * Returns the raw JSON value of [gclid].
             *
             * Unlike [gclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gclid") @ExcludeMissing fun _gclid(): JsonField<String> = gclid

            /**
             * Returns the raw JSON value of [gender].
             *
             * Unlike [gender], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gender") @ExcludeMissing fun _gender(): JsonField<String> = gender

            /**
             * Returns the raw JSON value of [graid].
             *
             * Unlike [graid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("graid") @ExcludeMissing fun _graid(): JsonField<String> = graid

            /**
             * Returns the raw JSON value of [grclid].
             *
             * Unlike [grclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("grclid") @ExcludeMissing fun _grclid(): JsonField<String> = grclid

            /**
             * Returns the raw JSON value of [imRef].
             *
             * Unlike [imRef], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("im_ref") @ExcludeMissing fun _imRef(): JsonField<String> = imRef

            /**
             * Returns the raw JSON value of [ip].
             *
             * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<String> = ip

            /**
             * Returns the raw JSON value of [irclickid].
             *
             * Unlike [irclickid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("irclickid")
            @ExcludeMissing
            fun _irclickid(): JsonField<String> = irclickid

            /**
             * Returns the raw JSON value of [isBot].
             *
             * Unlike [isBot], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("is_bot") @ExcludeMissing fun _isBot(): JsonField<IsBot> = isBot

            /**
             * Returns the raw JSON value of [jobTitle].
             *
             * Unlike [jobTitle], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("job_title") @ExcludeMissing fun _jobTitle(): JsonField<String> = jobTitle

            /**
             * Returns the raw JSON value of [katalysOfferId].
             *
             * Unlike [katalysOfferId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_offer_id")
            @ExcludeMissing
            fun _katalysOfferId(): JsonField<String> = katalysOfferId

            /**
             * Returns the raw JSON value of [katalysPublisherId].
             *
             * Unlike [katalysPublisherId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_publisher_id")
            @ExcludeMissing
            fun _katalysPublisherId(): JsonField<String> = katalysPublisherId

            /**
             * Returns the raw JSON value of [katalysTransactionId].
             *
             * Unlike [katalysTransactionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("katalys_transaction_id")
            @ExcludeMissing
            fun _katalysTransactionId(): JsonField<String> = katalysTransactionId

            /**
             * Returns the raw JSON value of [lastName].
             *
             * Unlike [lastName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("last_name") @ExcludeMissing fun _lastName(): JsonField<String> = lastName

            /**
             * Returns the raw JSON value of [liFatId].
             *
             * Unlike [liFatId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("li_fat_id") @ExcludeMissing fun _liFatId(): JsonField<String> = liFatId

            /**
             * Returns the raw JSON value of [msclkid].
             *
             * Unlike [msclkid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("msclkid") @ExcludeMissing fun _msclkid(): JsonField<String> = msclkid

            /**
             * Returns the raw JSON value of [ndclid].
             *
             * Unlike [ndclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ndclid") @ExcludeMissing fun _ndclid(): JsonField<String> = ndclid

            /**
             * Returns the raw JSON value of [obClickId].
             *
             * Unlike [obClickId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ob_click_id")
            @ExcludeMissing
            fun _obClickId(): JsonField<String> = obClickId

            /**
             * Returns the raw JSON value of [oppref].
             *
             * Unlike [oppref], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("oppref") @ExcludeMissing fun _oppref(): JsonField<String> = oppref

            /**
             * Returns the raw JSON value of [phoneNumber].
             *
             * Unlike [phoneNumber], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("phone_number")
            @ExcludeMissing
            fun _phoneNumber(): JsonField<PhoneNumber> = phoneNumber

            /**
             * Returns the raw JSON value of [qclid].
             *
             * Unlike [qclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("qclid") @ExcludeMissing fun _qclid(): JsonField<String> = qclid

            /**
             * Returns the raw JSON value of [rdtCid].
             *
             * Unlike [rdtCid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("rdt_cid") @ExcludeMissing fun _rdtCid(): JsonField<String> = rdtCid

            /**
             * Returns the raw JSON value of [referrer].
             *
             * Unlike [referrer], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("referrer") @ExcludeMissing fun _referrer(): JsonField<String> = referrer

            /**
             * Returns the raw JSON value of [referringDomain].
             *
             * Unlike [referringDomain], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("referring_domain")
            @ExcludeMissing
            fun _referringDomain(): JsonField<String> = referringDomain

            /**
             * Returns the raw JSON value of [renshuUid].
             *
             * Unlike [renshuUid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("renshu_uid")
            @ExcludeMissing
            fun _renshuUid(): JsonField<String> = renshuUid

            /**
             * Returns the raw JSON value of [sacid].
             *
             * Unlike [sacid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sacid") @ExcludeMissing fun _sacid(): JsonField<String> = sacid

            /**
             * Returns the raw JSON value of [sccid].
             *
             * Unlike [sccid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sccid") @ExcludeMissing fun _sccid(): JsonField<String> = sccid

            /**
             * Returns the raw JSON value of [sid].
             *
             * Unlike [sid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sid") @ExcludeMissing fun _sid(): JsonField<String> = sid

            /**
             * Returns the raw JSON value of [state].
             *
             * Unlike [state], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("state") @ExcludeMissing fun _state(): JsonField<String> = state

            /**
             * Returns the raw JSON value of [ttclid].
             *
             * Unlike [ttclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ttclid") @ExcludeMissing fun _ttclid(): JsonField<String> = ttclid

            /**
             * Returns the raw JSON value of [ttdImpressionId].
             *
             * Unlike [ttdImpressionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("ttd_impression_id")
            @ExcludeMissing
            fun _ttdImpressionId(): JsonField<String> = ttdImpressionId

            /**
             * Returns the raw JSON value of [twclid].
             *
             * Unlike [twclid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("twclid") @ExcludeMissing fun _twclid(): JsonField<String> = twclid

            /**
             * Returns the raw JSON value of [userAgent].
             *
             * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("user_agent")
            @ExcludeMissing
            fun _userAgent(): JsonField<String> = userAgent

            /**
             * Returns the raw JSON value of [userAgentFullList].
             *
             * Unlike [userAgentFullList], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("user_agent_full_list")
            @ExcludeMissing
            fun _userAgentFullList(): JsonField<String> = userAgentFullList

            /**
             * Returns the raw JSON value of [utmCampaign].
             *
             * Unlike [utmCampaign], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_campaign")
            @ExcludeMissing
            fun _utmCampaign(): JsonField<String> = utmCampaign

            /**
             * Returns the raw JSON value of [utmContent].
             *
             * Unlike [utmContent], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_content")
            @ExcludeMissing
            fun _utmContent(): JsonField<String> = utmContent

            /**
             * Returns the raw JSON value of [utmMedium].
             *
             * Unlike [utmMedium], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_medium")
            @ExcludeMissing
            fun _utmMedium(): JsonField<String> = utmMedium

            /**
             * Returns the raw JSON value of [utmName].
             *
             * Unlike [utmName], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("utm_name") @ExcludeMissing fun _utmName(): JsonField<String> = utmName

            /**
             * Returns the raw JSON value of [utmSource].
             *
             * Unlike [utmSource], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("utm_source")
            @ExcludeMissing
            fun _utmSource(): JsonField<String> = utmSource

            /**
             * Returns the raw JSON value of [utmTerm].
             *
             * Unlike [utmTerm], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("utm_term") @ExcludeMissing fun _utmTerm(): JsonField<String> = utmTerm

            /**
             * Returns the raw JSON value of [viantClickId].
             *
             * Unlike [viantClickId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("viant_click_id")
            @ExcludeMissing
            fun _viantClickId(): JsonField<String> = viantClickId

            /**
             * Returns the raw JSON value of [viantImpressionId].
             *
             * Unlike [viantImpressionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("viant_impression_id")
            @ExcludeMissing
            fun _viantImpressionId(): JsonField<String> = viantImpressionId

            /**
             * Returns the raw JSON value of [wbraid].
             *
             * Unlike [wbraid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("wbraid") @ExcludeMissing fun _wbraid(): JsonField<String> = wbraid

            /**
             * Returns the raw JSON value of [ylpcid].
             *
             * Unlike [ylpcid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ylpcid") @ExcludeMissing fun _ylpcid(): JsonField<String> = ylpcid

            /**
             * Returns the raw JSON value of [zip].
             *
             * Unlike [zip], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("zip") @ExcludeMissing fun _zip(): JsonField<Zip> = zip

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [UserProperties]. */
                fun builder() = Builder()
            }

            /** A builder for [UserProperties]. */
            class Builder internal constructor() {

                private var _efTransactionId: JsonField<String> = JsonMissing.of()
                private var adId: JsonField<String> = JsonMissing.of()
                private var adct: JsonField<String> = JsonMissing.of()
                private var admitadUid: JsonField<String> = JsonMissing.of()
                private var adsetId: JsonField<String> = JsonMissing.of()
                private var affiliatlyV3: JsonField<String> = JsonMissing.of()
                private var alart: JsonField<String> = JsonMissing.of()
                private var aleid: JsonField<String> = JsonMissing.of()
                private var axwrt: JsonField<String> = JsonMissing.of()
                private var basisCid: JsonField<String> = JsonMissing.of()
                private var beeswaxAuctionId: JsonField<String> = JsonMissing.of()
                private var campaignId: JsonField<String> = JsonMissing.of()
                private var city: JsonField<String> = JsonMissing.of()
                private var clickid: JsonField<String> = JsonMissing.of()
                private var clid: JsonField<String> = JsonMissing.of()
                private var companyName: JsonField<String> = JsonMissing.of()
                private var consent: JsonField<Consent> = JsonMissing.of()
                private var country: JsonField<String> = JsonMissing.of()
                private var customProperties: JsonField<CustomProperties> = JsonMissing.of()
                private var dateOfBirth: JsonField<String> = JsonMissing.of()
                private var dclid: JsonField<String> = JsonMissing.of()
                private var email: JsonField<String> = JsonMissing.of()
                private var epik: JsonField<String> = JsonMissing.of()
                private var externalId: JsonField<String> = JsonMissing.of()
                private var fbc: JsonField<String> = JsonMissing.of()
                private var fbclid: JsonField<String> = JsonMissing.of()
                private var fbp: JsonField<String> = JsonMissing.of()
                private var firstName: JsonField<String> = JsonMissing.of()
                private var gadSource: JsonField<String> = JsonMissing.of()
                private var gbraid: JsonField<String> = JsonMissing.of()
                private var gcRefId: JsonField<String> = JsonMissing.of()
                private var gclid: JsonField<String> = JsonMissing.of()
                private var gender: JsonField<String> = JsonMissing.of()
                private var graid: JsonField<String> = JsonMissing.of()
                private var grclid: JsonField<String> = JsonMissing.of()
                private var imRef: JsonField<String> = JsonMissing.of()
                private var ip: JsonField<String> = JsonMissing.of()
                private var irclickid: JsonField<String> = JsonMissing.of()
                private var isBot: JsonField<IsBot> = JsonMissing.of()
                private var jobTitle: JsonField<String> = JsonMissing.of()
                private var katalysOfferId: JsonField<String> = JsonMissing.of()
                private var katalysPublisherId: JsonField<String> = JsonMissing.of()
                private var katalysTransactionId: JsonField<String> = JsonMissing.of()
                private var lastName: JsonField<String> = JsonMissing.of()
                private var liFatId: JsonField<String> = JsonMissing.of()
                private var msclkid: JsonField<String> = JsonMissing.of()
                private var ndclid: JsonField<String> = JsonMissing.of()
                private var obClickId: JsonField<String> = JsonMissing.of()
                private var oppref: JsonField<String> = JsonMissing.of()
                private var phoneNumber: JsonField<PhoneNumber> = JsonMissing.of()
                private var qclid: JsonField<String> = JsonMissing.of()
                private var rdtCid: JsonField<String> = JsonMissing.of()
                private var referrer: JsonField<String> = JsonMissing.of()
                private var referringDomain: JsonField<String> = JsonMissing.of()
                private var renshuUid: JsonField<String> = JsonMissing.of()
                private var sacid: JsonField<String> = JsonMissing.of()
                private var sccid: JsonField<String> = JsonMissing.of()
                private var sid: JsonField<String> = JsonMissing.of()
                private var state: JsonField<String> = JsonMissing.of()
                private var ttclid: JsonField<String> = JsonMissing.of()
                private var ttdImpressionId: JsonField<String> = JsonMissing.of()
                private var twclid: JsonField<String> = JsonMissing.of()
                private var userAgent: JsonField<String> = JsonMissing.of()
                private var userAgentFullList: JsonField<String> = JsonMissing.of()
                private var utmCampaign: JsonField<String> = JsonMissing.of()
                private var utmContent: JsonField<String> = JsonMissing.of()
                private var utmMedium: JsonField<String> = JsonMissing.of()
                private var utmName: JsonField<String> = JsonMissing.of()
                private var utmSource: JsonField<String> = JsonMissing.of()
                private var utmTerm: JsonField<String> = JsonMissing.of()
                private var viantClickId: JsonField<String> = JsonMissing.of()
                private var viantImpressionId: JsonField<String> = JsonMissing.of()
                private var wbraid: JsonField<String> = JsonMissing.of()
                private var ylpcid: JsonField<String> = JsonMissing.of()
                private var zip: JsonField<Zip> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(userProperties: UserProperties) = apply {
                    _efTransactionId = userProperties._efTransactionId
                    adId = userProperties.adId
                    adct = userProperties.adct
                    admitadUid = userProperties.admitadUid
                    adsetId = userProperties.adsetId
                    affiliatlyV3 = userProperties.affiliatlyV3
                    alart = userProperties.alart
                    aleid = userProperties.aleid
                    axwrt = userProperties.axwrt
                    basisCid = userProperties.basisCid
                    beeswaxAuctionId = userProperties.beeswaxAuctionId
                    campaignId = userProperties.campaignId
                    city = userProperties.city
                    clickid = userProperties.clickid
                    clid = userProperties.clid
                    companyName = userProperties.companyName
                    consent = userProperties.consent
                    country = userProperties.country
                    customProperties = userProperties.customProperties
                    dateOfBirth = userProperties.dateOfBirth
                    dclid = userProperties.dclid
                    email = userProperties.email
                    epik = userProperties.epik
                    externalId = userProperties.externalId
                    fbc = userProperties.fbc
                    fbclid = userProperties.fbclid
                    fbp = userProperties.fbp
                    firstName = userProperties.firstName
                    gadSource = userProperties.gadSource
                    gbraid = userProperties.gbraid
                    gcRefId = userProperties.gcRefId
                    gclid = userProperties.gclid
                    gender = userProperties.gender
                    graid = userProperties.graid
                    grclid = userProperties.grclid
                    imRef = userProperties.imRef
                    ip = userProperties.ip
                    irclickid = userProperties.irclickid
                    isBot = userProperties.isBot
                    jobTitle = userProperties.jobTitle
                    katalysOfferId = userProperties.katalysOfferId
                    katalysPublisherId = userProperties.katalysPublisherId
                    katalysTransactionId = userProperties.katalysTransactionId
                    lastName = userProperties.lastName
                    liFatId = userProperties.liFatId
                    msclkid = userProperties.msclkid
                    ndclid = userProperties.ndclid
                    obClickId = userProperties.obClickId
                    oppref = userProperties.oppref
                    phoneNumber = userProperties.phoneNumber
                    qclid = userProperties.qclid
                    rdtCid = userProperties.rdtCid
                    referrer = userProperties.referrer
                    referringDomain = userProperties.referringDomain
                    renshuUid = userProperties.renshuUid
                    sacid = userProperties.sacid
                    sccid = userProperties.sccid
                    sid = userProperties.sid
                    state = userProperties.state
                    ttclid = userProperties.ttclid
                    ttdImpressionId = userProperties.ttdImpressionId
                    twclid = userProperties.twclid
                    userAgent = userProperties.userAgent
                    userAgentFullList = userProperties.userAgentFullList
                    utmCampaign = userProperties.utmCampaign
                    utmContent = userProperties.utmContent
                    utmMedium = userProperties.utmMedium
                    utmName = userProperties.utmName
                    utmSource = userProperties.utmSource
                    utmTerm = userProperties.utmTerm
                    viantClickId = userProperties.viantClickId
                    viantImpressionId = userProperties.viantImpressionId
                    wbraid = userProperties.wbraid
                    ylpcid = userProperties.ylpcid
                    zip = userProperties.zip
                    additionalProperties = userProperties.additionalProperties.toMutableMap()
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun _efTransactionId(_efTransactionId: String?) =
                    _efTransactionId(JsonField.ofNullable(_efTransactionId))

                /**
                 * Sets [Builder._efTransactionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder._efTransactionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun _efTransactionId(_efTransactionId: JsonField<String>) = apply {
                    this._efTransactionId = _efTransactionId
                }

                fun adId(adId: String?) = adId(JsonField.ofNullable(adId))

                /**
                 * Sets [Builder.adId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adId] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun adId(adId: JsonField<String>) = apply {
                    this.adId = adId
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun adct(adct: String?) = adct(JsonField.ofNullable(adct))

                /**
                 * Sets [Builder.adct] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adct] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun adct(adct: JsonField<String>) = apply {
                    this.adct = adct
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun admitadUid(admitadUid: String?) = admitadUid(JsonField.ofNullable(admitadUid))

                /**
                 * Sets [Builder.admitadUid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.admitadUid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun admitadUid(admitadUid: JsonField<String>) = apply {
                    this.admitadUid = admitadUid
                }

                fun adsetId(adsetId: String?) = adsetId(JsonField.ofNullable(adsetId))

                /**
                 * Sets [Builder.adsetId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.adsetId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun adsetId(adsetId: JsonField<String>) = apply {
                    this.adsetId = adsetId
                }

                fun affiliatlyV3(affiliatlyV3: String?) =
                    affiliatlyV3(JsonField.ofNullable(affiliatlyV3))

                /**
                 * Sets [Builder.affiliatlyV3] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.affiliatlyV3] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun affiliatlyV3(affiliatlyV3: JsonField<String>) = apply {
                    this.affiliatlyV3 = affiliatlyV3
                }

                fun alart(alart: String?) = alart(JsonField.ofNullable(alart))

                /**
                 * Sets [Builder.alart] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.alart] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun alart(alart: JsonField<String>) = apply {
                    this.alart = alart
                }

                fun aleid(aleid: String?) = aleid(JsonField.ofNullable(aleid))

                /**
                 * Sets [Builder.aleid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.aleid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun aleid(aleid: JsonField<String>) = apply {
                    this.aleid = aleid
                }

                fun axwrt(axwrt: String?) = axwrt(JsonField.ofNullable(axwrt))

                /**
                 * Sets [Builder.axwrt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.axwrt] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun axwrt(axwrt: JsonField<String>) = apply {
                    this.axwrt = axwrt
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun basisCid(basisCid: String?) = basisCid(JsonField.ofNullable(basisCid))

                /**
                 * Sets [Builder.basisCid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.basisCid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun basisCid(basisCid: JsonField<String>) = apply {
                    this.basisCid = basisCid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun beeswaxAuctionId(beeswaxAuctionId: String?) =
                    beeswaxAuctionId(JsonField.ofNullable(beeswaxAuctionId))

                /**
                 * Sets [Builder.beeswaxAuctionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.beeswaxAuctionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun beeswaxAuctionId(beeswaxAuctionId: JsonField<String>) = apply {
                    this.beeswaxAuctionId = beeswaxAuctionId
                }

                fun campaignId(campaignId: String?) = campaignId(JsonField.ofNullable(campaignId))

                /**
                 * Sets [Builder.campaignId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.campaignId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun campaignId(campaignId: JsonField<String>) = apply {
                    this.campaignId = campaignId
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun city(city: String?) = city(JsonField.ofNullable(city))

                /**
                 * Sets [Builder.city] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.city] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun city(city: JsonField<String>) = apply {
                    this.city = city
                }

                fun clickid(clickid: String?) = clickid(JsonField.ofNullable(clickid))

                /**
                 * Sets [Builder.clickid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clickid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun clickid(clickid: JsonField<String>) = apply {
                    this.clickid = clickid
                }

                fun clid(clid: String?) = clid(JsonField.ofNullable(clid))

                /**
                 * Sets [Builder.clid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun clid(clid: JsonField<String>) = apply {
                    this.clid = clid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun companyName(companyName: String?) =
                    companyName(JsonField.ofNullable(companyName))

                /**
                 * Sets [Builder.companyName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.companyName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun companyName(companyName: JsonField<String>) = apply {
                    this.companyName = companyName
                }

                /**
                 * Use at most 200 nonempty property keys and five object levels. Array contents do
                 * not count toward the object-depth limit. Empty keys are removed recursively,
                 * arrays are truncated to 250 entries, and top-level numbers outside the safe
                 * integer range become strings. After normalization, the serialized JSON must be
                 * shorter than 1,048,576 UTF-16 code units.
                 */
                fun consent(consent: Consent?) = consent(JsonField.ofNullable(consent))

                /**
                 * Sets [Builder.consent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.consent] with a well-typed [Consent] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun consent(consent: JsonField<Consent>) = apply {
                    this.consent = consent
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun country(country: String?) = country(JsonField.ofNullable(country))

                /**
                 * Sets [Builder.country] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.country] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun country(country: JsonField<String>) = apply {
                    this.country = country
                }

                /**
                 * Use at most 200 nonempty property keys and five object levels. Array contents do
                 * not count toward the object-depth limit. Empty keys are removed recursively,
                 * arrays are truncated to 250 entries, and top-level numbers outside the safe
                 * integer range become strings. After normalization, the serialized JSON must be
                 * shorter than 1,048,576 UTF-16 code units.
                 */
                fun customProperties(customProperties: CustomProperties?) =
                    customProperties(JsonField.ofNullable(customProperties))

                /**
                 * Sets [Builder.customProperties] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.customProperties] with a well-typed
                 * [CustomProperties] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun customProperties(customProperties: JsonField<CustomProperties>) = apply {
                    this.customProperties = customProperties
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun dateOfBirth(dateOfBirth: String?) =
                    dateOfBirth(JsonField.ofNullable(dateOfBirth))

                /**
                 * Sets [Builder.dateOfBirth] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dateOfBirth] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun dateOfBirth(dateOfBirth: JsonField<String>) = apply {
                    this.dateOfBirth = dateOfBirth
                }

                fun dclid(dclid: String?) = dclid(JsonField.ofNullable(dclid))

                /**
                 * Sets [Builder.dclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun dclid(dclid: JsonField<String>) = apply {
                    this.dclid = dclid
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun email(email: String?) = email(JsonField.ofNullable(email))

                /**
                 * Sets [Builder.email] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.email] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun email(email: JsonField<String>) = apply {
                    this.email = email
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun epik(epik: String?) = epik(JsonField.ofNullable(epik))

                /**
                 * Sets [Builder.epik] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.epik] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun epik(epik: JsonField<String>) = apply {
                    this.epik = epik
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun externalId(externalId: String?) = externalId(JsonField.ofNullable(externalId))

                /**
                 * Sets [Builder.externalId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.externalId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun externalId(externalId: JsonField<String>) = apply {
                    this.externalId = externalId
                }

                fun fbc(fbc: String?) = fbc(JsonField.ofNullable(fbc))

                /**
                 * Sets [Builder.fbc] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbc] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fbc(fbc: JsonField<String>) = apply {
                    this.fbc = fbc
                }

                fun fbclid(fbclid: String?) = fbclid(JsonField.ofNullable(fbclid))

                /**
                 * Sets [Builder.fbclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fbclid(fbclid: JsonField<String>) = apply {
                    this.fbclid = fbclid
                }

                fun fbp(fbp: String?) = fbp(JsonField.ofNullable(fbp))

                /**
                 * Sets [Builder.fbp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fbp] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fbp(fbp: JsonField<String>) = apply {
                    this.fbp = fbp
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun firstName(firstName: String?) = firstName(JsonField.ofNullable(firstName))

                /**
                 * Sets [Builder.firstName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.firstName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun firstName(firstName: JsonField<String>) = apply {
                    this.firstName = firstName
                }

                fun gadSource(gadSource: String?) = gadSource(JsonField.ofNullable(gadSource))

                /**
                 * Sets [Builder.gadSource] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gadSource] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gadSource(gadSource: JsonField<String>) = apply {
                    this.gadSource = gadSource
                }

                fun gbraid(gbraid: String?) = gbraid(JsonField.ofNullable(gbraid))

                /**
                 * Sets [Builder.gbraid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gbraid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gbraid(gbraid: JsonField<String>) = apply {
                    this.gbraid = gbraid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun gcRefId(gcRefId: String?) = gcRefId(JsonField.ofNullable(gcRefId))

                /**
                 * Sets [Builder.gcRefId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gcRefId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gcRefId(gcRefId: JsonField<String>) = apply {
                    this.gcRefId = gcRefId
                }

                fun gclid(gclid: String?) = gclid(JsonField.ofNullable(gclid))

                /**
                 * Sets [Builder.gclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun gclid(gclid: JsonField<String>) = apply {
                    this.gclid = gclid
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun gender(gender: String?) = gender(JsonField.ofNullable(gender))

                /**
                 * Sets [Builder.gender] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gender] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gender(gender: JsonField<String>) = apply {
                    this.gender = gender
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun graid(graid: String?) = graid(JsonField.ofNullable(graid))

                /**
                 * Sets [Builder.graid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.graid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun graid(graid: JsonField<String>) = apply {
                    this.graid = graid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun grclid(grclid: String?) = grclid(JsonField.ofNullable(grclid))

                /**
                 * Sets [Builder.grclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.grclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun grclid(grclid: JsonField<String>) = apply {
                    this.grclid = grclid
                }

                fun imRef(imRef: String?) = imRef(JsonField.ofNullable(imRef))

                /**
                 * Sets [Builder.imRef] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.imRef] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun imRef(imRef: JsonField<String>) = apply {
                    this.imRef = imRef
                }

                /**
                 * The IP address of the user Leading and trailing whitespace is removed before
                 * validation.
                 */
                fun ip(ip: String?) = ip(JsonField.ofNullable(ip))

                /**
                 * Sets [Builder.ip] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ip] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun ip(ip: JsonField<String>) = apply {
                    this.ip = ip
                }

                fun irclickid(irclickid: String?) = irclickid(JsonField.ofNullable(irclickid))

                /**
                 * Sets [Builder.irclickid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.irclickid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun irclickid(irclickid: JsonField<String>) = apply {
                    this.irclickid = irclickid
                }

                /** Any JSON value: string, number, boolean, array, object, or null. */
                fun isBot(isBot: IsBot?) = isBot(JsonField.ofNullable(isBot))

                /**
                 * Sets [Builder.isBot] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isBot] with a well-typed [IsBot] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun isBot(isBot: JsonField<IsBot>) = apply {
                    this.isBot = isBot
                }

                /** Alias for calling [isBot] with `IsBot.ofString(string)`. */
                fun isBot(string: String) = isBot(IsBot.ofString(string))

                /** Alias for calling [isBot] with `IsBot.ofDouble(double)`. */
                fun isBot(double: Double) = isBot(IsBot.ofDouble(double))

                /** Alias for calling [isBot] with `IsBot.ofBoolean(boolean)`. */
                fun isBot(boolean: Boolean) = isBot(IsBot.ofBoolean(boolean))

                /** Alias for calling [isBot] with `IsBot.ofJsonValues(jsonValues)`. */
                fun isBotOfJsonValues(jsonValues: List<JsonValue>) =
                    isBot(IsBot.ofJsonValues(jsonValues))

                /** Alias for calling [isBot] with `IsBot.ofUnionMember4(unionMember4)`. */
                fun isBot(unionMember4: IsBot.UnionMember4) =
                    isBot(IsBot.ofUnionMember4(unionMember4))

                /** Leading and trailing whitespace is removed before validation. */
                fun jobTitle(jobTitle: String?) = jobTitle(JsonField.ofNullable(jobTitle))

                /**
                 * Sets [Builder.jobTitle] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.jobTitle] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun jobTitle(jobTitle: JsonField<String>) = apply {
                    this.jobTitle = jobTitle
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun katalysOfferId(katalysOfferId: String?) =
                    katalysOfferId(JsonField.ofNullable(katalysOfferId))

                /**
                 * Sets [Builder.katalysOfferId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysOfferId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun katalysOfferId(katalysOfferId: JsonField<String>) = apply {
                    this.katalysOfferId = katalysOfferId
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun katalysPublisherId(katalysPublisherId: String?) =
                    katalysPublisherId(JsonField.ofNullable(katalysPublisherId))

                /**
                 * Sets [Builder.katalysPublisherId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysPublisherId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun katalysPublisherId(katalysPublisherId: JsonField<String>) = apply {
                    this.katalysPublisherId = katalysPublisherId
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun katalysTransactionId(katalysTransactionId: String?) =
                    katalysTransactionId(JsonField.ofNullable(katalysTransactionId))

                /**
                 * Sets [Builder.katalysTransactionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.katalysTransactionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun katalysTransactionId(katalysTransactionId: JsonField<String>) = apply {
                    this.katalysTransactionId = katalysTransactionId
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun lastName(lastName: String?) = lastName(JsonField.ofNullable(lastName))

                /**
                 * Sets [Builder.lastName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lastName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun lastName(lastName: JsonField<String>) = apply {
                    this.lastName = lastName
                }

                fun liFatId(liFatId: String?) = liFatId(JsonField.ofNullable(liFatId))

                /**
                 * Sets [Builder.liFatId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.liFatId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun liFatId(liFatId: JsonField<String>) = apply {
                    this.liFatId = liFatId
                }

                fun msclkid(msclkid: String?) = msclkid(JsonField.ofNullable(msclkid))

                /**
                 * Sets [Builder.msclkid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.msclkid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun msclkid(msclkid: JsonField<String>) = apply {
                    this.msclkid = msclkid
                }

                fun ndclid(ndclid: String?) = ndclid(JsonField.ofNullable(ndclid))

                /**
                 * Sets [Builder.ndclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ndclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ndclid(ndclid: JsonField<String>) = apply {
                    this.ndclid = ndclid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun obClickId(obClickId: String?) = obClickId(JsonField.ofNullable(obClickId))

                /**
                 * Sets [Builder.obClickId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.obClickId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun obClickId(obClickId: JsonField<String>) = apply {
                    this.obClickId = obClickId
                }

                fun oppref(oppref: String?) = oppref(JsonField.ofNullable(oppref))

                /**
                 * Sets [Builder.oppref] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.oppref] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun oppref(oppref: JsonField<String>) = apply {
                    this.oppref = oppref
                }

                /** Any JSON value: string, number, boolean, array, object, or null. */
                fun phoneNumber(phoneNumber: PhoneNumber?) =
                    phoneNumber(JsonField.ofNullable(phoneNumber))

                /**
                 * Sets [Builder.phoneNumber] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.phoneNumber] with a well-typed [PhoneNumber]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun phoneNumber(phoneNumber: JsonField<PhoneNumber>) = apply {
                    this.phoneNumber = phoneNumber
                }

                /** Alias for calling [phoneNumber] with `PhoneNumber.ofString(string)`. */
                fun phoneNumber(string: String) = phoneNumber(PhoneNumber.ofString(string))

                /** Alias for calling [phoneNumber] with `PhoneNumber.ofDouble(double)`. */
                fun phoneNumber(double: Double) = phoneNumber(PhoneNumber.ofDouble(double))

                /** Alias for calling [phoneNumber] with `PhoneNumber.ofBoolean(boolean)`. */
                fun phoneNumber(boolean: Boolean) = phoneNumber(PhoneNumber.ofBoolean(boolean))

                /** Alias for calling [phoneNumber] with `PhoneNumber.ofJsonValues(jsonValues)`. */
                fun phoneNumberOfJsonValues(jsonValues: List<JsonValue>) =
                    phoneNumber(PhoneNumber.ofJsonValues(jsonValues))

                /**
                 * Alias for calling [phoneNumber] with `PhoneNumber.ofUnionMember4(unionMember4)`.
                 */
                fun phoneNumber(unionMember4: PhoneNumber.UnionMember4) =
                    phoneNumber(PhoneNumber.ofUnionMember4(unionMember4))

                fun qclid(qclid: String?) = qclid(JsonField.ofNullable(qclid))

                /**
                 * Sets [Builder.qclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.qclid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun qclid(qclid: JsonField<String>) = apply {
                    this.qclid = qclid
                }

                fun rdtCid(rdtCid: String?) = rdtCid(JsonField.ofNullable(rdtCid))

                /**
                 * Sets [Builder.rdtCid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.rdtCid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun rdtCid(rdtCid: JsonField<String>) = apply {
                    this.rdtCid = rdtCid
                }

                fun referrer(referrer: String?) = referrer(JsonField.ofNullable(referrer))

                /**
                 * Sets [Builder.referrer] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referrer] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun referrer(referrer: JsonField<String>) = apply {
                    this.referrer = referrer
                }

                fun referringDomain(referringDomain: String?) =
                    referringDomain(JsonField.ofNullable(referringDomain))

                /**
                 * Sets [Builder.referringDomain] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.referringDomain] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun referringDomain(referringDomain: JsonField<String>) = apply {
                    this.referringDomain = referringDomain
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun renshuUid(renshuUid: String?) = renshuUid(JsonField.ofNullable(renshuUid))

                /**
                 * Sets [Builder.renshuUid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.renshuUid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun renshuUid(renshuUid: JsonField<String>) = apply {
                    this.renshuUid = renshuUid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun sacid(sacid: String?) = sacid(JsonField.ofNullable(sacid))

                /**
                 * Sets [Builder.sacid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sacid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sacid(sacid: JsonField<String>) = apply {
                    this.sacid = sacid
                }

                fun sccid(sccid: String?) = sccid(JsonField.ofNullable(sccid))

                /**
                 * Sets [Builder.sccid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sccid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sccid(sccid: JsonField<String>) = apply {
                    this.sccid = sccid
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun sid(sid: String?) = sid(JsonField.ofNullable(sid))

                /**
                 * Sets [Builder.sid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sid(sid: JsonField<String>) = apply {
                    this.sid = sid
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string. Leading and trailing whitespace is removed before validation.
                 */
                fun state(state: String?) = state(JsonField.ofNullable(state))

                /**
                 * Sets [Builder.state] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.state] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun state(state: JsonField<String>) = apply {
                    this.state = state
                }

                fun ttclid(ttclid: String?) = ttclid(JsonField.ofNullable(ttclid))

                /**
                 * Sets [Builder.ttclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ttclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ttclid(ttclid: JsonField<String>) = apply {
                    this.ttclid = ttclid
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun ttdImpressionId(ttdImpressionId: String?) =
                    ttdImpressionId(JsonField.ofNullable(ttdImpressionId))

                /**
                 * Sets [Builder.ttdImpressionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ttdImpressionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun ttdImpressionId(ttdImpressionId: JsonField<String>) = apply {
                    this.ttdImpressionId = ttdImpressionId
                }

                fun twclid(twclid: String?) = twclid(JsonField.ofNullable(twclid))

                /**
                 * Sets [Builder.twclid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.twclid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun twclid(twclid: JsonField<String>) = apply {
                    this.twclid = twclid
                }

                fun userAgent(userAgent: String?) = userAgent(JsonField.ofNullable(userAgent))

                /**
                 * Sets [Builder.userAgent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.userAgent] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun userAgent(userAgent: JsonField<String>) = apply {
                    this.userAgent = userAgent
                }

                fun userAgentFullList(userAgentFullList: String?) =
                    userAgentFullList(JsonField.ofNullable(userAgentFullList))

                /**
                 * Sets [Builder.userAgentFullList] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.userAgentFullList] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun userAgentFullList(userAgentFullList: JsonField<String>) = apply {
                    this.userAgentFullList = userAgentFullList
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmCampaign(utmCampaign: String?) =
                    utmCampaign(JsonField.ofNullable(utmCampaign))

                /**
                 * Sets [Builder.utmCampaign] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmCampaign] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmCampaign(utmCampaign: JsonField<String>) = apply {
                    this.utmCampaign = utmCampaign
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmContent(utmContent: String?) = utmContent(JsonField.ofNullable(utmContent))

                /**
                 * Sets [Builder.utmContent] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmContent] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmContent(utmContent: JsonField<String>) = apply {
                    this.utmContent = utmContent
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmMedium(utmMedium: String?) = utmMedium(JsonField.ofNullable(utmMedium))

                /**
                 * Sets [Builder.utmMedium] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmMedium] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmMedium(utmMedium: JsonField<String>) = apply {
                    this.utmMedium = utmMedium
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmName(utmName: String?) = utmName(JsonField.ofNullable(utmName))

                /**
                 * Sets [Builder.utmName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmName(utmName: JsonField<String>) = apply {
                    this.utmName = utmName
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmSource(utmSource: String?) = utmSource(JsonField.ofNullable(utmSource))

                /**
                 * Sets [Builder.utmSource] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmSource] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmSource(utmSource: JsonField<String>) = apply {
                    this.utmSource = utmSource
                }

                /**
                 * Non-string input is converted to text before validation; clients should send a
                 * string.
                 */
                fun utmTerm(utmTerm: String?) = utmTerm(JsonField.ofNullable(utmTerm))

                /**
                 * Sets [Builder.utmTerm] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.utmTerm] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun utmTerm(utmTerm: JsonField<String>) = apply {
                    this.utmTerm = utmTerm
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun viantClickId(viantClickId: String?) =
                    viantClickId(JsonField.ofNullable(viantClickId))

                /**
                 * Sets [Builder.viantClickId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.viantClickId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun viantClickId(viantClickId: JsonField<String>) = apply {
                    this.viantClickId = viantClickId
                }

                /** Leading and trailing whitespace is removed before validation. */
                fun viantImpressionId(viantImpressionId: String?) =
                    viantImpressionId(JsonField.ofNullable(viantImpressionId))

                /**
                 * Sets [Builder.viantImpressionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.viantImpressionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun viantImpressionId(viantImpressionId: JsonField<String>) = apply {
                    this.viantImpressionId = viantImpressionId
                }

                fun wbraid(wbraid: String?) = wbraid(JsonField.ofNullable(wbraid))

                /**
                 * Sets [Builder.wbraid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.wbraid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun wbraid(wbraid: JsonField<String>) = apply {
                    this.wbraid = wbraid
                }

                fun ylpcid(ylpcid: String?) = ylpcid(JsonField.ofNullable(ylpcid))

                /**
                 * Sets [Builder.ylpcid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ylpcid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ylpcid(ylpcid: JsonField<String>) = apply {
                    this.ylpcid = ylpcid
                }

                /** Any JSON value: string, number, boolean, array, object, or null. */
                fun zip(zip: Zip?) = zip(JsonField.ofNullable(zip))

                /**
                 * Sets [Builder.zip] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.zip] with a well-typed [Zip] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun zip(zip: JsonField<Zip>) = apply {
                    this.zip = zip
                }

                /** Alias for calling [zip] with `Zip.ofString(string)`. */
                fun zip(string: String) = zip(Zip.ofString(string))

                /** Alias for calling [zip] with `Zip.ofDouble(double)`. */
                fun zip(double: Double) = zip(Zip.ofDouble(double))

                /** Alias for calling [zip] with `Zip.ofBoolean(boolean)`. */
                fun zip(boolean: Boolean) = zip(Zip.ofBoolean(boolean))

                /** Alias for calling [zip] with `Zip.ofJsonValues(jsonValues)`. */
                fun zipOfJsonValues(jsonValues: List<JsonValue>) = zip(Zip.ofJsonValues(jsonValues))

                /** Alias for calling [zip] with `Zip.ofUnionMember4(unionMember4)`. */
                fun zip(unionMember4: Zip.UnionMember4) = zip(Zip.ofUnionMember4(unionMember4))

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [UserProperties].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): UserProperties =
                    UserProperties(
                        _efTransactionId,
                        adId,
                        adct,
                        admitadUid,
                        adsetId,
                        affiliatlyV3,
                        alart,
                        aleid,
                        axwrt,
                        basisCid,
                        beeswaxAuctionId,
                        campaignId,
                        city,
                        clickid,
                        clid,
                        companyName,
                        consent,
                        country,
                        customProperties,
                        dateOfBirth,
                        dclid,
                        email,
                        epik,
                        externalId,
                        fbc,
                        fbclid,
                        fbp,
                        firstName,
                        gadSource,
                        gbraid,
                        gcRefId,
                        gclid,
                        gender,
                        graid,
                        grclid,
                        imRef,
                        ip,
                        irclickid,
                        isBot,
                        jobTitle,
                        katalysOfferId,
                        katalysPublisherId,
                        katalysTransactionId,
                        lastName,
                        liFatId,
                        msclkid,
                        ndclid,
                        obClickId,
                        oppref,
                        phoneNumber,
                        qclid,
                        rdtCid,
                        referrer,
                        referringDomain,
                        renshuUid,
                        sacid,
                        sccid,
                        sid,
                        state,
                        ttclid,
                        ttdImpressionId,
                        twclid,
                        userAgent,
                        userAgentFullList,
                        utmCampaign,
                        utmContent,
                        utmMedium,
                        utmName,
                        utmSource,
                        utmTerm,
                        viantClickId,
                        viantImpressionId,
                        wbraid,
                        ylpcid,
                        zip,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): UserProperties = apply {
                if (validated) {
                    return@apply
                }

                _efTransactionId()
                adId()
                adct()
                admitadUid()
                adsetId()
                affiliatlyV3()
                alart()
                aleid()
                axwrt()
                basisCid()
                beeswaxAuctionId()
                campaignId()
                city()
                clickid()
                clid()
                companyName()
                consent()?.validate()
                country()
                customProperties()?.validate()
                dateOfBirth()
                dclid()
                email()
                epik()
                externalId()
                fbc()
                fbclid()
                fbp()
                firstName()
                gadSource()
                gbraid()
                gcRefId()
                gclid()
                gender()
                graid()
                grclid()
                imRef()
                ip()
                irclickid()
                isBot()?.validate()
                jobTitle()
                katalysOfferId()
                katalysPublisherId()
                katalysTransactionId()
                lastName()
                liFatId()
                msclkid()
                ndclid()
                obClickId()
                oppref()
                phoneNumber()?.validate()
                qclid()
                rdtCid()
                referrer()
                referringDomain()
                renshuUid()
                sacid()
                sccid()
                sid()
                state()
                ttclid()
                ttdImpressionId()
                twclid()
                userAgent()
                userAgentFullList()
                utmCampaign()
                utmContent()
                utmMedium()
                utmName()
                utmSource()
                utmTerm()
                viantClickId()
                viantImpressionId()
                wbraid()
                ylpcid()
                zip()?.validate()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: OursPrivacyInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (if (_efTransactionId.asKnown() == null) 0 else 1) +
                    (if (adId.asKnown() == null) 0 else 1) +
                    (if (adct.asKnown() == null) 0 else 1) +
                    (if (admitadUid.asKnown() == null) 0 else 1) +
                    (if (adsetId.asKnown() == null) 0 else 1) +
                    (if (affiliatlyV3.asKnown() == null) 0 else 1) +
                    (if (alart.asKnown() == null) 0 else 1) +
                    (if (aleid.asKnown() == null) 0 else 1) +
                    (if (axwrt.asKnown() == null) 0 else 1) +
                    (if (basisCid.asKnown() == null) 0 else 1) +
                    (if (beeswaxAuctionId.asKnown() == null) 0 else 1) +
                    (if (campaignId.asKnown() == null) 0 else 1) +
                    (if (city.asKnown() == null) 0 else 1) +
                    (if (clickid.asKnown() == null) 0 else 1) +
                    (if (clid.asKnown() == null) 0 else 1) +
                    (if (companyName.asKnown() == null) 0 else 1) +
                    (consent.asKnown()?.validity() ?: 0) +
                    (if (country.asKnown() == null) 0 else 1) +
                    (customProperties.asKnown()?.validity() ?: 0) +
                    (if (dateOfBirth.asKnown() == null) 0 else 1) +
                    (if (dclid.asKnown() == null) 0 else 1) +
                    (if (email.asKnown() == null) 0 else 1) +
                    (if (epik.asKnown() == null) 0 else 1) +
                    (if (externalId.asKnown() == null) 0 else 1) +
                    (if (fbc.asKnown() == null) 0 else 1) +
                    (if (fbclid.asKnown() == null) 0 else 1) +
                    (if (fbp.asKnown() == null) 0 else 1) +
                    (if (firstName.asKnown() == null) 0 else 1) +
                    (if (gadSource.asKnown() == null) 0 else 1) +
                    (if (gbraid.asKnown() == null) 0 else 1) +
                    (if (gcRefId.asKnown() == null) 0 else 1) +
                    (if (gclid.asKnown() == null) 0 else 1) +
                    (if (gender.asKnown() == null) 0 else 1) +
                    (if (graid.asKnown() == null) 0 else 1) +
                    (if (grclid.asKnown() == null) 0 else 1) +
                    (if (imRef.asKnown() == null) 0 else 1) +
                    (if (ip.asKnown() == null) 0 else 1) +
                    (if (irclickid.asKnown() == null) 0 else 1) +
                    (isBot.asKnown()?.validity() ?: 0) +
                    (if (jobTitle.asKnown() == null) 0 else 1) +
                    (if (katalysOfferId.asKnown() == null) 0 else 1) +
                    (if (katalysPublisherId.asKnown() == null) 0 else 1) +
                    (if (katalysTransactionId.asKnown() == null) 0 else 1) +
                    (if (lastName.asKnown() == null) 0 else 1) +
                    (if (liFatId.asKnown() == null) 0 else 1) +
                    (if (msclkid.asKnown() == null) 0 else 1) +
                    (if (ndclid.asKnown() == null) 0 else 1) +
                    (if (obClickId.asKnown() == null) 0 else 1) +
                    (if (oppref.asKnown() == null) 0 else 1) +
                    (phoneNumber.asKnown()?.validity() ?: 0) +
                    (if (qclid.asKnown() == null) 0 else 1) +
                    (if (rdtCid.asKnown() == null) 0 else 1) +
                    (if (referrer.asKnown() == null) 0 else 1) +
                    (if (referringDomain.asKnown() == null) 0 else 1) +
                    (if (renshuUid.asKnown() == null) 0 else 1) +
                    (if (sacid.asKnown() == null) 0 else 1) +
                    (if (sccid.asKnown() == null) 0 else 1) +
                    (if (sid.asKnown() == null) 0 else 1) +
                    (if (state.asKnown() == null) 0 else 1) +
                    (if (ttclid.asKnown() == null) 0 else 1) +
                    (if (ttdImpressionId.asKnown() == null) 0 else 1) +
                    (if (twclid.asKnown() == null) 0 else 1) +
                    (if (userAgent.asKnown() == null) 0 else 1) +
                    (if (userAgentFullList.asKnown() == null) 0 else 1) +
                    (if (utmCampaign.asKnown() == null) 0 else 1) +
                    (if (utmContent.asKnown() == null) 0 else 1) +
                    (if (utmMedium.asKnown() == null) 0 else 1) +
                    (if (utmName.asKnown() == null) 0 else 1) +
                    (if (utmSource.asKnown() == null) 0 else 1) +
                    (if (utmTerm.asKnown() == null) 0 else 1) +
                    (if (viantClickId.asKnown() == null) 0 else 1) +
                    (if (viantImpressionId.asKnown() == null) 0 else 1) +
                    (if (wbraid.asKnown() == null) 0 else 1) +
                    (if (ylpcid.asKnown() == null) 0 else 1) +
                    (zip.asKnown()?.validity() ?: 0)

            /**
             * Use at most 200 nonempty property keys and five object levels. Array contents do not
             * count toward the object-depth limit. Empty keys are removed recursively, arrays are
             * truncated to 250 entries, and top-level numbers outside the safe integer range become
             * strings. After normalization, the serialized JSON must be shorter than 1,048,576
             * UTF-16 code units.
             */
            class Consent
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /** Returns a mutable builder for constructing an instance of [Consent]. */
                    fun builder() = Builder()
                }

                /** A builder for [Consent]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(consent: Consent) = apply {
                        additionalProperties = consent.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Consent].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Consent = Consent(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Consent = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = additionalProperties.count { (_, value) ->
                    !value.isNull() && !value.isMissing()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Consent && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "Consent{additionalProperties=$additionalProperties}"
            }

            /**
             * Use at most 200 nonempty property keys and five object levels. Array contents do not
             * count toward the object-depth limit. Empty keys are removed recursively, arrays are
             * truncated to 250 entries, and top-level numbers outside the safe integer range become
             * strings. After normalization, the serialized JSON must be shorter than 1,048,576
             * UTF-16 code units.
             */
            class CustomProperties
            @JsonCreator
            private constructor(
                @com.fasterxml.jackson.annotation.JsonValue
                private val additionalProperties: Map<String, JsonValue>
            ) {

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [CustomProperties].
                     */
                    fun builder() = Builder()
                }

                /** A builder for [CustomProperties]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(customProperties: CustomProperties) = apply {
                        additionalProperties = customProperties.additionalProperties.toMutableMap()
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [CustomProperties].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): CustomProperties =
                        CustomProperties(additionalProperties.toImmutable())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): CustomProperties = apply {
                    if (validated) {
                        return@apply
                    }

                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = additionalProperties.count { (_, value) ->
                    !value.isNull() && !value.isMissing()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is CustomProperties &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "CustomProperties{additionalProperties=$additionalProperties}"
            }

            /** Any JSON value: string, number, boolean, array, object, or null. */
            @JsonDeserialize(using = IsBot.Deserializer::class)
            @JsonSerialize(using = IsBot.Serializer::class)
            class IsBot
            private constructor(
                private val string: String? = null,
                private val double: Double? = null,
                private val boolean: Boolean? = null,
                private val jsonValues: List<JsonValue>? = null,
                private val unionMember4: UnionMember4? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): String? = string

                fun double(): Double? = double

                fun boolean(): Boolean? = boolean

                fun jsonValues(): List<JsonValue>? = jsonValues

                fun unionMember4(): UnionMember4? = unionMember4

                fun isString(): Boolean = string != null

                fun isDouble(): Boolean = double != null

                fun isBoolean(): Boolean = boolean != null

                fun isJsonValues(): Boolean = jsonValues != null

                fun isUnionMember4(): Boolean = unionMember4 != null

                fun asString(): String = string.getOrThrow("string")

                fun asDouble(): Double = double.getOrThrow("double")

                fun asBoolean(): Boolean = boolean.getOrThrow("boolean")

                fun asJsonValues(): List<JsonValue> = jsonValues.getOrThrow("jsonValues")

                fun asUnionMember4(): UnionMember4 = unionMember4.getOrThrow("unionMember4")

                fun _json(): JsonValue? = _json

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```kotlin
                 * import com.oursprivacy.core.JsonValue
                 *
                 * val result: String? = isBot.accept(object : IsBot.Visitor<String?> {
                 *     override fun visitString(string: String): String? = string.toString()
                 *
                 *     // ...
                 *
                 *     override fun unknown(json: JsonValue?): String? {
                 *         // Or inspect the `json`.
                 *         return null
                 *     }
                 * })
                 * ```
                 *
                 * @throws OursPrivacyInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        double != null -> visitor.visitDouble(double)
                        boolean != null -> visitor.visitBoolean(boolean)
                        jsonValues != null -> visitor.visitJsonValues(jsonValues)
                        unionMember4 != null -> visitor.visitUnionMember4(unionMember4)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): IsBot = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitDouble(double: Double) {}

                            override fun visitBoolean(boolean: Boolean) {}

                            override fun visitJsonValues(jsonValues: List<JsonValue>) {}

                            override fun visitUnionMember4(unionMember4: UnionMember4) {
                                unionMember4.validate()
                            }
                        }
                    )
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    accept(
                        object : Visitor<Int> {
                            override fun visitString(string: String) = 1

                            override fun visitDouble(double: Double) = 1

                            override fun visitBoolean(boolean: Boolean) = 1

                            override fun visitJsonValues(jsonValues: List<JsonValue>) =
                                jsonValues.size

                            override fun visitUnionMember4(unionMember4: UnionMember4) =
                                unionMember4.validity()

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is IsBot &&
                        string == other.string &&
                        double == other.double &&
                        boolean == other.boolean &&
                        jsonValues == other.jsonValues &&
                        unionMember4 == other.unionMember4
                }

                override fun hashCode(): Int =
                    Objects.hash(string, double, boolean, jsonValues, unionMember4)

                override fun toString(): String =
                    when {
                        string != null -> "IsBot{string=$string}"
                        double != null -> "IsBot{double=$double}"
                        boolean != null -> "IsBot{boolean=$boolean}"
                        jsonValues != null -> "IsBot{jsonValues=$jsonValues}"
                        unionMember4 != null -> "IsBot{unionMember4=$unionMember4}"
                        _json != null -> "IsBot{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid IsBot")
                    }

                companion object {

                    fun ofString(string: String) = IsBot(string = string)

                    fun ofDouble(double: Double) = IsBot(double = double)

                    fun ofBoolean(boolean: Boolean) = IsBot(boolean = boolean)

                    fun ofJsonValues(jsonValues: List<JsonValue>) =
                        IsBot(jsonValues = jsonValues.toImmutable())

                    fun ofUnionMember4(unionMember4: UnionMember4) =
                        IsBot(unionMember4 = unionMember4)
                }

                /**
                 * An interface that defines how to map each variant of [IsBot] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T

                    fun visitDouble(double: Double): T

                    fun visitBoolean(boolean: Boolean): T

                    fun visitJsonValues(jsonValues: List<JsonValue>): T

                    fun visitUnionMember4(unionMember4: UnionMember4): T

                    /**
                     * Maps an unknown variant of [IsBot] to a value of type [T].
                     *
                     * An instance of [IsBot] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * @throws OursPrivacyInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OursPrivacyInvalidDataException("Unknown IsBot: $json")
                    }
                }

                internal class Deserializer : BaseDeserializer<IsBot>(IsBot::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): IsBot {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, jacksonTypeRef<UnionMember4>())?.let {
                                        IsBot(unionMember4 = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                        IsBot(string = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                        IsBot(double = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                                        IsBot(boolean = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<List<JsonValue>>())?.let {
                                        IsBot(jsonValues = it, _json = json)
                                    },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants.
                            0 -> IsBot(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<IsBot>(IsBot::class) {

                    override fun serialize(
                        value: IsBot,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.double != null -> generator.writeObject(value.double)
                            value.boolean != null -> generator.writeObject(value.boolean)
                            value.jsonValues != null -> generator.writeObject(value.jsonValues)
                            value.unionMember4 != null -> generator.writeObject(value.unionMember4)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid IsBot")
                        }
                    }
                }

                class UnionMember4
                @JsonCreator
                private constructor(
                    @com.fasterxml.jackson.annotation.JsonValue
                    private val additionalProperties: Map<String, JsonValue>
                ) {

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [UnionMember4].
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [UnionMember4]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(unionMember4: UnionMember4) = apply {
                            additionalProperties = unionMember4.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [UnionMember4].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): UnionMember4 = UnionMember4(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OursPrivacyInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): UnionMember4 = apply {
                        if (validated) {
                            return@apply
                        }

                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OursPrivacyInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is UnionMember4 &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "UnionMember4{additionalProperties=$additionalProperties}"
                }
            }

            /** Any JSON value: string, number, boolean, array, object, or null. */
            @JsonDeserialize(using = PhoneNumber.Deserializer::class)
            @JsonSerialize(using = PhoneNumber.Serializer::class)
            class PhoneNumber
            private constructor(
                private val string: String? = null,
                private val double: Double? = null,
                private val boolean: Boolean? = null,
                private val jsonValues: List<JsonValue>? = null,
                private val unionMember4: UnionMember4? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): String? = string

                fun double(): Double? = double

                fun boolean(): Boolean? = boolean

                fun jsonValues(): List<JsonValue>? = jsonValues

                fun unionMember4(): UnionMember4? = unionMember4

                fun isString(): Boolean = string != null

                fun isDouble(): Boolean = double != null

                fun isBoolean(): Boolean = boolean != null

                fun isJsonValues(): Boolean = jsonValues != null

                fun isUnionMember4(): Boolean = unionMember4 != null

                fun asString(): String = string.getOrThrow("string")

                fun asDouble(): Double = double.getOrThrow("double")

                fun asBoolean(): Boolean = boolean.getOrThrow("boolean")

                fun asJsonValues(): List<JsonValue> = jsonValues.getOrThrow("jsonValues")

                fun asUnionMember4(): UnionMember4 = unionMember4.getOrThrow("unionMember4")

                fun _json(): JsonValue? = _json

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```kotlin
                 * import com.oursprivacy.core.JsonValue
                 *
                 * val result: String? = phoneNumber.accept(object : PhoneNumber.Visitor<String?> {
                 *     override fun visitString(string: String): String? = string.toString()
                 *
                 *     // ...
                 *
                 *     override fun unknown(json: JsonValue?): String? {
                 *         // Or inspect the `json`.
                 *         return null
                 *     }
                 * })
                 * ```
                 *
                 * @throws OursPrivacyInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        double != null -> visitor.visitDouble(double)
                        boolean != null -> visitor.visitBoolean(boolean)
                        jsonValues != null -> visitor.visitJsonValues(jsonValues)
                        unionMember4 != null -> visitor.visitUnionMember4(unionMember4)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): PhoneNumber = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitDouble(double: Double) {}

                            override fun visitBoolean(boolean: Boolean) {}

                            override fun visitJsonValues(jsonValues: List<JsonValue>) {}

                            override fun visitUnionMember4(unionMember4: UnionMember4) {
                                unionMember4.validate()
                            }
                        }
                    )
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    accept(
                        object : Visitor<Int> {
                            override fun visitString(string: String) = 1

                            override fun visitDouble(double: Double) = 1

                            override fun visitBoolean(boolean: Boolean) = 1

                            override fun visitJsonValues(jsonValues: List<JsonValue>) =
                                jsonValues.size

                            override fun visitUnionMember4(unionMember4: UnionMember4) =
                                unionMember4.validity()

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is PhoneNumber &&
                        string == other.string &&
                        double == other.double &&
                        boolean == other.boolean &&
                        jsonValues == other.jsonValues &&
                        unionMember4 == other.unionMember4
                }

                override fun hashCode(): Int =
                    Objects.hash(string, double, boolean, jsonValues, unionMember4)

                override fun toString(): String =
                    when {
                        string != null -> "PhoneNumber{string=$string}"
                        double != null -> "PhoneNumber{double=$double}"
                        boolean != null -> "PhoneNumber{boolean=$boolean}"
                        jsonValues != null -> "PhoneNumber{jsonValues=$jsonValues}"
                        unionMember4 != null -> "PhoneNumber{unionMember4=$unionMember4}"
                        _json != null -> "PhoneNumber{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid PhoneNumber")
                    }

                companion object {

                    fun ofString(string: String) = PhoneNumber(string = string)

                    fun ofDouble(double: Double) = PhoneNumber(double = double)

                    fun ofBoolean(boolean: Boolean) = PhoneNumber(boolean = boolean)

                    fun ofJsonValues(jsonValues: List<JsonValue>) =
                        PhoneNumber(jsonValues = jsonValues.toImmutable())

                    fun ofUnionMember4(unionMember4: UnionMember4) =
                        PhoneNumber(unionMember4 = unionMember4)
                }

                /**
                 * An interface that defines how to map each variant of [PhoneNumber] to a value of
                 * type [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T

                    fun visitDouble(double: Double): T

                    fun visitBoolean(boolean: Boolean): T

                    fun visitJsonValues(jsonValues: List<JsonValue>): T

                    fun visitUnionMember4(unionMember4: UnionMember4): T

                    /**
                     * Maps an unknown variant of [PhoneNumber] to a value of type [T].
                     *
                     * An instance of [PhoneNumber] can contain an unknown variant if it was
                     * deserialized from data that doesn't match any known variant. For example, if
                     * the SDK is on an older version than the API, then the API may respond with
                     * new variants that the SDK is unaware of.
                     *
                     * @throws OursPrivacyInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OursPrivacyInvalidDataException("Unknown PhoneNumber: $json")
                    }
                }

                internal class Deserializer : BaseDeserializer<PhoneNumber>(PhoneNumber::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): PhoneNumber {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, jacksonTypeRef<UnionMember4>())?.let {
                                        PhoneNumber(unionMember4 = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                        PhoneNumber(string = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                        PhoneNumber(double = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                                        PhoneNumber(boolean = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<List<JsonValue>>())?.let {
                                        PhoneNumber(jsonValues = it, _json = json)
                                    },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants.
                            0 -> PhoneNumber(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<PhoneNumber>(PhoneNumber::class) {

                    override fun serialize(
                        value: PhoneNumber,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.double != null -> generator.writeObject(value.double)
                            value.boolean != null -> generator.writeObject(value.boolean)
                            value.jsonValues != null -> generator.writeObject(value.jsonValues)
                            value.unionMember4 != null -> generator.writeObject(value.unionMember4)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid PhoneNumber")
                        }
                    }
                }

                class UnionMember4
                @JsonCreator
                private constructor(
                    @com.fasterxml.jackson.annotation.JsonValue
                    private val additionalProperties: Map<String, JsonValue>
                ) {

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [UnionMember4].
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [UnionMember4]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(unionMember4: UnionMember4) = apply {
                            additionalProperties = unionMember4.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [UnionMember4].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): UnionMember4 = UnionMember4(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OursPrivacyInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): UnionMember4 = apply {
                        if (validated) {
                            return@apply
                        }

                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OursPrivacyInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is UnionMember4 &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "UnionMember4{additionalProperties=$additionalProperties}"
                }
            }

            /** Any JSON value: string, number, boolean, array, object, or null. */
            @JsonDeserialize(using = Zip.Deserializer::class)
            @JsonSerialize(using = Zip.Serializer::class)
            class Zip
            private constructor(
                private val string: String? = null,
                private val double: Double? = null,
                private val boolean: Boolean? = null,
                private val jsonValues: List<JsonValue>? = null,
                private val unionMember4: UnionMember4? = null,
                private val _json: JsonValue? = null,
            ) {

                fun string(): String? = string

                fun double(): Double? = double

                fun boolean(): Boolean? = boolean

                fun jsonValues(): List<JsonValue>? = jsonValues

                fun unionMember4(): UnionMember4? = unionMember4

                fun isString(): Boolean = string != null

                fun isDouble(): Boolean = double != null

                fun isBoolean(): Boolean = boolean != null

                fun isJsonValues(): Boolean = jsonValues != null

                fun isUnionMember4(): Boolean = unionMember4 != null

                fun asString(): String = string.getOrThrow("string")

                fun asDouble(): Double = double.getOrThrow("double")

                fun asBoolean(): Boolean = boolean.getOrThrow("boolean")

                fun asJsonValues(): List<JsonValue> = jsonValues.getOrThrow("jsonValues")

                fun asUnionMember4(): UnionMember4 = unionMember4.getOrThrow("unionMember4")

                fun _json(): JsonValue? = _json

                /**
                 * Maps this instance's current variant to a value of type [T] using the given
                 * [visitor].
                 *
                 * Note that this method is _not_ forwards compatible with new variants from the
                 * API, unless [visitor] overrides [Visitor.unknown]. To handle variants not known
                 * to this version of the SDK gracefully, consider overriding [Visitor.unknown]:
                 * ```kotlin
                 * import com.oursprivacy.core.JsonValue
                 *
                 * val result: String? = zip.accept(object : Zip.Visitor<String?> {
                 *     override fun visitString(string: String): String? = string.toString()
                 *
                 *     // ...
                 *
                 *     override fun unknown(json: JsonValue?): String? {
                 *         // Or inspect the `json`.
                 *         return null
                 *     }
                 * })
                 * ```
                 *
                 * @throws OursPrivacyInvalidDataException if [Visitor.unknown] is not overridden in
                 *   [visitor] and the current variant is unknown.
                 */
                fun <T> accept(visitor: Visitor<T>): T =
                    when {
                        string != null -> visitor.visitString(string)
                        double != null -> visitor.visitDouble(double)
                        boolean != null -> visitor.visitBoolean(boolean)
                        jsonValues != null -> visitor.visitJsonValues(jsonValues)
                        unionMember4 != null -> visitor.visitUnionMember4(unionMember4)
                        else -> visitor.unknown(_json)
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws OursPrivacyInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Zip = apply {
                    if (validated) {
                        return@apply
                    }

                    accept(
                        object : Visitor<Unit> {
                            override fun visitString(string: String) {}

                            override fun visitDouble(double: Double) {}

                            override fun visitBoolean(boolean: Boolean) {}

                            override fun visitJsonValues(jsonValues: List<JsonValue>) {}

                            override fun visitUnionMember4(unionMember4: UnionMember4) {
                                unionMember4.validate()
                            }
                        }
                    )
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: OursPrivacyInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    accept(
                        object : Visitor<Int> {
                            override fun visitString(string: String) = 1

                            override fun visitDouble(double: Double) = 1

                            override fun visitBoolean(boolean: Boolean) = 1

                            override fun visitJsonValues(jsonValues: List<JsonValue>) =
                                jsonValues.size

                            override fun visitUnionMember4(unionMember4: UnionMember4) =
                                unionMember4.validity()

                            override fun unknown(json: JsonValue?) = 0
                        }
                    )

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Zip &&
                        string == other.string &&
                        double == other.double &&
                        boolean == other.boolean &&
                        jsonValues == other.jsonValues &&
                        unionMember4 == other.unionMember4
                }

                override fun hashCode(): Int =
                    Objects.hash(string, double, boolean, jsonValues, unionMember4)

                override fun toString(): String =
                    when {
                        string != null -> "Zip{string=$string}"
                        double != null -> "Zip{double=$double}"
                        boolean != null -> "Zip{boolean=$boolean}"
                        jsonValues != null -> "Zip{jsonValues=$jsonValues}"
                        unionMember4 != null -> "Zip{unionMember4=$unionMember4}"
                        _json != null -> "Zip{_unknown=$_json}"
                        else -> throw IllegalStateException("Invalid Zip")
                    }

                companion object {

                    fun ofString(string: String) = Zip(string = string)

                    fun ofDouble(double: Double) = Zip(double = double)

                    fun ofBoolean(boolean: Boolean) = Zip(boolean = boolean)

                    fun ofJsonValues(jsonValues: List<JsonValue>) =
                        Zip(jsonValues = jsonValues.toImmutable())

                    fun ofUnionMember4(unionMember4: UnionMember4) =
                        Zip(unionMember4 = unionMember4)
                }

                /**
                 * An interface that defines how to map each variant of [Zip] to a value of type
                 * [T].
                 */
                interface Visitor<out T> {

                    fun visitString(string: String): T

                    fun visitDouble(double: Double): T

                    fun visitBoolean(boolean: Boolean): T

                    fun visitJsonValues(jsonValues: List<JsonValue>): T

                    fun visitUnionMember4(unionMember4: UnionMember4): T

                    /**
                     * Maps an unknown variant of [Zip] to a value of type [T].
                     *
                     * An instance of [Zip] can contain an unknown variant if it was deserialized
                     * from data that doesn't match any known variant. For example, if the SDK is on
                     * an older version than the API, then the API may respond with new variants
                     * that the SDK is unaware of.
                     *
                     * @throws OursPrivacyInvalidDataException in the default implementation.
                     */
                    fun unknown(json: JsonValue?): T {
                        throw OursPrivacyInvalidDataException("Unknown Zip: $json")
                    }
                }

                internal class Deserializer : BaseDeserializer<Zip>(Zip::class) {

                    override fun ObjectCodec.deserialize(node: JsonNode): Zip {
                        val json = JsonValue.fromJsonNode(node)

                        val bestMatches =
                            sequenceOf(
                                    tryDeserialize(node, jacksonTypeRef<UnionMember4>())?.let {
                                        Zip(unionMember4 = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                        Zip(string = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                        Zip(double = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                                        Zip(boolean = it, _json = json)
                                    },
                                    tryDeserialize(node, jacksonTypeRef<List<JsonValue>>())?.let {
                                        Zip(jsonValues = it, _json = json)
                                    },
                                )
                                .filterNotNull()
                                .allMaxBy { it.validity() }
                                .toList()
                        return when (bestMatches.size) {
                            // This can happen if what we're deserializing is completely
                            // incompatible with all the possible variants.
                            0 -> Zip(_json = json)
                            1 -> bestMatches.single()
                            // If there's more than one match with the highest validity, then use
                            // the first completely valid match, or simply the first match if none
                            // are completely valid.
                            else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                        }
                    }
                }

                internal class Serializer : BaseSerializer<Zip>(Zip::class) {

                    override fun serialize(
                        value: Zip,
                        generator: JsonGenerator,
                        provider: SerializerProvider,
                    ) {
                        when {
                            value.string != null -> generator.writeObject(value.string)
                            value.double != null -> generator.writeObject(value.double)
                            value.boolean != null -> generator.writeObject(value.boolean)
                            value.jsonValues != null -> generator.writeObject(value.jsonValues)
                            value.unionMember4 != null -> generator.writeObject(value.unionMember4)
                            value._json != null -> generator.writeObject(value._json)
                            else -> throw IllegalStateException("Invalid Zip")
                        }
                    }
                }

                class UnionMember4
                @JsonCreator
                private constructor(
                    @com.fasterxml.jackson.annotation.JsonValue
                    private val additionalProperties: Map<String, JsonValue>
                ) {

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of [UnionMember4].
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [UnionMember4]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(unionMember4: UnionMember4) = apply {
                            additionalProperties = unionMember4.additionalProperties.toMutableMap()
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [UnionMember4].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): UnionMember4 = UnionMember4(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws OursPrivacyInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): UnionMember4 = apply {
                        if (validated) {
                            return@apply
                        }

                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: OursPrivacyInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is UnionMember4 &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "UnionMember4{additionalProperties=$additionalProperties}"
                }
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UserProperties &&
                    _efTransactionId == other._efTransactionId &&
                    adId == other.adId &&
                    adct == other.adct &&
                    admitadUid == other.admitadUid &&
                    adsetId == other.adsetId &&
                    affiliatlyV3 == other.affiliatlyV3 &&
                    alart == other.alart &&
                    aleid == other.aleid &&
                    axwrt == other.axwrt &&
                    basisCid == other.basisCid &&
                    beeswaxAuctionId == other.beeswaxAuctionId &&
                    campaignId == other.campaignId &&
                    city == other.city &&
                    clickid == other.clickid &&
                    clid == other.clid &&
                    companyName == other.companyName &&
                    consent == other.consent &&
                    country == other.country &&
                    customProperties == other.customProperties &&
                    dateOfBirth == other.dateOfBirth &&
                    dclid == other.dclid &&
                    email == other.email &&
                    epik == other.epik &&
                    externalId == other.externalId &&
                    fbc == other.fbc &&
                    fbclid == other.fbclid &&
                    fbp == other.fbp &&
                    firstName == other.firstName &&
                    gadSource == other.gadSource &&
                    gbraid == other.gbraid &&
                    gcRefId == other.gcRefId &&
                    gclid == other.gclid &&
                    gender == other.gender &&
                    graid == other.graid &&
                    grclid == other.grclid &&
                    imRef == other.imRef &&
                    ip == other.ip &&
                    irclickid == other.irclickid &&
                    isBot == other.isBot &&
                    jobTitle == other.jobTitle &&
                    katalysOfferId == other.katalysOfferId &&
                    katalysPublisherId == other.katalysPublisherId &&
                    katalysTransactionId == other.katalysTransactionId &&
                    lastName == other.lastName &&
                    liFatId == other.liFatId &&
                    msclkid == other.msclkid &&
                    ndclid == other.ndclid &&
                    obClickId == other.obClickId &&
                    oppref == other.oppref &&
                    phoneNumber == other.phoneNumber &&
                    qclid == other.qclid &&
                    rdtCid == other.rdtCid &&
                    referrer == other.referrer &&
                    referringDomain == other.referringDomain &&
                    renshuUid == other.renshuUid &&
                    sacid == other.sacid &&
                    sccid == other.sccid &&
                    sid == other.sid &&
                    state == other.state &&
                    ttclid == other.ttclid &&
                    ttdImpressionId == other.ttdImpressionId &&
                    twclid == other.twclid &&
                    userAgent == other.userAgent &&
                    userAgentFullList == other.userAgentFullList &&
                    utmCampaign == other.utmCampaign &&
                    utmContent == other.utmContent &&
                    utmMedium == other.utmMedium &&
                    utmName == other.utmName &&
                    utmSource == other.utmSource &&
                    utmTerm == other.utmTerm &&
                    viantClickId == other.viantClickId &&
                    viantImpressionId == other.viantImpressionId &&
                    wbraid == other.wbraid &&
                    ylpcid == other.ylpcid &&
                    zip == other.zip &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    _efTransactionId,
                    adId,
                    adct,
                    admitadUid,
                    adsetId,
                    affiliatlyV3,
                    alart,
                    aleid,
                    axwrt,
                    basisCid,
                    beeswaxAuctionId,
                    campaignId,
                    city,
                    clickid,
                    clid,
                    companyName,
                    consent,
                    country,
                    customProperties,
                    dateOfBirth,
                    dclid,
                    email,
                    epik,
                    externalId,
                    fbc,
                    fbclid,
                    fbp,
                    firstName,
                    gadSource,
                    gbraid,
                    gcRefId,
                    gclid,
                    gender,
                    graid,
                    grclid,
                    imRef,
                    ip,
                    irclickid,
                    isBot,
                    jobTitle,
                    katalysOfferId,
                    katalysPublisherId,
                    katalysTransactionId,
                    lastName,
                    liFatId,
                    msclkid,
                    ndclid,
                    obClickId,
                    oppref,
                    phoneNumber,
                    qclid,
                    rdtCid,
                    referrer,
                    referringDomain,
                    renshuUid,
                    sacid,
                    sccid,
                    sid,
                    state,
                    ttclid,
                    ttdImpressionId,
                    twclid,
                    userAgent,
                    userAgentFullList,
                    utmCampaign,
                    utmContent,
                    utmMedium,
                    utmName,
                    utmSource,
                    utmTerm,
                    viantClickId,
                    viantImpressionId,
                    wbraid,
                    ylpcid,
                    zip,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UserProperties{_efTransactionId=$_efTransactionId, adId=$adId, adct=$adct, admitadUid=$admitadUid, adsetId=$adsetId, affiliatlyV3=$affiliatlyV3, alart=$alart, aleid=$aleid, axwrt=$axwrt, basisCid=$basisCid, beeswaxAuctionId=$beeswaxAuctionId, campaignId=$campaignId, city=$city, clickid=$clickid, clid=$clid, companyName=$companyName, consent=$consent, country=$country, customProperties=$customProperties, dateOfBirth=$dateOfBirth, dclid=$dclid, email=$email, epik=$epik, externalId=$externalId, fbc=$fbc, fbclid=$fbclid, fbp=$fbp, firstName=$firstName, gadSource=$gadSource, gbraid=$gbraid, gcRefId=$gcRefId, gclid=$gclid, gender=$gender, graid=$graid, grclid=$grclid, imRef=$imRef, ip=$ip, irclickid=$irclickid, isBot=$isBot, jobTitle=$jobTitle, katalysOfferId=$katalysOfferId, katalysPublisherId=$katalysPublisherId, katalysTransactionId=$katalysTransactionId, lastName=$lastName, liFatId=$liFatId, msclkid=$msclkid, ndclid=$ndclid, obClickId=$obClickId, oppref=$oppref, phoneNumber=$phoneNumber, qclid=$qclid, rdtCid=$rdtCid, referrer=$referrer, referringDomain=$referringDomain, renshuUid=$renshuUid, sacid=$sacid, sccid=$sccid, sid=$sid, state=$state, ttclid=$ttclid, ttdImpressionId=$ttdImpressionId, twclid=$twclid, userAgent=$userAgent, userAgentFullList=$userAgentFullList, utmCampaign=$utmCampaign, utmContent=$utmContent, utmMedium=$utmMedium, utmName=$utmName, utmSource=$utmSource, utmTerm=$utmTerm, viantClickId=$viantClickId, viantImpressionId=$viantImpressionId, wbraid=$wbraid, ylpcid=$ylpcid, zip=$zip, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Event &&
                distinctId == other.distinctId &&
                event == other.event &&
                defaultProperties == other.defaultProperties &&
                email == other.email &&
                eventProperties == other.eventProperties &&
                externalId == other.externalId &&
                identityContext == other.identityContext &&
                time == other.time &&
                userId == other.userId &&
                userProperties == other.userProperties &&
                visitorId == other.visitorId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                distinctId,
                event,
                defaultProperties,
                email,
                eventProperties,
                externalId,
                identityContext,
                time,
                userId,
                userProperties,
                visitorId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Event{distinctId=$distinctId, event=$event, defaultProperties=$defaultProperties, email=$email, eventProperties=$eventProperties, externalId=$externalId, identityContext=$identityContext, time=$time, userId=$userId, userProperties=$userProperties, visitorId=$visitorId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BatchCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BatchCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
