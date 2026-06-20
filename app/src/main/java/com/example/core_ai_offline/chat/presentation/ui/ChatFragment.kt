package com.example.core_ai_offline.chat.presentation.ui


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core_ai_offline.chat.presentation.ChatEvent
import com.example.core_ai_offline.chat.presentation.ChatViewModel
import com.example.core_ai_offline.chat.presentation.adapter.ChatMessageAdapter
import com.example.core_ai_offline.databinding.FragmentChatBinding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ChatViewModel by viewModels()
    private lateinit var messageAdapter: ChatMessageAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupInputBar()
        observeUiState()
        observeEvents()
    }

    // ── RecyclerView ──────────────────────────────────────────────────────────

    private fun setupRecyclerView() {
        messageAdapter = ChatMessageAdapter()
        binding.rvMessages.apply {
            adapter = messageAdapter
            layoutManager = LinearLayoutManager(requireContext()).apply {
                stackFromEnd = true         // New messages appear at bottom
            }
            itemAnimator = null             // Disable flicker during streaming updates
        }
    }

    // ── Input Bar ─────────────────────────────────────────────────────────────

    private fun setupInputBar() {
        // Send button enabled only when input is non-blank
        binding.etMessage.doAfterTextChanged { text ->
            binding.btnSend.isEnabled = !text.isNullOrBlank()
        }

        binding.btnSend.setOnClickListener {
            val input = binding.etMessage.text?.toString() ?: return@setOnClickListener
            viewModel.sendMessage(input)
            binding.etMessage.text?.clear()
        }

        binding.btnStop.setOnClickListener {
            viewModel.stopGeneration()
        }

        binding.btnNewSession.setOnClickListener {
            viewModel.createNewSession()
        }
    }

    // ── State Observation ─────────────────────────────────────────────────────

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    // Model not ready — show blocking overlay
                    binding.layoutModelLoading.isVisible = !state.isModelReady

                    // Streaming controls
                    binding.btnSend.isVisible = !state.isStreaming
                    binding.btnStop.isVisible = state.isStreaming

                    // Token speed chip
                    binding.tvTokenSpeed.isVisible = state.lastTokenSpeed > 0f
                    binding.tvTokenSpeed.text = "~%.1f tok/s".format(state.lastTokenSpeed)

                    // Session title in toolbar
                    binding.tvSessionTitle.text = state.activeSession?.title ?: "CoreAI"

                    // Messages + streaming bubble
                    val displayMessages = state.messages.toMutableList()
                    messageAdapter.submitListWithStreaming(
                        messages = displayMessages,
                        streamingToken = state.streamingToken.takeIf { state.isStreaming }
                    )
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is ChatEvent.ScrollToBottom -> scrollToBottom()
                        is ChatEvent.ShowError -> showSnackbar(event.message)
                        is ChatEvent.SessionDeleted -> showSnackbar("Session deleted")
                    }
                }
            }
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private fun scrollToBottom() {
        val count = messageAdapter.itemCount
        if (count > 0) binding.rvMessages.smoothScrollToPosition(count - 1)
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}