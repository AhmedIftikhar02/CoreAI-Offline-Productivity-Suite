package com.example.core_ai_offline.domain.usecase;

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
public final class FixGrammarUseCase_Factory implements Factory<FixGrammarUseCase> {
  private final Provider<LlmRepository> llmRepositoryProvider;

  public FixGrammarUseCase_Factory(Provider<LlmRepository> llmRepositoryProvider) {
    this.llmRepositoryProvider = llmRepositoryProvider;
  }

  @Override
  public FixGrammarUseCase get() {
    return newInstance(llmRepositoryProvider.get());
  }

  public static FixGrammarUseCase_Factory create(Provider<LlmRepository> llmRepositoryProvider) {
    return new FixGrammarUseCase_Factory(llmRepositoryProvider);
  }

  public static FixGrammarUseCase newInstance(LlmRepository llmRepository) {
    return new FixGrammarUseCase(llmRepository);
  }
}
