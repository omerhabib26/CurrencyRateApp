package com.currencyapp.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isGone
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.currencyapp.CurrencyApp
import com.currencyapp.ext.viewModelFactory
import com.currencyapp.core.utils.DateUtil
import com.currencyapp.databinding.FragmentCurrencyListBinding
import com.currencyapp.ext.setVisibility
import com.currencyapp.presentation.viewmodel.CurrencyUiState
import com.currencyapp.presentation.viewmodel.CurrencyViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CurrencyListFragment : Fragment() {

    var _binding: FragmentCurrencyListBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: CurrencyViewModel
    private lateinit var adapter: CurrencyRateAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = requireActivity().application as CurrencyApp
        val interactor = app.injector.currencyInteractor
        viewModel = viewModelFactory { CurrencyViewModel(interactor) }.value
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentCurrencyListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = CurrencyRateAdapter()
        binding.rvRatesList.layoutManager = LinearLayoutManager(requireContext())
        val divider = DividerItemDecoration(context, LinearLayoutManager.VERTICAL)
        binding.rvRatesList.addItemDecoration(divider)
        binding.rvRatesList.adapter = adapter

        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(state = Lifecycle.State.STARTED) {
                viewModel.uiState.collectLatest { uiState ->
                    updateUIViews(uiState)
                    when (uiState){
                        is CurrencyUiState.Loading -> {
                        }
                        is CurrencyUiState.Success -> {
                            binding.tvBaseCurrencyCode.text = "Currency: ${uiState.base}"
                            binding.tvDate.text = "Date ${uiState.date}"
                            binding.tvLastUpdated.text = "Last Updated: ${DateUtil.getCurrentTime()}"
                            adapter.submitList(uiState.rates)
                        }
                        is CurrencyUiState.Error -> {
                            binding.tvError.text = uiState.message
                        }
                    }

                }
            }
        }
    }

    private fun updateUIViews(uiState: CurrencyUiState){
        binding.progressBar.setVisibility(uiState is CurrencyUiState.Loading)
        binding.rvRatesList.setVisibility(uiState is CurrencyUiState.Success)
        binding.tvError.setVisibility(uiState is CurrencyUiState.Error)
    }

    override fun onResume() {
        super.onResume()
        viewModel.fetchRates("USD")
    }

    override fun onPause() {
        super.onPause()
        viewModel.stopPolling()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
