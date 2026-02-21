import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

data class Contact(
  val id: Int,
  val name: String,
  val phone: String,
  val email: String,
)

fun getAllContacts(): List<Contact> = transaction {
  Contacts.selectAll().orderBy(Contacts.name).map {
    Contact(it[Contacts.id].value, it[Contacts.name], it[Contacts.phone], it[Contacts.email])
  }
}

fun addContact(name: String, phone: String, email: String) = transaction {
  Contacts.insert {
    it[Contacts.name] = name
    it[Contacts.phone] = phone
    it[Contacts.email] = email
  }
}

fun updateContact(id: Int, name: String, phone: String, email: String) = transaction {
  Contacts.update({ Contacts.id eq id }) {
    it[Contacts.name] = name
    it[Contacts.phone] = phone
    it[Contacts.email] = email
  }
}

fun deleteContact(id: Int) = transaction {
  Contacts.deleteWhere { Contacts.id eq id }
}

fun searchContacts(query: String): List<Contact> = transaction {
  Contacts.selectAll().where {
    (Contacts.name like "%$query%") or
      (Contacts.phone like "%$query%") or
      (Contacts.email like "%$query%")
  }.orderBy(Contacts.name).map {
    Contact(it[Contacts.id].value, it[Contacts.name], it[Contacts.phone], it[Contacts.email])
  }
}
