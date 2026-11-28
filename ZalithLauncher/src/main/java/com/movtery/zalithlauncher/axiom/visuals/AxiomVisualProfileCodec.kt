package com.movtery.zalithlauncher.axiom.visuals

import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/**
 * Stable JSON boundary for AXIOM VISUALS profiles.
 * Unknown keys are ignored to allow additive profile evolution.
 */
object AxiomVisualProfileCodec {
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    fun encode(profile: AxiomVisualProfile): String {
        require(profile.validate().isEmpty()) { profile.validate().joinToString() }
        return json.encodeToString(AxiomVisualProfile.serializer(), profile)
    }

    fun decode(source: String): AxiomVisualProfile {
        val profile = try {
            json.decodeFromString(AxiomVisualProfile.serializer(), source)
        } catch (exception: SerializationException) {
            throw IllegalArgumentException("Invalid AXIOM VISUALS profile JSON", exception)
        }
        val errors = profile.validate()
        require(errors.isEmpty()) { errors.joinToString() }
        return profile
    }
}
