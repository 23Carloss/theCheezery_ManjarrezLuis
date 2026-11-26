package gonzalez.carlos.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import gonzalez.carlos.navigation.MyApp
import gonzalez.carlos.thecheezery.ui.theme.TheCheezeryTheme
import gonzalez.carlos.viewModel.CheezeryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TheCheezeryTheme {
                Scaffold { innerPadding ->
                    val factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            if (modelClass.isAssignableFrom(CheezeryViewModel::class.java)) {
                                @Suppress("UNCHECKED_CAST")
                                return CheezeryViewModel(applicationContext) as T
                            }
                            throw IllegalArgumentException("ViewModel desconocido")
                        }
                    }
                    MyApp(innerPadding, viewModel<CheezeryViewModel>(factory = factory))
                }
            }
        }
    }
}
