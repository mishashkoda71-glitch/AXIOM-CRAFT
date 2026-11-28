package com.movtery.zalithlauncher.axiom.visuals

import java.io.File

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
            if (target.exists() && !target.delete()) error("Could not replace existing profile")
            if (!temporary.renameTo(target)) error("Could not finalize AXIOM VISUALS profile")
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
