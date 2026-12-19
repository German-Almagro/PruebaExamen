package com.example.pruebaexamen.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.pruebaexamen.R
import com.example.pruebaexamen.databinding.FragmentNuevaPartidaBinding
import com.example.pruebaexamen.viewmodels.NuevaPartidaUiEvent
import com.example.pruebaexamen.viewmodels.NuevaPartidaViewModel
import kotlinx.coroutines.launch

class NuevaPartidaFragment : Fragment() {

    private var _binding: FragmentNuevaPartidaBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NuevaPartidaViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNuevaPartidaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.uiState.collect { state ->
                        binding.tilEmail.error = state.emailError
                        binding.tilAge.error = state.ageError
                        binding.btnStartGame.isVisible = state.isButtonVisible
                    }
                }
                launch {
                    viewModel.uiEvent.collect { event ->
                        when (event) {
                            NuevaPartidaUiEvent.StartGame -> {
                                findNavController()
                                    .navigate(R.id.action_nuevaPartidaFragment_to_listFragment)
                            }
                        }
                    }
                }
            }
        }

        binding.etEmail.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }
        binding.etAge.doOnTextChanged { text, _, _, _ ->
            viewModel.onAgeChanged(text.toString())
        }
        binding.btnStartGame.setOnClickListener {
            viewModel.onStartGameClicked()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}