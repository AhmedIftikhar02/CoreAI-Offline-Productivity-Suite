package com.example.core_ai_offline.voice.presentation.adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.core_ai_offline.R
import com.example.core_ai_offline.databinding.ItemActionItemBinding
import com.example.core_ai_offline.domain.model.ActionItem
import com.example.core_ai_offline.domain.model.Priority
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ActionItemAdapter(
    private val onMarkDone: (String) -> Unit,
    private val onScheduleReminder: (String) -> Unit
) : ListAdapter<ActionItem, ActionItemAdapter.ActionItemViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActionItemViewHolder {
        val binding = ItemActionItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ActionItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ActionItemViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ActionItemViewHolder(
        private val binding: ItemActionItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ActionItem) {
            binding.tvTitle.text = item.title

            // Priority color stripe
            val priorityColor = when (item.priority) {
                Priority.HIGH   -> R.color.priority_high
                Priority.MEDIUM -> R.color.priority_medium
                Priority.LOW    -> R.color.priority_low
            }
            binding.viewPriorityStripe.setBackgroundColor(
                ContextCompat.getColor(binding.root.context, priorityColor)
            )

            // Priority label
            binding.tvPriority.text = item.priority.name

            // Due date
            if (item.dueAtMs > 0L) {
                val fmt = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())
                binding.tvDueDate.text = fmt.format(Date(item.dueAtMs))
            } else {
                binding.tvDueDate.text = "No due date"
            }

            // Reminder button — hide if already scheduled or no due date
            val canSchedule = item.workManagerId.isEmpty() && item.dueAtMs > 0L
            binding.btnSchedule.isEnabled = canSchedule
            binding.btnSchedule.alpha = if (canSchedule) 1f else 0.4f
            binding.btnSchedule.setOnClickListener { onScheduleReminder(item.itemId) }

            // Mark done
            binding.btnMarkDone.setOnClickListener { onMarkDone(item.itemId) }

            // Scheduled indicator
            binding.tvScheduledBadge.visibility =
                if (item.workManagerId.isNotEmpty())
                    android.view.View.VISIBLE
                else
                    android.view.View.GONE
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<ActionItem>() {
            override fun areItemsTheSame(old: ActionItem, new: ActionItem) =
                old.itemId == new.itemId
            override fun areContentsTheSame(old: ActionItem, new: ActionItem) =
                old == new
        }
    }
}