package xyz.hyderhadi


data class Contact(
    val id: Int,
    val name: String,
    var phoneNum: Int
)


class Repository {

    private val _contacts: MutableList<Contact> = mutableListOf()
    val readContact = _contacts

    private var _id = _contacts.size

    fun addContact(
        name: String,
        phoneNum: Int
    ) {
        _contacts.add(Contact(_id++, name, phoneNum))
    }
}
