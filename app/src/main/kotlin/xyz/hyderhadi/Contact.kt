package xyz.hyderhadi


data class Contact(
    val id: Long,
    val name: String,
    var phoneNum: Long
)


class Repository {

    private val _contacts: MutableList<Contact> = mutableListOf()

    fun readContacts(): List<Contact> = _contacts.toList()

    private var _id = _contacts.size.toLong()

    fun addContact(
        name: String,
        phoneNum: Long
    ) {
        _contacts.add(Contact(_id++, name, phoneNum))
    }

    fun searchContact(query: String): List<Contact> {

        val searchResult = _contacts.filter {
            it.name.contains(query, ignoreCase = true)
        }

        return searchResult
    }

    fun removeContact(index: Long): Boolean {


        val matchedContact: Contact? = _contacts.find { it.id == index }

        if (matchedContact != null) {
            _contacts.remove(matchedContact)
            return true
        }
        return false
    }
}
