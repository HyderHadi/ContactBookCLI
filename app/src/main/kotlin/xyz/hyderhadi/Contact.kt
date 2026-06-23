package xyz.hyderhadi


data class Contact(
    val id: Int,
    val name: String,
    var phoneNum: Int
)


class Repository {

    private val _contacts: MutableList<Contact> = mutableListOf()

    fun readContacts(): List<Contact> = _contacts.toList()

    private var _id = _contacts.size

    fun addContact(
        name: String,
        phoneNum: Int
    ) {
        _contacts.add(Contact(_id++, name, phoneNum))
    }

    fun searchContact(query: String): List<Contact> {

        val searchResult = _contacts.filter {
            it.name.contains(query, ignoreCase = true)
        }

        return searchResult
    }

    fun removeContact(index: Int): Boolean {

        val tmpID = index - 1
        val matchedContact: Contact? = _contacts.find { it.id == tmpID }

        if (matchedContact != null) {
            _contacts.remove(matchedContact)
            _id--
            return true
        }
        return false
    }
}
