package com.example.core_ai_offline.domain.usecase;

import com.example.core_ai_offline.domain.repository.LlmRepository;
import com.example.core_ai_offline.domain.repository.NoteRepository;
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
public final class GenerateFlashcardsUseCase_Factory implements Factory<GenerateFlashcardsUseCase> {
  private final Provider<NoteRepository> noteRepositoryProvider;

  private final Provider<LlmRepository> llmRepositoryProvider;

  public GenerateFlashcardsUseCase_Factory(Provider<NoteRepository> noteRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider) {
    this.noteRepositoryProvider = noteRepositoryProvider;
    this.llmRepositoryProvider = llmRepositoryProvider;
  }

  @Override
  public GenerateFlashcardsUseCase get() {
    return newInstance(noteRepositoryProvider.get(), llmRepositoryProvider.get());
  }

  public static GenerateFlashcardsUseCase_Factory create(
      Provider<NoteRepository> noteRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider) {
    return new GenerateFlashcardsUseCase_Factory(noteRepositoryProvider, llmRepositoryProvider);
  }

  public static GenerateFlashcardsUseCase newInstance(NoteRepository noteRepository,
      LlmRepository llmRepository) {
    return new GenerateFlashcardsUseCase(noteRepository, llmRepository);
  }
}
