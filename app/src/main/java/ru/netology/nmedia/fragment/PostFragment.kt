package ru.netology.nmedia.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import ru.netology.nmedia.databinding.FragmentPostBinding
import ru.netology.nmedia.fragment.FeedFragment.Companion.idArg
import ru.netology.nmedia.viewmodel.PostViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val POST_ID = "post_id"

/**
 * A simple [Fragment] subclass.
 * Use the [PostFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PostFragment : Fragment() {
//    private var postId: Long? = null
    private val viewModel: PostViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentPostBinding.inflate(layoutInflater)
        val postId :Long = (arguments?.idArg)?.toLong() ?: -1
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

                share.text = formatCount(post.shareCount)

                viewsCount.text = formatCount(post.viewsCount)
            }
        }

        return binding.root
    }

//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param postId Parameter 1.
//         * @return A new instance of fragment PostFragment.
//         */
//        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(postId: Long) =
//            PostFragment().apply {
//                arguments = Bundle().apply {
//                    putLong(POST_ID, postId)
//                }
//            }
//    }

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
}