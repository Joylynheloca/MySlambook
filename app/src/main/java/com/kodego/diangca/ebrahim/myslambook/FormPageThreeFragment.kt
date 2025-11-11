package com.kodego.diangca.ebrahim.myslambook

import android.os.Bundle
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import com.kodego.diangca.ebrahim.myslambook.databinding.FragmentFormPageThreeBinding
import com.kodego.diangca.ebrahim.myslambook.model.SlamBook

class FormPageThreeFragment : Fragment() {

    private lateinit var slamBook: SlamBook
    private lateinit var binding: FragmentFormPageThreeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Use the correct key here
        slamBook = arguments?.getParcelable("slamBook") ?: SlamBook()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFormPageThreeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initComponents()
    }

    private fun initComponents() {
        with(binding) {
            btnBack.setOnClickListener {
                setFragmentResult("slamBookDataFromForm3", bundleOf("slamBook" to slamBook))
                findNavController().popBackStack()
            }

            btnSave.setOnClickListener {
                btnSaveOnClickListener()
            }
        }
    }

    private fun btnSaveOnClickListener() {
        // Collect form inputs (example only — update with your actual input IDs)
        slamBook.defineLove = binding.defineLove.text.toString()
        slamBook.defineFriendship = binding.defineFriendship.text.toString()
        slamBook.memorableExperience = binding.memorableExperience.text.toString()
        slamBook.describeMe = binding.describeMe.text.toString()
        slamBook.adviceForMe = binding.adviceForMe.text.toString()
        slamBook.rateMe = binding.ratingBar.rating

        // ✅ Go back to MenuActivity with data
        val intent = Intent(requireContext(), MenuActivity::class.java)
        intent.putExtra("slamBookData", slamBook)
        startActivity(intent)

        // Optional: close FormActivity so it doesn’t stay in back stack
        requireActivity().finish()
    }


    private fun btnBackOnClickListener() {
        val bundle = Bundle()
        bundle.putParcelable("slamBook", slamBook)
        findNavController().navigate(R.id.action_formPageThreeFragment_to_formPageTwoFragment, bundle)
    }
}
