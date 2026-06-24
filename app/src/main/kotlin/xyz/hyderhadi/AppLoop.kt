package xyz.hyderhadi


fun appLoop(cli: ContactCLI, repository: Repository) {

    cli.message("Welcome to Contact Book\n")


    while (true) {


        cli.message("ContactBook(Enter 5 to show help)>> ")
        val opCode = cli.opCodeInput() ?: continue
        when (opCode) {
            UiOperations.ADD.opcode -> {
                cli.message("Enter contact name: ")
                val name = cli.stringInput()
                cli.message("Enter phone number: ")
                val phone = cli.intInput()
                repository.addContact(name, phone)
                cli.message("DONE\n")
            }

            UiOperations.DUMP.opcode -> {
                cli.viewContacts()
            }

            UiOperations.REMOVE.opcode -> {
                cli.viewContacts()
                cli.message("Enter index of an entry to remove: ")
                val index = cli.intInput()
                if (repository.removeContact(index)) {
                    cli.message("Successful\n")
                } else {
                    cli.message("Failed\n")
                }
            }

            UiOperations.SEARCH.opcode -> {
                cli.message("Enter a query: ")
                val name = cli.stringInput()
                val matched = repository.searchContact(name)
                if (matched.isEmpty()) {
                    cli.message("no macthes\n")
                }
                matched.forEach {
                    println("id: ${it.id}. ${it.name} ${it.phoneNum}")
                }
            }

            UiOperations.HELP.opcode -> {
                cli.message("Commands are: \n")
                cli.message("1 --> Add\n")
                cli.message("2 --> Dump\n")
                cli.message("3 --> Remove\n")
                cli.message("4 --> Search by name\n")
                cli.message("5 --> Help\n")
                cli.message("0 --> Exit program\n")
            }

            UiOperations.EXIT.opcode -> break
        }

    }
}
