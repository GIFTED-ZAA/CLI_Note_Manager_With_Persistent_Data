import kotlinx.serialization.encodeToString

fun main() {
    println("=========WELCOME TO PERSISTENT DATA STORAGE NOTE MANAGER-CLI VERSION=========")
    if ((loadNotes().toList()).isNotEmpty()){
        print(prettyJson.encodeToString(loadNotes()))
    }else{
        println("YOUR NOTE MANAGER IS EMPTY ")
    }
    println()
    mainWorkingFlow()
    println("YOUR FINAL NOTES")
    println(prettyJson.encodeToString(loadNotes()))
}