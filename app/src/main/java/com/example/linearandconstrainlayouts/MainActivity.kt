package com.example.linearandconstrainlayouts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.databinding.DataBindingUtil
import com.example.linearandconstrainlayouts.databinding.ActivityMainBinding
import com.example.linearandconstrainlayouts.viewmodel.CounterViewModel
import com.example.linearandconstrainlayouts.viewmodel.TenantViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // ViewModel instances
    private val counterViewModel: CounterViewModel by viewModels()
    private val tenantViewModel: TenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Data Binding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        // Set up data binding with CounterViewModel
        binding.viewModel = counterViewModel
        binding.lifecycleOwner = this

        // Toolbar setup
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // UI Elements for Tenant Management
        val firstNameEditText = findViewById<EditText>(R.id.editTextFirstName)
        val addTenantButton = findViewById<Button>(R.id.button9)
        val outputTextView = findViewById<TextView>(R.id.textView8)
        val openSecondActivity = findViewById<Button>(R.id.WelcomeScreen)

        // Observe LiveData from TenantViewModel
        tenantViewModel.firstName.observe(this) { name ->
            if (name.isNotEmpty()) {
                outputTextView.text = "Current Tenant: $name"
            }
        }

        tenantViewModel.tenantCount.observe(this) { count ->
            // Update title with tenant count
            supportActionBar?.title = "Tenant App (Added: $count)"
        }

        // Observe LiveData from CounterViewModel for additional logic
        counterViewModel.counter.observe(this) { value ->
            // You can add additional logic here when counter changes
            when {
                value > 5 -> showToast("Counter is getting high!")
                value < -5 -> showToast("Counter is getting low!")
                value == 0 -> showToast("Counter reset to zero!")
            }
        }

        counterViewModel.clickCount.observe(this) { clicks ->
            // Update subtitle with click count
            supportActionBar?.subtitle = "Total Clicks: $clicks"
        }

        // Add Tenant button updates TenantViewModel
        addTenantButton.setOnClickListener {
            val firstNameInput = firstNameEditText.text.toString()
            if (firstNameInput.isNotEmpty()) {
                tenantViewModel.setFirstName(firstNameInput)  // update ViewModel
                firstNameEditText.text.clear()
                showToast("Tenant added: $firstNameInput")
            } else {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show()
            }
        }

        // Welcome button opens SecondActivity
        openSecondActivity.setOnClickListener {
            val currentName = tenantViewModel.firstName.value ?: "Guest"
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("TENANT_NAME", currentName)
            startActivity(intent)
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}