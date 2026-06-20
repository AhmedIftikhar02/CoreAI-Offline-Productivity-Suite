package com.example.core_ai_offline.chat.presentation.ui

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.core_ai_offline.R

public class ChatFragmentDirections private constructor() {
  public companion object {
    public fun actionChatToNotes(): NavDirections =
        ActionOnlyNavDirections(R.id.action_chat_to_notes)
  }
}
