package ru.glashiii.weatherdashboard

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import ru.glashiii.weatherdashboard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootContainer) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left + 20, bars.top + 16, bars.right + 20, bars.bottom + 28)
            insets
        }

        binding.modeChips.setOnCheckedStateChangeListener { _, checkedIds ->
            when (checkedIds.firstOrNull()) {
                R.id.chipNow -> {
                    binding.tempText.text = "−4°"
                    binding.feelsLikeText.text = "Ощущается как −9°"
                    binding.weatherEmoji.text = "🌨️"
                    binding.windValue.text = "5.4 м/с"
                    binding.humidityValue.text = "82%"
                    binding.pressureValue.text = "746 мм"
                }
                R.id.chipToday -> {
                    binding.tempText.text = "−2°"
                    binding.feelsLikeText.text = "Днём теплее, до −1°"
                    binding.weatherEmoji.text = "⛅"
                    binding.windValue.text = "4.1 м/с"
                    binding.humidityValue.text = "76%"
                    binding.pressureValue.text = "749 мм"
                }
                R.id.chipTomorrow -> {
                    binding.tempText.text = "−7°"
                    binding.feelsLikeText.text = "Ожидается похолодание"
                    binding.weatherEmoji.text = "❄️"
                    binding.windValue.text = "6.8 м/с"
                    binding.humidityValue.text = "88%"
                    binding.pressureValue.text = "742 мм"
                }
            }
        }

        binding.btnRefresh.setOnClickListener {
            Snackbar.make(binding.root, R.string.refresh_done, Snackbar.LENGTH_SHORT).show()
        }

        binding.btnShare.setOnClickListener {
            Snackbar.make(binding.root, R.string.share_done, Snackbar.LENGTH_SHORT).show()
        }
    }
}
