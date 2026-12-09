import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
//import com.example.desktopproject.generated.resources.Res
//import com.example.desktopproject.generated.resources.compose_icon
//import org.jetbrains.compose.resources.painterResource

fun main() = application {
    Window(onCloseRequest = ::exitApplication/*, icon = painterResource(Res.drawable.compose_icon)*/) {
        App()
    }
}
