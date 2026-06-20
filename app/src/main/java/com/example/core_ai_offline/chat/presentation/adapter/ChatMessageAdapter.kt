package com.example.core_ai_offline.chat.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.core_ai_offline.databinding.ItemChatMessageBinding
import com.example.core_ai_offline.domain.model.Message
import com.example.core_ai_offline.domain.model.MessageRole
import io.noties.markwon.Markwon

/**
 * Renders persisted [Message] items plus an optional live streaming bubble
 * appended as a synthetic last item — never written to the DB mid-stream.
 */
class ChatMessageAdapter : ListAdapter<Message, ChatMessageAdapter.MessageViewHolder>(DiffCallback) {

    private var streamingToken: String? = null

    /**
     * Called by Fragment on every UiState emission.
     * [streamingToken] non-null → appends a synthetic streaming bubble after the list.
     */
    fun submitListWithStreaming(messages: List<Message>, streamingToken: String?) {
        this.streamingToken = streamingToken
        submitList(messages.toList())       // DiffUtil runs on background thread automatically
    }

    override fun getItemCount(): Int =
        super.getItemCount() + if (streamingToken != null) 1 else 0

    override fun getItemViewType(position: Int): Int =
        if (position == super.getItemCount() && streamingToken != null) VIEW_TYPE_STREAMING
        else VIEW_TYPE_MESSAGE

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemChatMessageBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MessageViewHolder(binding, Markwon.create(parent.context))
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        if (getItemViewType(position) == VIEW_TYPE_STREAMING) {
            holder.bindStreaming(streamingToken ?: "")
        } else {
            holder.bind(getItem(position))
        }
    }

    inner class MessageViewHolder(
        private val binding: ItemChatMessageBinding,
        private val markwon: Markwon
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message) {
            val isUser = message.role == MessageRole.USER
            applyBubbleSide(isUser)
            markwon.setMarkdown(binding.tvContent, message.content)
            binding.progressStreaming.isVisible = false

            binding.tvTokenSpeed.isVisible = !isUser && message.tokenSpeed > 0f
            binding.tvTokenSpeed.text = "%.1f tok/s".format(message.tokenSpeed)

            // Long-press → copy to clipboard
            binding.tvContent.setOnLongClickListener {
                val clipboard = binding.root.context
                    .getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                        as android.content.ClipboardManager
                clipboard.setPrimaryClip(
                    android.content.ClipData.newPlainText("message", message.content)
                )
                true
            }
        }

        fun bindStreaming(token: String) {
            applyBubbleSide(isUser = false)
            markwon.setMarkdown(binding.tvContent, token)
            binding.progressStreaming.isVisible = token.isEmpty()   // Spinner before first token
            binding.tvTokenSpeed.isVisible = false
        }

        private fun applyBubbleSide(isUser: Boolean) {
            binding.containerBubble.apply {
                gravity = if (isUser) android.view.Gravity.END else android.view.Gravity.START
            }
            binding.tvContent.setBackgroundResource(
                if (isUser) com.example.core_ai_offline.R.drawable.bg_bubble_user
                else com.example.core_ai_offline.R.drawable.bg_bubble_model
            )
        }
    }

    companion object {
        private const val VIEW_TYPE_MESSAGE = 0
        private const val VIEW_TYPE_STREAMING = 1

        private val DiffCallback = object : DiffUtil.ItemCallback<Message>() {
            override fun areItemsTheSame(old: Message, new: Message) =
                old.messageId == new.messageId
            override fun areContentsTheSame(old: Message, new: Message) = old == new
        }
    }
}