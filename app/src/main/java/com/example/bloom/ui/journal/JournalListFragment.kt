package com.example.bloom.ui.journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.example.bloom.R
import com.example.bloom.databinding.FragmentJournalListBinding
import com.example.bloom.viewmodel.JournalViewModel

class JournalListFragment : Fragment() {

    private var _binding: FragmentJournalListBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: JournalViewModel
    private lateinit var adapter: DiscoveryAdapter
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        // Vérifier si l'utilisateur est connecté
        val currentUser = auth.currentUser
        if (currentUser == null) {
            findNavController().navigate(R.id.action_journalListFragment_to_authFragment)
            return
        }

        setupViewModel(currentUser.uid)
        setupRecyclerView()
        setupFab()
        observeDiscoveries()
    }

    private fun setupViewModel(userId: String) {
        viewModel = ViewModelProvider(this)[JournalViewModel::class.java]
        viewModel.setUserId(userId)
    }

    private fun setupRecyclerView() {
        adapter = DiscoveryAdapter { discovery ->
            // Navigation vers les détails
            val action = JournalListFragmentDirections
                .actionJournalListFragmentToDetailFragment(discovery.id)
            findNavController().navigate(action)
        }

        binding.recyclerViewDiscoveries.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@JournalListFragment.adapter
        }
    }

    private fun setupFab() {
        binding.fabNewDiscovery.setOnClickListener {
            findNavController().navigate(R.id.action_journalListFragment_to_captureFragment)
        }
    }

    private fun observeDiscoveries() {
        viewModel.getDiscoveries().observe(viewLifecycleOwner) { discoveries ->
            adapter.submitList(discoveries)

            // Afficher/masquer la vue vide
            if (discoveries.isEmpty()) {
                binding.layoutEmpty.visibility = View.VISIBLE
                binding.recyclerViewDiscoveries.visibility = View.GONE
            } else {
                binding.layoutEmpty.visibility = View.GONE
                binding.recyclerViewDiscoveries.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}