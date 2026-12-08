import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember


@Composable
fun App() {
    Text(remember {
        "Kotlin ${KotlinVersion.CURRENT}\nJava ${System.getProperty("java.version")}\n${System.getProperty("os.name")}"
    })
}