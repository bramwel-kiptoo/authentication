import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.authentication.presentation.components.QuickActionCard

@Composable
fun HomeScreen(
    onOpenProfile: () -> Unit,
    onOpenSettings: () -> Unit,
    userName: String,
    onNotification: () -> Unit
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Hello, $userName!",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Welcome to your dashboard ",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Quick Actions",
                        style = MaterialTheme.typography.titleLarge
                    )

                 }
            }
        }
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(Modifier.weight(1f)) {
                    QuickActionCard(
                        icon = Icons.Default.Person,
                        title = "Profile",
                        description = "Your account",
                        onClick = onOpenProfile
                    )

                }
                Box(Modifier.weight(1f)) {
                    QuickActionCard(
                        icon = Icons.Default.Settings,
                        title = "Settings",
                        description = "Preferences",
                        onClick = onOpenSettings
                    )
                }
            }
        }
        item {
            Button(
                onClick = onNotification,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Notification")
            }
        }
    }
}














