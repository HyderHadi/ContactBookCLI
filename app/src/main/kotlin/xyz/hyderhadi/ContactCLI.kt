package xyz.hyderhadi

enum class UiOperations(val opcode: Int?) {
    EXIT(0)
}


class ContactCLI(val contactsData: Repository) {

    private var _opCodes: Int? = null

    fun setOpCode(operations: UiOperations) {
        _opCodes = operations.opcode
    }

    fun readOpCode() = _opCodes


    fun viewAllContacts() {
        contactsData.readContact.forEach {
            println("${it.id + 1}. ${it.name} - ${it.phoneNum}")
        }
    }

    fun checkExistSignal(opcode: Int?): Int? {
        if (opcode == UiOperations.EXIT.opcode) {
            return UiOperations.EXIT.opcode
        }
        return null
    }
}
