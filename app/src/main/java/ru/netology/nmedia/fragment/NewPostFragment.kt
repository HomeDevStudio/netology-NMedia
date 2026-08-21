package ru.netology.nmedia.fragment

import android.content.Context
import android.os.Bundle
import android.preference.PreferenceManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import ru.netology.nmedia.databinding.FragmentNewPostBinding
import ru.netology.nmedia.viewmodel.PostViewModel
import androidx.core.content.edit

class NewPostFragment : Fragment() {
    private val viewModel: PostViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentNewPostBinding.inflate(layoutInflater)
        val preferences = activity?.getSharedPreferences("MY_PREFS", Context.MODE_PRIVATE)
        val textDraft = preferences?.getString("draft", "")

        with(binding) {
            edit.setText(textDraft)

            val textArg = arguments?.getString(CONTENT_KEY)
            if (textArg?.isNotEmpty() == true) {
                edit.setText(textArg)
            }

            ok.setOnClickListener {
                if (!edit.text.isNullOrBlank()) {
                    val content = edit.text.toString()
                    viewModel.save(content)
                }
                findNavController().navigateUp()
            }

            val callback =
                requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
                    val text: String = edit.text.toString()
                    preferences?.edit {
                        this.putString("draft", text)
                    }
                    parentFragmentManager.popBackStack()
                }
        }
        return binding.root
    }

    companion object {
        const val CONTENT_KEY = "CONTENT_KEY"
    }
}