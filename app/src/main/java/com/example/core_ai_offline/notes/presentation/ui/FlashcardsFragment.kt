package com.example.core_ai_offline.notes.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.core_ai_offline.databinding.FragmentFlashcardsBinding
import com.example.core_ai_offline.domain.model.Flashcard
import com.example.core_ai_offline.notes.presentation.NotesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FlashcardsFragment : Fragment() {

    private var _binding: FragmentFlashcardsBinding? = null
    private val binding get() = _binding!!

    // Shares the same ViewModel instance as NotesFragment (same backstack scope)
    private val viewModel: NotesViewModel by viewModels()

    private var cards: List<Flashcard> = emptyList()
    private var currentIndex = 0
    private var isShowingAnswer = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFlashcardsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeCards()
        setupControls()
    }

    private fun observeCards() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    cards = state.flashcards
                    if (cards.isNotEmpty()) showCard(0)
                }
            }
        }
    }

    private fun setupControls() {
        // Tap card to flip between question and answer
        binding.cardFlashcard.setOnClickListener { flipCard() }

        binding.btnPrevious.setOnClickListener {
            if (currentIndex > 0) showCard(currentIndex - 1)
        }

        binding.btnNext.setOnClickListener {
            if (currentIndex < cards.size - 1) showCard(currentIndex + 1)
        }
    }

    private fun showCard(index: Int) {
        currentIndex = index
        isShowingAnswer = false
        val card = cards[index]
        binding.tvCardContent.text = card.question
        binding.tvCardLabel.text = "Question"
        binding.tvProgress.text = "${index + 1} / ${cards.size}"
        binding.btnPrevious.isEnabled = index > 0
        binding.btnNext.isEnabled = index < cards.size - 1
    }

    private fun flipCard() {
        val card = cards.getOrNull(currentIndex) ?: return
        isShowingAnswer = !isShowingAnswer

        // Simple flip animation using animate()
        binding.cardFlashcard.animate()
            .rotationY(90f).setDuration(150)
            .withEndAction {
                binding.tvCardContent.text =
                    if (isShowingAnswer) card.answer else card.question
                binding.tvCardLabel.text =
                    if (isShowingAnswer) "Answer" else "Question"
                binding.cardFlashcard.animate()
                    .rotationY(0f).setDuration(150).start()
            }.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}