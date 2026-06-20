package com.example.core_ai_offline.voice.presentation;

import com.example.core_ai_offline.common.providers.DispatcherProvider;
import com.example.core_ai_offline.domain.repository.ActionItemRepository;
import com.example.core_ai_offline.domain.usecase.ParseTranscriptUseCase;
import com.example.core_ai_offline.domain.usecase.ScheduleReminderUseCase;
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
public final class VoiceViewModel_Factory implements Factory<VoiceViewModel> {
  private final Provider<ActionItemRepository> actionItemRepositoryProvider;

  private final Provider<ParseTranscriptUseCase> parseTranscriptUseCaseProvider;

  private final Provider<ScheduleReminderUseCase> scheduleReminderUseCaseProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public VoiceViewModel_Factory(Provider<ActionItemRepository> actionItemRepositoryProvider,
      Provider<ParseTranscriptUseCase> parseTranscriptUseCaseProvider,
      Provider<ScheduleReminderUseCase> scheduleReminderUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.actionItemRepositoryProvider = actionItemRepositoryProvider;
    this.parseTranscriptUseCaseProvider = parseTranscriptUseCaseProvider;
    this.scheduleReminderUseCaseProvider = scheduleReminderUseCaseProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public VoiceViewModel get() {
    return newInstance(actionItemRepositoryProvider.get(), parseTranscriptUseCaseProvider.get(), scheduleReminderUseCaseProvider.get(), dispatchersProvider.get());
  }

  public static VoiceViewModel_Factory create(
      Provider<ActionItemRepository> actionItemRepositoryProvider,
      Provider<ParseTranscriptUseCase> parseTranscriptUseCaseProvider,
      Provider<ScheduleReminderUseCase> scheduleReminderUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new VoiceViewModel_Factory(actionItemRepositoryProvider, parseTranscriptUseCaseProvider, scheduleReminderUseCaseProvider, dispatchersProvider);
  }

  public static VoiceViewModel newInstance(ActionItemRepository actionItemRepository,
      ParseTranscriptUseCase parseTranscriptUseCase,
      ScheduleReminderUseCase scheduleReminderUseCase, DispatcherProvider dispatchers) {
    return new VoiceViewModel(actionItemRepository, parseTranscriptUseCase, scheduleReminderUseCase, dispatchers);
  }
}
