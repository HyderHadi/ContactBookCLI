package xyz.hyderhadi

class ContactCLI(val repository: Repository) {


    fun viewContacts() {
        repository.readContacts().forEach {
            println("id: ${it.id}. ${it.name} ${it.phoneNum}")
        }
    }

    fun message(message: String) {
        print(message)
    }

    fun opCodeInput(): Int? {
        val opcode = readln().toIntOrNull()

        if (opcode == null) {
            message("Invalid input\n")
            return null
        }

        return opcode
    }

    fun stringInput(): String {
        val input = readln()
        return input
    }

    fun intInput(): Long {
        val input = readln().toLongOrNull()

        if (input == null) {
            println("Incorrect Intger Format")
            return -1
        }

        val transformedInput: Long = input
        return transformedInput
    }
}
