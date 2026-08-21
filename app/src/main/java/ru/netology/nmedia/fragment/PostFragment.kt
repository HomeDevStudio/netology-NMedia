package ru.netology.nmedia.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.PopupMenu
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.FragmentPostBinding
import ru.netology.nmedia.fragment.FeedFragment.Companion.idArg
import ru.netology.nmedia.viewmodel.PostViewModel

class PostFragment : Fragment() {
    private val viewModel: PostViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentPostBinding.inflate(layoutInflater)
        val postId: Long = (arguments?.idArg)?.toLong() ?: -1
        viewModel.data.observe(viewLifecycleOwner) { posts ->
            val post = posts.find { it.id == postId } ?: return@observe
            with(binding) {
                author.text = post.author
                published.text = post.published
                content.text = post.content

                if (post.videoURL.isNotEmpty()) {
                    videoGroup.visibility = View.VISIBLE
                } else {
                    videoGroup.visibility = View.GONE
                }

                like.isChecked = post.likedByMe
                like.text = formatCount(post.likes)
                like.setOnClickListener {
                    viewModel.likeById(post.id)
                }
                share.text = formatCount(post.shareCount)
                share.setOnClickListener {
                    viewModel.shareById(post.id)
                }
                viewsCount.text = formatCount(post.viewsCount)

                menu.setOnClickListener {
                    PopupMenu(it.context, it).apply {
                        inflate(R.menu.post_menu)

                        setOnMenuItemClickListener { item ->
                            when (item.itemId) {
                                R.id.remove -> {
                                    viewModel.removeById(postId)
                                    findNavController().navigateUp()
                                    true
                                }

                                R.id.edit -> {
                                    viewModel.edit(post)
                                    findNavController().navigate(
                                        R.id.action_postFragment_to_editFragment,
                                        Bundle().apply {
                                            contentArg = content.text.toString()
                                        })
                                    true
                                }

                                else -> false
                            }
                        }
                        show()
                    }
                }
            }
        }
        return binding.root
    }

    private fun formatCount(count: Int): String {
        val num = count.toDouble() / 1000
        return if (num in 1.0..999.9) {
            "${"%.1f".format(num).trimEnd { it == '0' }.trimEnd { it == ',' }}K"
        } else if (num > 999.9) {
            "${"%.1f".format(num / 1000).trimEnd { it == '0' }.trimEnd { it == ',' }}M"
        } else {
            count.toString()
        }
    }

    companion object {
        private const val CONTENT = "content"
        var Bundle.contentArg: String?
            set(value) = putString(CONTENT, value)
            get() = getString(CONTENT)
    }
}