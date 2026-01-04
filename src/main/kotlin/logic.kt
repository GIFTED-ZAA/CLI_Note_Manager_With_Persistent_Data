import kotlinx.serialization.encodeToString

fun askNotes(): MutableList<Note> {
    val existing = loadNotes()
    var nextId = if (existing.isEmpty()) 1 else existing.maxOf { it.id } + 1
//    choice for user to exit out the menu
    var choice: String? =""

    while (choice!="stop"){
        println("Enter your title : ")
        val title= toHandleNullableString()
        println("Enter the content : ")
        val content= toHandleNullableString()
        val note=Note(nextId++,title,content)

        saveNote(note)

        println("==========TYPE STOP TO EXIT THIS MENU==========")
        println("==========           OR              ==========")
        println("==========  PRESS ENTER TO CONTINUE  ==========")
        choice = readlnOrNull()?.lowercase()
        val choiceList=listOf("stop","")
        while (choice !in choiceList){
            println("choose a valid input : ")
            choice=readlnOrNull()?.lowercase()
        }
    }
    return loadNotes().toMutableList()
}
// handles the nullable string and gives out a string
fun toHandleNullableString():String{
    var input=readlnOrNull()
    while (input.isNullOrBlank()){
        println("Please enter a valid input : ")
        input=readlnOrNull()
    }
    return input
}
fun toHandleNullableNumber(): Int{
    while (true){
        val input=readlnOrNull()?.trim()
        if (input.isNullOrBlank()){
            println("Please enter a valid number: ")
            continue
        }
        try {
            return input.toInt()
        }catch (_:NumberFormatException) {
            println("Please enter a valid number :")
        }

    }
}


fun remove(){
    val list=loadNotes().toMutableList()
    print(prettyJson.encodeToString(loadNotes()))
    println()
    println("enter the id of the note you want to remove :  ")
    val id=toHandleNullableNumber()
    val index=list.indexOfFirst { it.id == id }

    val noteList=loadNotes().toMutableList()
    noteList.removeAt(index=index)
    saveNotes(noteList)
    println("note manager updated, here are your updated notes")
    print(prettyJson.encodeToString(loadNotes()))
}
fun edit(){
    val list= loadNotes().toMutableList()
    print(prettyJson.encodeToString(loadNotes()))
    println()
    println("enter the id of the note that you want to edit: ")
    var id=toHandleNullableNumber()
    while(list.none { it.id == id }){
        println("choose a valid note id :")
        id=toHandleNullableNumber()
    }
    val index=list.indexOfFirst { it.id==id }

    println("${list[index].title} is the title of existing note")
    println("${list[index].content} is the content of existing note")

    println("new title:")
    val newTitle=toHandleNullableString()
    println("new content:")
    val newContent=toHandleNullableString()

    list.add(Note(index,newTitle, newContent))
    saveNotes(list)
    println("note manager updated, here are your updated notes")
    print(prettyJson.encodeToString(loadNotes()))


}
//handles the input and output for main cli interface(interaction with user)
fun mainWorkingFlow(){
    do {
        var exitCli =""
        while (exitCli != "exit") {
            println("TO ADD NOTES TYPE ADD OR TO CLEAR THE NOTE MANAGER COMPLETELY TYPE DELETE : ")
            var userChoice = toHandleNullableString().trim().lowercase()
            while (true) {
                when (userChoice) {
                    "add" -> {
                        askNotes()
                        println("To remove or edit a note ")
                        println("press r for remove and x for edit and m to move on from this menu : ")
                        var option = toHandleNullableString().lowercase().trim()

                        val list = listOf("r", "m", "x")
                        while (option !in list) {
                            println("enter valid input: ")
                            option = toHandleNullableString().trim().lowercase()
                        }

                        when (option) {
                            "r" -> remove()
                            "x" -> edit()
                            "m" -> print("")
                        }
                        break
                    }

                    "delete" -> {
                        saveNotes(emptyList())
                        println("YOUR NOTES HAVE BEEN DELETED")
                        break
                    }
                }
                println("Please enter a valid option (ADD OR DELETE) : ")
                userChoice = toHandleNullableString().trim().lowercase()
            }
            println()
            println("type exit to exit the input window or type add to add notes again : ")
            val exitCliList=listOf("exit", "add")
            exitCli = toHandleNullableString().lowercase().trim()
            while (exitCli !in exitCliList){
                println("enter valid input(add or exit): ")
                exitCli = toHandleNullableString().lowercase().trim()
                }
            }


        println("=============================================================================================")
        println(prettyJson.encodeToString(loadNotes()))
        println()
        println("==============================================================================================")
        println("type end to exit this cli or type add to continue : ")
        var continueOrExitCli=toHandleNullableString().lowercase().trim()
        val continueOrExitCliList=listOf("end", "add")
    while(continueOrExitCli !in (continueOrExitCliList)){
        println("enter valid input (TYPE ADD TO CONTINUE OR TYPE END TO EXIT) : ")
        continueOrExitCli=toHandleNullableString().lowercase().trim()
        }
    }while(continueOrExitCli=="add")
}




