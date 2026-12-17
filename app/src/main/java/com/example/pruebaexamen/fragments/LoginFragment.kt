package com.example.pruebaexamen.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.pruebaexamen.R
import com.example.pruebaexamen.databinding.FragmentLoginBinding
import com.example.pruebaexamen.viewmodels.LoginUiEvent
import com.example.pruebaexamen.viewmodels.LoginViewModel
import kotlinx.coroutines.launch
class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LoginViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.uiState.collect { state ->
                        binding.tilEmail.error = state.emailError?.let { getString(it) }
                        binding.tilPassword.error = state.passwordError?.let { getString(it) }
                        binding.btnLogin.isEnabled = state.isLoginEnabled && !state.isLoading
                        binding.tiltelefono.error = state.telefonoError?.let { getString(it) }
                    }
                }
                launch {
                    viewModel.uiEvent.collect { event ->
                        when (event) {
                            is LoginUiEvent.NavigateToList -> {
                                viewModel.onEventHandled()
                                findNavController()
                                    .navigate(R.id.action_loginFragment_to_listFragment)
                            }
                            is LoginUiEvent.ShowError -> {
                                viewModel.onEventHandled()
                                Toast.makeText(
                                    requireContext(), event.messageResId, Toast.LENGTH_SHORT
                                ).show()
                            }
                            null -> {}
                        }
                    }
                }
            }
        }
        binding.etEmail.doOnTextChanged { text, _, _, _ ->
            viewModel.onEmailChanged(text.toString())
        }
        binding.etPassword.doOnTextChanged { text, _, _, _ ->
            viewModel.onPasswordChanged(text.toString())
        }
        binding.ettelefono.doOnTextChanged { text, _,
                                             _, _ ->
            viewModel.onTelefonoChanged(text.toString())
        }

        binding.btnLogin.setOnClickListener {
            viewModel.onLoginClicked()
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

