package com.example.core_ai_offline.setup.presentation.ui

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.example.core_ai_offline.R

public class ModelSetupFragmentDirections private constructor() {
  public companion object {
    public fun actionSetupToChat(): NavDirections =
        ActionOnlyNavDirections(R.id.action_setup_to_chat)
  }
}
