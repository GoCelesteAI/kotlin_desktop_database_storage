import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppContent() {
  var contacts by remember { mutableStateOf(getAllContacts()) }
  var searchQuery by remember { mutableStateOf("") }
  var showAddDialog by remember { mutableStateOf(false) }
  var editingContact by remember { mutableStateOf<Contact?>(null) }
  var deletingContact by remember { mutableStateOf<Contact?>(null) }

  fun refresh() {
    contacts = if (searchQuery.isBlank()) getAllContacts()
      else searchContacts(searchQuery)
  }

  Scaffold(floatingActionButton = {
    FloatingActionButton(onClick = { showAddDialog = true }) {
      Icon(Icons.Default.Add, "Add Contact")
    }
  }) { padding ->
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it; refresh() },
        label = { Text("Search contacts") },
        modifier = Modifier.fillMaxWidth(),
        leadingIcon = { Icon(Icons.Default.Search, null) },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(onClick = { searchQuery = ""; refresh() }) {
              Icon(Icons.Default.Clear, null)
            }
          }
        },
      )
      Spacer(Modifier.height(16.dp))
      LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(contacts) { contact ->
          ContactCard(contact, { editingContact = contact }, { deletingContact = contact })
        }
      }
    }
  }

  if (showAddDialog) {
    ContactDialog("Add Contact", onDismiss = { showAddDialog = false }) { n, p, e ->
      addContact(n, p, e); showAddDialog = false; refresh()
    }
  }
  editingContact?.let { c ->
    ContactDialog("Edit Contact", c.name, c.phone, c.email, { editingContact = null }) { n, p, e ->
      updateContact(c.id, n, p, e); editingContact = null; refresh()
    }
  }
  deletingContact?.let { c ->
    AlertDialog(
      onDismissRequest = { deletingContact = null },
      title = { Text("Delete Contact") },
      text = { Text("Delete ${c.name}?") },
      confirmButton = {
        TextButton(onClick = { deleteContact(c.id); deletingContact = null; refresh() }) {
          Text("Delete")
        }
      },
      dismissButton = {
        TextButton(onClick = { deletingContact = null }) { Text("Cancel") }
      },
    )
  }
}

@Composable
fun ContactCard(contact: Contact, onEdit: () -> Unit, onDelete: () -> Unit) {
  Card(Modifier.fillMaxWidth()) {
    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
      Column(Modifier.weight(1f)) {
        Text(contact.name, style = MaterialTheme.typography.titleMedium)
        if (contact.phone.isNotEmpty()) Text(contact.phone, style = MaterialTheme.typography.bodyMedium)
        if (contact.email.isNotEmpty()) Text(contact.email, style = MaterialTheme.typography.bodySmall)
      }
      IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, "Edit") }
      IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Delete") }
    }
  }
}

@Composable
fun ContactDialog(
  title: String,
  initialName: String = "",
  initialPhone: String = "",
  initialEmail: String = "",
  onDismiss: () -> Unit,
  onSave: (String, String, String) -> Unit,
) {
  var name by remember { mutableStateOf(initialName) }
  var phone by remember { mutableStateOf(initialPhone) }
  var email by remember { mutableStateOf(initialEmail) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(title) },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Name") })
        OutlinedTextField(phone, { phone = it }, Modifier.fillMaxWidth(), label = { Text("Phone") })
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") })
      }
    },
    confirmButton = {
      TextButton(onClick = { if (name.isNotBlank()) onSave(name, phone, email) }) { Text("Save") }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) { Text("Cancel") }
    },
  )
}
