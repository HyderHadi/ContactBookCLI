package xyz.hyderhadi


enum class UiOperations(val opcode: Int?) {
    EXIT(0),
    ADD(1),
    DUMP(2),
    REMOVE(3),
    SEARCH(4),
    HELP(5)
}
