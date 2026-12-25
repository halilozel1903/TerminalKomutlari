package hsmnzaydn.serkanozaydin.net

import java.io.File
import java.util.Locale
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/** A text in both languages of the app. */
@Serializable
data class Translated(val en: String, val tr: String) {
    fun forLocale(locale: Locale): String = if (locale.language == "tr") tr else en
}

@Serializable
data class Command(val command: String, val does: Translated)

@Serializable
data class Category(val name: Translated, val commands: List<Command>)

fun parseCategories(json: String): List<Category> = Json.decodeFromString(json)

/** Keeps the commands that have every word of [query] in the command or its description. Empty categories go away. */
fun List<Category>.search(query: String, locale: Locale): List<Category> {
    val words = query.lowercase(locale).split(' ').filter(String::isNotBlank)
    if (words.isEmpty()) return filter { it.commands.isNotEmpty() }
    return map { category ->
        category.copy(
            commands = category.commands.filter { command ->
                val text = "${command.command} ${command.does.forLocale(locale)}".lowercase(locale)
                words.all { it in text }
            },
        )
    }.filter { it.commands.isNotEmpty() }
}

/** The commands that the user adds, in a JSON file. */
class OwnCommands(private val file: File) {
    fun load(): List<Command> =
        if (file.exists()) Json.decodeFromString(file.readText()) else emptyList()

    fun save(commands: List<Command>) = file.writeText(Json.encodeToString(commands))
}
