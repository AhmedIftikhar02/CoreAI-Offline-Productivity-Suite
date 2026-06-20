package com.example.core_ai_offline.domain.usecase

import com.example.core_ai_offline.domain.model.ActionItem
import com.example.core_ai_offline.domain.model.Priority
import com.example.core_ai_offline.domain.repository.ActionItemRepository
import com.example.core_ai_offline.domain.repository.LlmRepository
import java.util.UUID
import javax.inject.Inject

class ParseTranscriptUseCase @Inject constructor(
    private val llmRepository: LlmRepository,
    private val actionItemRepository: ActionItemRepository
) {
    suspend operator fun invoke(transcript: String): List<ActionItem> {
        val prompt = """
            Extract all action items from the transcript below.
            Respond with ONLY a JSON array, no markdown, no explanation:
            [{"title":"...","priority":"HIGH|MEDIUM|LOW","due_at_ms":0}]
            Use due_at_ms = 0 if no due date is mentioned.
            
            TRANSCRIPT:
            $transcript
        """.trimIndent()

        val raw = llmRepository.runPrompt(prompt)
        val now = System.currentTimeMillis()

        val items = parseItems(raw, now)
        actionItemRepository.saveItems(items)
        return items
    }

    private fun parseItems(json: String, now: Long): List<ActionItem> {
        val titlePattern = Regex(""""title"\s*:\s*"([^"]+)"""")
        val priorityPattern = Regex(""""priority"\s*:\s*"([^"]+)"""")
        val duePattern = Regex(""""due_at_ms"\s*:\s*(\d+)""")

        val titles = titlePattern.findAll(json).map { it.groupValues[1] }.toList()
        val priorities = priorityPattern.findAll(json).map { it.groupValues[1] }.toList()
        val dues = duePattern.findAll(json).map { it.groupValues[1].toLongOrNull() ?: 0L }.toList()

        return titles.mapIndexed { i, title ->
            ActionItem(
                itemId = UUID.randomUUID().toString(),
                title = title,
                priority = Priority.fromString(priorities.getOrElse(i) { "LOW" }),
                dueAtMs = dues.getOrElse(i) { 0L },
                isDone = false,
                workManagerId = "",
                createdAtMs = now
            )
        }
    }
}