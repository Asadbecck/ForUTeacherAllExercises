package com.example.githubusers

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.gson.annotations.SerializedName
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import java.io.IOException

// ---------- Data & network ----------

data class User(
    val id: Int,
    val login: String,
    @SerializedName("avatar_url") val avatarUrl: String? = null
)

interface GitHubApi {
    @GET("users")
    suspend fun users(@Query("per_page") perPage: Int): List<User>

    @GET("users/{login}")
    suspend fun user(@Path("login") login: String): User
}

object Api {
    val github: GitHubApi by lazy {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer demo-token")
                    .build()
                chain.proceed(request)
            }
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BASIC
                    else HttpLoggingInterceptor.Level.NONE
                }
            )
            .build()

        Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GitHubApi::class.java)
    }
}

// ---------- State & ViewModel ----------

sealed interface UiState {
    data object Loading : UiState
    data class Success(val users: List<User>, val selected: User? = null) : UiState
    data class Error(val message: String, val isNetwork: Boolean = false, val retries: Int = 0) : UiState
}

class GitHubViewModel(private val api: GitHubApi = Api.github) : ViewModel() {

    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state

    private var retries = 0

    // Runs the block and turns HTTP / network failures into an Error state.
    private fun launchSafely(block: suspend () -> Unit) = viewModelScope.launch {
        try {
            block()
        } catch (e: HttpException) {
            _state.value = UiState.Error("Server error: ${e.code()}", retries = retries)
        } catch (_: IOException) {
            _state.value = UiState.Error("No network", isNetwork = true, retries = ++retries)
        }
    }

    fun load(perPage: Int = 5) = launchSafely {
        _state.value = UiState.Loading
        val users = api.users(perPage)
        retries = 0
        _state.value = UiState.Success(users)
    }

    fun loadUser(login: String) = launchSafely {
        val user = api.user(login)
        (_state.value as? UiState.Success)?.let { _state.value = it.copy(selected = user) }
    }
}

// ---------- UI ----------

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { GitHubScreen() } }
    }
}

@Composable
fun GitHubScreen(vm: GitHubViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) { vm.load() }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Users", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = { vm.loadUser("no-such-login-xyz") }) { Text("404") }
        }

        when (val s = state) {
            UiState.Loading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                CircularProgressIndicator()
            }

            is UiState.Error -> Column(
                Modifier.fillMaxSize(),
                Arrangement.Center,
                Alignment.CenterHorizontally
            ) {
                Text(s.message)
                Spacer(Modifier.height(8.dp))
                if (s.isNetwork && s.retries >= 3) {
                    Button(onClick = {
                        context.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
                    }) { Text("Open Wi-Fi settings") }
                } else {
                    Button(onClick = { vm.load() }) { Text("Retry") }
                }
            }

            is UiState.Success -> {
                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(s.users, key = { it.id }) { user ->
                        Card(Modifier.fillMaxWidth().clickable { vm.loadUser(user.login) }) {
                            Text(user.login, Modifier.padding(12.dp))
                        }
                    }
                }
                s.selected?.let {
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    Text("id: ${it.id} | avatarUrl: ${it.avatarUrl}")
                }
            }
        }
    }
}
