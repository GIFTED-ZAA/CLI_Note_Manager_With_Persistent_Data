import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File


@Serializable
data class Note(
    var id: Int,
    val title: String,
    val content: String
)

fun loadNotes(): List<Note> {
    val file= File("notes.json")
    if(!file.exists()){return emptyList()}
    return prettyJson.decodeFromString<List<Note>>(file.readText())
}
@OptIn(ExperimentalSerializationApi::class)
val prettyJson = Json {
    prettyPrint = true
    prettyPrintIndent = "  "
}
fun saveNotes(notes: List<Note>){
    File("notes.json").writeText(prettyJson.encodeToString(notes))
}
fun saveNote(note: Note){
    val notes=loadNotes().toMutableList()
    notes.add(note)
    saveNotes(notes)
}
