package com.example.core_ai_offline.home.presentation.ui

import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core_ai_offline.R
import com.example.core_ai_offline.base.BaseFragment
import com.example.core_ai_offline.common.extensions.collectLifecycleFlow
import com.example.core_ai_offline.core.result.UiState
import com.example.core_ai_offline.databinding.HomeFragmentBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * Full vertical slice example screen (requirement #14). Copy this Fragment + its
 * ViewModel + Repository + ApiService as the template for every new feature you add.
 */
class HomeFragment : BaseFragment<HomeFragmentBinding>(HomeFragmentBinding::inflate) {

    override fun setupViews() {
    }

    override fun observeData() {
    }
}
