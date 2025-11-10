package com.example.bloom.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.example.bloom.R
import com.example.bloom.databinding.FragmentAuthBinding

class AuthFragment : Fragment() {

    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth
    private var isSignUpMode = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        // Vérifier si l'utilisateur est déjà connecté
        if (auth.currentUser != null) {
            navigateToJournal()
            return
        }

        setupListeners()
    }

    private fun setupListeners() {
        // Bouton principal (Sign In / Sign Up)
        binding.buttonAuth.setOnClickListener {
            val email = binding.editTextEmail.text.toString().trim()
            val password = binding.editTextPassword.text.toString().trim()

            if (validateInputs(email, password)) {
                if (isSignUpMode) {
                    signUp(email, password)
                } else {
                    signIn(email, password)
                }
            }
        }

        // Bouton Google Sign-In
        binding.buttonGoogleSignIn.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Google Sign-In sera implémenté plus tard",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Changer de mode (Sign In <-> Sign Up)
        binding.textSwitchMode.setOnClickListener {
            toggleMode()
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.textInputEmail.error = "L'email est requis"
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.textInputEmail.error = "Email invalide"
            return false
        }

        if (password.isEmpty()) {
            binding.textInputPassword.error = "Le mot de passe est requis"
            return false
        }

        if (password.length < 6) {
            binding.textInputPassword.error = "Le mot de passe doit contenir au moins 6 caractères"
            return false
        }

        binding.textInputEmail.error = null
        binding.textInputPassword.error = null
        return true
    }

    private fun signIn(email: String, password: String) {
        showLoading(true)

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                showLoading(false)
                Toast.makeText(requireContext(), "Connexion réussie!", Toast.LENGTH_SHORT).show()
                navigateToJournal()
            }
            .addOnFailureListener { exception ->
                showLoading(false)
                Toast.makeText(
                    requireContext(),
                    "Erreur: ${exception.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    private fun signUp(email: String, password: String) {
        showLoading(true)

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                showLoading(false)
                Toast.makeText(requireContext(), "Compte créé avec succès!", Toast.LENGTH_SHORT).show()
                navigateToJournal()
            }
            .addOnFailureListener { exception ->
                showLoading(false)
                Toast.makeText(
                    requireContext(),
                    "Erreur: ${exception.localizedMessage}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }

    private fun toggleMode() {
        isSignUpMode = !isSignUpMode

        if (isSignUpMode) {
            binding.textFormTitle.text = getString(R.string.sign_up)
            binding.buttonAuth.text = getString(R.string.sign_up)
            binding.textSwitchPrompt.text = getString(R.string.already_have_account)
            binding.textSwitchMode.text = getString(R.string.switch_to_sign_in)
        } else {
            binding.textFormTitle.text = getString(R.string.sign_in)
            binding.buttonAuth.text = getString(R.string.sign_in)
            binding.textSwitchPrompt.text = getString(R.string.dont_have_account)
            binding.textSwitchMode.text = getString(R.string.switch_to_sign_up)
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.buttonAuth.isEnabled = !isLoading
        binding.buttonGoogleSignIn.isEnabled = !isLoading
    }

    private fun navigateToJournal() {
        findNavController().navigate(R.id.action_authFragment_to_journalListFragment)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}