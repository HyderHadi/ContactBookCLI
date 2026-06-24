package xyz.hyderhadi

class ContactCLI(val repository: Repository) {


    fun viewContacts() {
        repository.readContacts().forEach {
            println("${it.id + 1}. ${it.name} ${it.phoneNum}")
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

    fun intInput(): Int {
        val input = readln().toIntOrNull()

        if (input == null) {
            println("Incorrect Intger Format")
            return -1
        }

        val transformedInput: Int = input
        return transformedInput
    }
}
