package com.example.core_ai_offline.domain.usecase;

import com.example.core_ai_offline.domain.repository.ActionItemRepository;
import com.example.core_ai_offline.domain.repository.LlmRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class ParseTranscriptUseCase_Factory implements Factory<ParseTranscriptUseCase> {
  private final Provider<LlmRepository> llmRepositoryProvider;

  private final Provider<ActionItemRepository> actionItemRepositoryProvider;

  public ParseTranscriptUseCase_Factory(Provider<LlmRepository> llmRepositoryProvider,
      Provider<ActionItemRepository> actionItemRepositoryProvider) {
    this.llmRepositoryProvider = llmRepositoryProvider;
    this.actionItemRepositoryProvider = actionItemRepositoryProvider;
  }

  @Override
  public ParseTranscriptUseCase get() {
    return newInstance(llmRepositoryProvider.get(), actionItemRepositoryProvider.get());
  }

  public static ParseTranscriptUseCase_Factory create(Provider<LlmRepository> llmRepositoryProvider,
      Provider<ActionItemRepository> actionItemRepositoryProvider) {
    return new ParseTranscriptUseCase_Factory(llmRepositoryProvider, actionItemRepositoryProvider);
  }

  public static ParseTranscriptUseCase newInstance(LlmRepository llmRepository,
      ActionItemRepository actionItemRepository) {
    return new ParseTranscriptUseCase(llmRepository, actionItemRepository);
  }
}
