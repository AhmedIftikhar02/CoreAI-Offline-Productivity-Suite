package com.example.core_ai_offline.notes.presentation.ui

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.core_ai_offline.R

public class NotesFragmentDirections private constructor() {
  public companion object {
    public fun actionNotesToFlashcards(): NavDirections =
        ActionOnlyNavDirections(R.id.action_notes_to_flashcards)
  }
}
