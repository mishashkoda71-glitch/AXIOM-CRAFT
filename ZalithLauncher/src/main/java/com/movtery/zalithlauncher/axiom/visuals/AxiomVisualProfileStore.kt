package com.movtery.zalithlauncher.axiom.visuals

import java.io.File
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption.ATOMIC_MOVE
import java.nio.file.StandardCopyOption.REPLACE_EXISTING

/**
 * Small file-backed profile store. The caller supplies an app-private directory.
 * Writes use a temporary sibling file before replacing the target.
 */
class AxiomVisualProfileStore(private val directory: File) {
    fun save(profile: AxiomVisualProfile) {
        require(profile.validate().isEmpty()) { profile.validate().joinToString() }
        require(isSafeName(profile.name)) { "Profile name contains unsupported characters" }
        if (!directory.exists() && !directory.mkdirs()) {
            error("Could not create AXIOM VISUALS profile directory")
        }
        val target = File(directory, "${profile.name}.json")
        val temporary = File(directory, ".${profile.name}.json.tmp")
        try {
            temporary.writeText(AxiomVisualProfileCodec.encode(profile), Charsets.UTF_8)
            try {
                Files.move(temporary.toPath(), target.toPath(), REPLACE_EXISTING, ATOMIC_MOVE)
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(temporary.toPath(), target.toPath(), REPLACE_EXISTING)
            }
        } finally {
            if (temporary.exists()) temporary.delete()
        }
    }

    fun load(name: String): AxiomVisualProfile? {
        require(isSafeName(name)) { "Profile name contains unsupported characters" }
        val file = File(directory, "$name.json")
        if (!file.isFile) return null
        return AxiomVisualProfileCodec.decode(file.readText(Charsets.UTF_8))
    }

    fun listNames(): List<String> = directory.listFiles()
        ?.asSequence()
        ?.filter { it.isFile && it.extension == "json" && isSafeName(it.nameWithoutExtension) }
        ?.map { it.nameWithoutExtension }
        ?.sorted()
        ?.toList()
        ?: emptyList()

    private fun isSafeName(name: String): Boolean =
        name.isNotBlank() && name.length <= 40 &&
            name.all { it.isLetterOrDigit() || it == ' ' || it == '_' || it == '-' }
}
