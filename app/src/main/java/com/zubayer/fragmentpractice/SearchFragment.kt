package com.zubayer.fragmentpractice

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.zubayer.fragmentpractice.adapter.ProductAdapter
import com.zubayer.fragmentpractice.databinding.FragmentSearchBinding
import com.zubayer.fragmentpractice.model.Product
import com.zubayer.fragmentpractice.viewmodel.ProductViewModel

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ProductAdapter
    private lateinit var viewModel: ProductViewModel

    private var productList = mutableListOf<Product>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSearchBinding.inflate(inflater, container, false)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel = ViewModelProvider(this)[ProductViewModel::class.java]

        viewModel.loadProducts()

        viewModel.products.observe(viewLifecycleOwner) { products ->

            productList.clear()
            productList.addAll(products)

            adapter = ProductAdapter(productList)
            binding.recyclerView.adapter = adapter
        }

        searchProduct()

        return binding.root
    }

    private fun searchProduct() {

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                filter(query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun filter(text: String?) {

        val filteredList = productList.filter {
            it.title.contains(text ?: "", ignoreCase = true)
        }

        adapter = ProductAdapter(filteredList)
        binding.recyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}