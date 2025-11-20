package com.example.ariatime.presentation.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.ariatime.R
import com.example.ariatime.databinding.ActivityMainBinding
import com.example.ariatime.domain.valueobject.TimerMode
import com.example.ariatime.presentation.viewmodel.TimerViewModel
import com.example.ariatime.presentation.viewmodel.TimerViewModelFactory
import com.example.ariatime.presentation.viewmodel.TimerUiState
import com.example.ariatime.application.service.TimerService
import com.example.ariatime.data.repository.TimerRepositoryImpl
import com.example.ariatime.data.preferences.PreferencesHelper
import com.example.ariatime.domain.service.TimerEngine

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TimerViewModel by viewModels {
        TimerViewModelFactory(
            TimerService(
                TimerRepositoryImpl(PreferencesHelper(this)),
                TimerEngine()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        observeViewModel()
    }

    private fun setupViews() {
        // Mode selection
        binding.toggleGroup.addOnButtonCheckedListener { group, checkedId, isChecked ->
            if (isChecked) {
                val mode = when (checkedId) {
                    R.id.btnCountdown -> TimerMode.COUNTDOWN
                    R.id.btnStopwatch -> TimerMode.STOPWATCH
                    else -> TimerMode.COUNTDOWN
                }
                updateTimerMode(mode)
            }
        }

        // Input listeners
        binding.etMinutes.doAfterTextChanged { updateTimer() }
        binding.etSeconds.doAfterTextChanged { updateTimer() }

        // Button listeners
        binding.btnStart.setOnClickListener { viewModel.startTimer() }
        binding.btnPause.setOnClickListener { viewModel.pauseTimer() }
        binding.btnReset.setOnClickListener { viewModel.resetTimer() }

        // Default selection
        binding.toggleGroup.check(R.id.btnCountdown)
    }

    private fun observeViewModel() {
        viewModel.uiState.observe(this) { state ->
            updateTimerDisplay(state.minutes, state.seconds)
            updateButtonStates(state)
            //updateInputVisibility(state.mode)
        }
    }

    private fun updateTimerDisplay(minutes: Int, seconds: Int) {
        binding.tvTimer.text = String.format("%02d:%02d", minutes, seconds)
    }

    private fun updateButtonStates(state: TimerUiState) {
        binding.btnStart.isEnabled = state.canStart
        binding.btnPause.isEnabled = state.canPause
        binding.btnReset.isEnabled = state.canReset

        if (state.isFinished) {
            // Pode adicionar notificação, vibração, etc.
        }
    }

    private fun updateInputVisibility(mode: TimerMode) {
        binding.inputContainer.visibility =
            if (mode == TimerMode.COUNTDOWN) View.VISIBLE else View.GONE
    }

    private fun updateTimer() {
        val minutes = binding.etMinutes.text.toString().toIntOrNull() ?: 0
        val seconds = binding.etSeconds.text.toString().toIntOrNull() ?: 0

        if (minutes > 0 || seconds > 0) {
            val mode = if (binding.toggleGroup.checkedButtonId == R.id.btnCountdown)
                TimerMode.COUNTDOWN else TimerMode.STOPWATCH
            viewModel.setTimer(minutes, seconds, mode)
        }
    }

    private fun updateTimerMode(mode: TimerMode) {
        // Mostrar input container apenas para COUNTDOWN
        binding.inputContainer.visibility =
            if (mode == TimerMode.COUNTDOWN) View.VISIBLE else View.GONE

        when (mode) {
            TimerMode.COUNTDOWN -> {
                updateTimer()
            }
            TimerMode.STOPWATCH -> {
                viewModel.setTimer(0, 0, mode)
            }
        }
    }
}