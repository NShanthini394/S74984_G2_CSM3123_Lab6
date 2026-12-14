package my.edu.my.campusconnect.partC

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import retrofit2.HttpException
import com.google.gson.JsonParseException
import java.io.IOException
import my.edu.my.campusconnect.databinding.ActivityRetrofitBinding

class RetrofitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRetrofitBinding

    private val adapter = UserAdapter()

    private var lastAction: () -> Unit = {
        loadUsers()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRetrofitBinding.inflate(layoutInflater)

        setContentView(binding.root)

        title = "C1 - Retrofit and OkHttp"

        // Setup RecyclerView
        binding.rvUsers.layoutManager =
            LinearLayoutManager(this)

        binding.rvUsers.adapter = adapter

        // Load users button
        binding.btnLoad.setOnClickListener {

            lastAction = {
                loadUsers()
            }

            lastAction()
        }

        // Request missing user button
        binding.btnBad.setOnClickListener {

            lastAction = {
                loadMissingUser()
            }

            lastAction()
        }

        // Retry button
        binding.btnRetry.setOnClickListener {

            lastAction()
        }
    }

    // Get all users
    private fun loadUsers() {

        request {
            val users = ApiClient.userApi.getUsers()

            adapter.submit(users)
        }
    }

    // Request user ID 9999
    private fun loadMissingUser() {

        request {
            ApiClient.userApi.getUser(9999)
        }
    }

    // Handle API requests
    private fun request(block: suspend () -> Unit) {

        binding.progress.visibility =
            android.view.View.VISIBLE

        binding.tvError.visibility =
            android.view.View.GONE

        binding.btnRetry.visibility =
            android.view.View.GONE

        lifecycleScope.launch {

            try {

                block()

            } catch (e: HttpException) {

                showError("Server error ${e.code()}")

            } catch (e: IOException) {

                showError(
                    "No connection. Check your network and retry."
                )

            } catch (e: JsonParseException) {

                showError(
                    "The server sent unreadable data."
                )

            } finally {

                binding.progress.visibility =
                    android.view.View.GONE
            }
        }
    }

    // Display error message
    private fun showError(message: String) {

        binding.tvError.text = message

        binding.tvError.visibility =
            android.view.View.VISIBLE

        binding.btnRetry.visibility =
            android.view.View.VISIBLE
    }
}