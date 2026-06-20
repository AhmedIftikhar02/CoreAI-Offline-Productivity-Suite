package com.example.core_ai_offline.notes.presentation.ui


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.core_ai_offline.R
import com.example.core_ai_offline.databinding.FragmentNotesBinding
import com.example.core_ai_offline.notes.presentation.NotesEvent
import com.example.core_ai_offline.notes.presentation.NotesViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.chip.Chip
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class NotesFragment : Fragment() {

    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NotesViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupButtons()
        observeUiState()
        observeEvents()
    }

    // ── Button Setup ──────────────────────────────────────────────────────────

    private fun setupButtons() {
        binding.btnSaveNote.setOnClickListener {
            val title = binding.etNoteTitle.text?.toString()?.trim() ?: return@setOnClickListener
            val content = binding.etNoteContent.text?.toString()?.trim() ?: return@setOnClickListener
            if (title.isEmpty() || content.isEmpty()) {
                Snackbar.make(binding.root, "Title and content required", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedId = viewModel.uiState.value.selectedNote?.noteId
            if (selectedId != null) viewModel.updateNote(selectedId, title, content)
            else viewModel.createNote(title, content)
        }

        binding.btnNewNote.setOnClickListener {
            viewModel.selectNote("")            // Clears selection → blank editor
            binding.etNoteTitle.text?.clear()
            binding.etNoteContent.text?.clear()
        }

        binding.btnSummarize.setOnClickListener { viewModel.summarizeNote() }

        binding.btnFlashcards.setOnClickListener {
            viewModel.generateFlashcards()
        }

        binding.btnFixGrammar.setOnClickListener { viewModel.fixGrammar() }

        binding.btnDeleteNote.setOnClickListener {
            val noteId = viewModel.uiState.value.selectedNote?.noteId ?: return@setOnClickListener
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Delete note?")
                .setMessage("This cannot be undone.")
                .setPositiveButton("Delete") { _, _ -> viewModel.deleteNote(noteId) }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    // ── State Observation ─────────────────────────────────────────────────────

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    // AI loading spinner
                    binding.progressAi.isVisible = state.isRunningAi
                    binding.groupAiButtons.isEnabled = !state.isRunningAi

                    // Note list chips
                    binding.chipGroupNotes.removeAllViews()
                    state.notes.forEach { note ->
                        val chip = Chip(requireContext()).apply {
                            text = note.title
                            isCheckable = true
                            isChecked = note.noteId == state.selectedNote?.noteId
                            setOnClickListener { viewModel.selectNote(note.noteId) }
                        }
                        binding.chipGroupNotes.addView(chip)
                    }

                    // Populate editor when a note is selected
                    state.selectedNote?.let { note ->
                        if (binding.etNoteTitle.text?.toString() != note.title)
                            binding.etNoteTitle.setText(note.title)
                        if (binding.etNoteContent.text?.toString() != note.rawContent)
                            binding.etNoteContent.setText(note.rawContent)

                        // AI summary section
                        binding.groupSummary.isVisible = note.aiSummary.isNotEmpty()
                        binding.tvSummary.text = note.aiSummary

                        // Keywords chips
                        binding.chipGroupKeywords.removeAllViews()
                        note.keywords.forEach { kw ->
                            binding.chipGroupKeywords.addView(
                                Chip(requireContext()).apply { text = kw }
                            )
                        }
                    }

                    // Grammar correction result
                    binding.groupGrammar.isVisible = state.correctedText.isNotEmpty()
                    binding.tvCorrectedText.text = state.correctedText

                    // Note-action buttons visible only when a note is selected
                    val hasNote = state.selectedNote != null
                    binding.groupAiButtons.isVisible = hasNote
                    binding.btnDeleteNote.isVisible = hasNote
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is NotesEvent.ShowError -> showSnackbar(event.message)
                        is NotesEvent.NoteSaved -> showSnackbar("Note saved")
                        is NotesEvent.AiResultReady -> {
                            // If flashcards were generated, navigate to flashcard viewer
                            val hasCards = viewModel.uiState.value.flashcards.isNotEmpty()
                            if (hasCards) findNavController()
                                .navigate(R.id.action_notes_to_flashcards)
                        }
                    }
                }
            }
        }
    }

    private fun showSnackbar(msg: String) =
        Snackbar.make(binding.root, msg, Snackbar.LENGTH_SHORT).show()

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}