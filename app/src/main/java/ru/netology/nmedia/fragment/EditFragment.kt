package ru.netology.nmedia.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import ru.netology.nmedia.databinding.FragmentEditBinding
import ru.netology.nmedia.fragment.PostFragment.Companion.contentArg
import ru.netology.nmedia.viewmodel.PostViewModel

class EditFragment : Fragment() {
    private val viewModel: PostViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentEditBinding.inflate(layoutInflater)
        val content: String? = arguments?.contentArg
        with(binding) {
            edit.setText(content)
            ok.setOnClickListener {
                if (!edit.text.isNullOrBlank()) {
                    viewModel.save(edit.text.toString())
                }
                findNavController().navigateUp()
            }
        }
        return binding.root
    }
}