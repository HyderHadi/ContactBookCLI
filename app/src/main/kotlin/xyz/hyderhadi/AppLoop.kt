package xyz.hyderhadi


fun appLoop(cli: ContactCLI, repository: Repository) {

    cli.message("Welcome to Contact Book\n")


    while (true) {


        cli.message("ContactBook>> ")
        val opCode = cli.opCodeInput() ?: continue
        when (opCode) {
            1 -> {
                cli.message("Enter contact name: ")
                val name = cli.stringInput()
                cli.message("Enter phone number: ")
                val phone = cli.intInput()
                repository.addContact(name, phone)
                cli.message("DONE\n")
            }

            2 -> {
                cli.viewContacts()
            }
        }

    }
}
