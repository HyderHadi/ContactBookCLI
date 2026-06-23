package xyz.hyderhadi


enum class UiOperations(val opcode: Int?) {
    EXIT(0),
    ADD(1),
    DUMP(2),
    REMOVE(3),
    SEARCH(4)
}


class ViewModel(contacts: Repository) {

    private var _opCodes: Int? = null

    val readListContacts = contacts.readContacts().toList()

}
