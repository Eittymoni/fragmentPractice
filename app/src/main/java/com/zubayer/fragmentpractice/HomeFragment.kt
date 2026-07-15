package com.zubayer.fragmentpractice

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.zubayer.fragmentpractice.adapter.ProductAdapter
import com.zubayer.fragmentpractice.databinding.FragmentHomeBinding
import com.zubayer.fragmentpractice.viewmodel.ProductViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ProductAdapter
    private lateinit var viewModel: ProductViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        // RecyclerView
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // ViewModel
        viewModel = ViewModelProvider(this)[ProductViewModel::class.java]

        // Load Data
        viewModel.loadProducts()

        // Observe LiveData
        viewModel.products.observe(viewLifecycleOwner) { products ->

            adapter = ProductAdapter(products)
            binding.recyclerView.adapter = adapter
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}