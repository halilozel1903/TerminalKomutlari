package hsmnzaydn.serkanozaydin.net

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CommandsViewModel(application: Application) : AndroidViewModel(application) {
    private val store = OwnCommands(application.filesDir.resolve("own-commands.json"))
    private val builtIn = MutableStateFlow(emptyList<Category>())
    private val own = MutableStateFlow(emptyList<Command>())

    val query = MutableStateFlow("")

    /** The name of the chosen category, in English. Null shows all of them. */
    val chosen = MutableStateFlow<String?>(null)

    /** Every category, for the chips. The commands of the user come first. */
    val categories: StateFlow<List<Category>> = combine(builtIn, own) { builtIn, own ->
        listOf(Category(Mine, own)) + builtIn
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    /** What the list shows. */
    val visible: StateFlow<List<Category>> = combine(categories, query, chosen) { categories, query, chosen ->
        categories
            .filter { chosen == null || it.name.en == chosen }
            .search(query, Locale.getDefault())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            own.value = store.load()
            builtIn.value = parseCategories(
                application.assets.open("commands.json").bufferedReader().use { it.readText() },
            )
        }
    }

    fun add(command: String, does: String) =
        change(listOf(Command(command.trim(), Translated(does.trim(), does.trim()))) + own.value)

    fun delete(command: Command) = change(own.value - command)

    private fun change(commands: List<Command>) {
        own.value = commands
        viewModelScope.launch(Dispatchers.IO) { synchronized(store) { store.save(own.value) } }
    }

    companion object {
        val Mine = Translated("My commands", "Benim komutlarım")
    }
}
