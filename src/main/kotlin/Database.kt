import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object Contacts : IntIdTable() {
  val name = varchar("name", 100)
  val phone = varchar("phone", 50).default("")
  val email = varchar("email", 100).default("")
}

fun initDatabase() {
  Database.connect("jdbc:sqlite:contacts.db", driver = "org.sqlite.JDBC")
  transaction { SchemaUtils.create(Contacts) }
}
