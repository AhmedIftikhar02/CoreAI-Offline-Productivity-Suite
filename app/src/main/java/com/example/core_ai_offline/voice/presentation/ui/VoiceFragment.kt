package com.example.core_ai_offline.voice.presentation.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core_ai_offline.databinding.FragmentVoiceBinding
import com.example.core_ai_offline.voice.presentation.VoiceEvent
import com.example.core_ai_offline.voice.presentation.VoiceViewModel
import com.example.core_ai_offline.voice.presentation.adapter.ActionItemAdapter
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Locale

@AndroidEntryPoint
class VoiceFragment : Fragment() {

    private var _binding: FragmentVoiceBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VoiceViewModel by viewModels()
    private lateinit var actionItemAdapter: ActionItemAdapter
    private var speechRecognizer: SpeechRecognizer? = null

    // ── Permission launcher ───────────────────────────────────────────────────

    private val requestAudioPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) startListening()
            else showSnackbar("Microphone permission required for voice input")
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVoiceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSpeechRecognizer()
        setupButtons()
        observeUiState()
        observeEvents()
    }

    // ── RecyclerView ──────────────────────────────────────────────────────────

    private fun setupRecyclerView() {
        actionItemAdapter = ActionItemAdapter(
            onMarkDone = { itemId -> viewModel.markItemDone(itemId) },
            onScheduleReminder = { itemId -> viewModel.scheduleReminder(itemId) }
        )
        binding.rvActionItems.apply {
            adapter = actionItemAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    // ── SpeechRecognizer ──────────────────────────────────────────────────────

    private fun setupSpeechRecognizer() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(requireContext())
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {

            override fun onResults(results: Bundle?) {
                val matches = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val transcript = matches?.firstOrNull() ?: return
                viewModel.onTranscriptReceived(transcript)
            }

            override fun onError(error: Int) {
                viewModel.setListening(false)
                val msg = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH      -> "No speech detected — try again"
                    SpeechRecognizer.ERROR_AUDIO         -> "Audio recording error"
                    SpeechRecognizer.ERROR_NETWORK,
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network error — using offline mode"
                    else                                 -> "Speech recognition error ($error)"
                }
                showSnackbar(msg)
            }

            // Required overrides — no-op for v1
            override fun onReadyForSpeech(params: Bundle?) =
                viewModel.setListening(true)
            override fun onBeginningOfSpeech() = Unit
            override fun onRmsChanged(rmsdB: Float) = Unit
            override fun onBufferReceived(buffer: ByteArray?) = Unit
            override fun onEndOfSpeech() = viewModel.setListening(false)
            override fun onPartialResults(partialResults: Bundle?) = Unit
            override fun onEvent(eventType: Int, params: Bundle?) = Unit
        })
    }

    // ── Buttons ───────────────────────────────────────────────────────────────

    private fun setupButtons() {
        binding.btnMic.setOnClickListener {
            if (viewModel.uiState.value.isListening) {
                speechRecognizer?.stopListening()
                viewModel.setListening(false)
            } else {
                checkPermissionAndListen()
            }
        }

        binding.btnClearDone.setOnClickListener {
            viewModel.clearCompleted()
        }
    }

    private fun checkPermissionAndListen() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED -> startListening()

            else -> requestAudioPermission.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    private fun startListening() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            // Offline preference — no network call attempted
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
        }
        speechRecognizer?.startListening(intent)
    }

    // ── State Observation ─────────────────────────────────────────────────────

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    // Mic button label toggles
                    binding.btnMic.text = when {
                        state.isListening -> "■ Stop"
                        state.isParsing   -> "Parsing…"
                        else              -> "🎙 Speak"
                    }
                    binding.btnMic.isEnabled = !state.isParsing

                    // Listening pulse indicator
                    binding.viewListeningPulse.isVisible = state.isListening

                    // Parsing spinner
                    binding.progressParsing.isVisible = state.isParsing

                    // Last transcript
                    binding.tvTranscript.isVisible = state.transcript.isNotEmpty()
                    binding.tvTranscript.text = "\"${state.transcript}\""

                    // Action items list
                    actionItemAdapter.submitList(state.pendingItems)

                    // Empty state
                    binding.tvEmptyState.isVisible =
                        state.pendingItems.isEmpty() && !state.isListening && !state.isParsing
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is VoiceEvent.ShowError        -> showSnackbar(event.message)
                        is VoiceEvent.ParseComplete    -> showSnackbar("Tasks extracted!")
                        is VoiceEvent.ReminderScheduled -> showSnackbar("Reminder scheduled ✓")
                    }
                }
            }
        }
    }

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    override fun onPause() {
        super.onPause()
        speechRecognizer?.stopListening()
        viewModel.setListening(false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        speechRecognizer?.destroy()
        speechRecognizer = null
        _binding = null
    }

    private fun showSnackbar(msg: String) =
        Snackbar.make(binding.root, msg, Snackbar.LENGTH_SHORT).show()
}