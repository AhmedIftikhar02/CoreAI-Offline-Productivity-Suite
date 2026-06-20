package com.example.core_ai_offline.setup.presentation.ui


import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.core_ai_offline.R
import com.example.core_ai_offline.databinding.FragmentModelSetupBinding
import com.example.core_ai_offline.setup.presentation.ModelSetupEvent
import com.example.core_ai_offline.setup.presentation.ModelSetupViewModel
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ModelSetupFragment : Fragment() {

    private var _binding: FragmentModelSetupBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ModelSetupViewModel by viewModels()

    // SAF file picker — works fully offline, no INTERNET permission needed
    private val pickModelFile =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
            uri?.let { viewModel.onModelFileSelected(it) }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentModelSetupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSelectModel.setOnClickListener {
            // "*/*" since .bin has no standard MIME type — filtered by extension in result handling
            pickModelFile.launch(arrayOf("*/*"))
        }

        observeUiState()
        observeEvents()
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->

                    binding.groupSelectModel.isVisible =
                        !state.isModelPresent && !state.isImporting

                    binding.groupImporting.isVisible = state.isImporting
                    binding.progressImport.progress = (state.importProgress * 100).toInt()
                    binding.tvImportPercent.text = "${(state.importProgress * 100).toInt()}%"

                    binding.groupInitializing.isVisible =
                        state.isInitializing && !state.isImporting

                    binding.tvStatus.text = when {
                        state.isImporting     -> "Copying model file…"
                        state.isInitializing  -> "Loading model into memory…"
                        state.isReady         -> "Ready!"
                        else                  -> "Select your downloaded model file to begin"
                    }
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is ModelSetupEvent.ShowError ->
                            Snackbar.make(binding.root, event.message, Snackbar.LENGTH_LONG).show()
                        is ModelSetupEvent.ModelReady ->
                            findNavController().navigate(R.id.action_setup_to_chat)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}