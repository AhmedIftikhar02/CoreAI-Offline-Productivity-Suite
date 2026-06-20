package com.example.core_ai_offline.notes.presentation;

import com.example.core_ai_offline.common.providers.DispatcherProvider;
import com.example.core_ai_offline.domain.repository.NoteRepository;
import com.example.core_ai_offline.domain.usecase.FixGrammarUseCase;
import com.example.core_ai_offline.domain.usecase.GenerateFlashcardsUseCase;
import com.example.core_ai_offline.domain.usecase.SummarizeNoteUseCase;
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
public final class NotesViewModel_Factory implements Factory<NotesViewModel> {
  private final Provider<NoteRepository> noteRepositoryProvider;

  private final Provider<SummarizeNoteUseCase> summarizeUseCaseProvider;

  private final Provider<GenerateFlashcardsUseCase> flashcardsUseCaseProvider;

  private final Provider<FixGrammarUseCase> grammarUseCaseProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public NotesViewModel_Factory(Provider<NoteRepository> noteRepositoryProvider,
      Provider<SummarizeNoteUseCase> summarizeUseCaseProvider,
      Provider<GenerateFlashcardsUseCase> flashcardsUseCaseProvider,
      Provider<FixGrammarUseCase> grammarUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.noteRepositoryProvider = noteRepositoryProvider;
    this.summarizeUseCaseProvider = summarizeUseCaseProvider;
    this.flashcardsUseCaseProvider = flashcardsUseCaseProvider;
    this.grammarUseCaseProvider = grammarUseCaseProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public NotesViewModel get() {
    return newInstance(noteRepositoryProvider.get(), summarizeUseCaseProvider.get(), flashcardsUseCaseProvider.get(), grammarUseCaseProvider.get(), dispatchersProvider.get());
  }

  public static NotesViewModel_Factory create(Provider<NoteRepository> noteRepositoryProvider,
      Provider<SummarizeNoteUseCase> summarizeUseCaseProvider,
      Provider<GenerateFlashcardsUseCase> flashcardsUseCaseProvider,
      Provider<FixGrammarUseCase> grammarUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new NotesViewModel_Factory(noteRepositoryProvider, summarizeUseCaseProvider, flashcardsUseCaseProvider, grammarUseCaseProvider, dispatchersProvider);
  }

  public static NotesViewModel newInstance(NoteRepository noteRepository,
      SummarizeNoteUseCase summarizeUseCase, GenerateFlashcardsUseCase flashcardsUseCase,
      FixGrammarUseCase grammarUseCase, DispatcherProvider dispatchers) {
    return new NotesViewModel(noteRepository, summarizeUseCase, flashcardsUseCase, grammarUseCase, dispatchers);
  }
}
