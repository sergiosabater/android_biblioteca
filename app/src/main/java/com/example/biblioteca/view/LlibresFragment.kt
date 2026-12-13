package com.example.biblioteca.view

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.RecyclerView
import com.example.biblioteca.R
import com.example.biblioteca.model.Llibre
import com.example.biblioteca.viewmodel.LlibresViewModel
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.textfield.TextInputEditText

class LlibresFragment : Fragment(), OnLlibreClickListener {

    private val viewModel: LlibresViewModel by viewModels()

    private lateinit var recyclerView: RecyclerView
    private lateinit var etCerca: TextInputEditText
    private lateinit var switchDisponibles: MaterialSwitch
    private lateinit var fabAfegir:
            ExtendedFloatingActionButton
    private lateinit var adapter: LlibresAdapter


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(
            R.layout.fragment_llibres, container, false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(
            view,
            savedInstanceState
        )
        recyclerView =
            view.findViewById(R.id.recyclerView)
        etCerca = view.findViewById(R.id.etCerca)
        switchDisponibles =
            view.findViewById(R.id.switchDisponibles)
        fabAfegir =
            view.findViewById(R.id.fabAfegir)
        setupCerca()
        setupFiltreDisponibles()
        setupFab()
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        val listener: OnLlibreClickListener = this
        adapter = LlibresAdapter(listener)
        recyclerView.adapter = adapter
    }

    private fun setupCerca() {
        etCerca.addTextChangedListener(object :
            TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?, start: Int, before: Int, count: Int
            ) {
            }

            override fun afterTextChanged(textCerca: Editable?) {
                viewModel.setTextCerca(textCerca.toString())
            }
        })
    }

    private fun setupFiltreDisponibles() {
        switchDisponibles.setOnCheckedChangeListener { _, esActivat ->
            viewModel.setNomesDisponibles(esActivat)
        }
    }

    private fun setupFab() {
        fabAfegir.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Funcionalitat no disponible",
                Toast.LENGTH_SHORT
            ).show()
        }

        recyclerView.addOnScrollListener(object :
            RecyclerView.OnScrollListener() {
            override fun onScrolled(
                recyclerView:
                RecyclerView, dx: Int, dy: Int
            ) {
                super.onScrolled(
                    recyclerView, dx,
                    dy
                )
                if (dy > 0 && fabAfegir.isExtended) {
                    fabAfegir.shrink()
                } else if (dy < 0 && !
                    fabAfegir.isExtended
                ) {
                    fabAfegir.extend()
                }
            }
        })
    }

    private fun observeViewModel() {
        viewModel.llibres.observe(viewLifecycleOwner) { llibres ->
            adapter.setLlibres(llibres)
        }
    }

    override fun onLlibreClick(llibre: Llibre) {
        parentFragmentManager.commit {
            replace(R.id.fragmentContainer, DetallLlibreFragment.newInstance(llibre.id))
            addToBackStack(null)
            setReorderingAllowed(true)
        }
    }

}