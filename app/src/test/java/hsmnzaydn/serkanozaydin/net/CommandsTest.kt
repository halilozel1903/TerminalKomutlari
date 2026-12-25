package hsmnzaydn.serkanozaydin.net

import androidx.compose.foundation.layout.size
import java.io.File
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class CommandsTest {
    @get:Rule
    val folder = TemporaryFolder()

    private val turkish = Locale.forLanguageTag("tr")
    private val categories = parseCategories(File("src/main/assets/commands.json").readText())

    private fun found(query: String, locale: Locale) =
        categories.search(query, locale).flatMap(Category::commands).map(Command::command)

    @Test
    fun `no command is there twice or without a text`() {
        val commands = categories.flatMap(Category::commands)
        assertEquals(commands.size, commands.distinctBy(Command::command).size)
        assertTrue(commands.all { it.command.isNotBlank() && it.does.en.isNotBlank() && it.does.tr.isNotBlank() })
    }

    @Test
    fun `search looks at the command and the description`() {
        assertEquals(listOf("ln -s target link"), found("symbolic", Locale.ENGLISH))
        assertEquals(listOf("git stash"), found("STASH", Locale.ENGLISH))
        assertTrue(found("nothing like this", Locale.ENGLISH).isEmpty())
    }

    @Test
    fun `search follows the language`() {
        assertEquals(listOf("ln -s target link"), found("SEMBOLİK", turkish))
        assertTrue(found("sembolik", Locale.ENGLISH).isEmpty())
    }

    @Test
    fun `own commands are stored`() {
        val file = folder.root.resolve("own.json")
        assertTrue(OwnCommands(file).load().isEmpty())
        val command = Command("ls", Translated("List", "List"))
        OwnCommands(file).save(listOf(command))
        assertEquals(listOf(command), OwnCommands(file).load())
    }
}
