package xyz.hyderhadi


fun main() {

    val repo = Repository()
    val cli = ContactCLI(repo)


    appLoop(cli, repo)

}
