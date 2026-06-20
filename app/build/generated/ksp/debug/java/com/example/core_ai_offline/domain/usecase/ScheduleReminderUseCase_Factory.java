package com.example.core_ai_offline.domain.usecase;

import com.example.core_ai_offline.domain.repository.ActionItemRepository;
import com.example.core_ai_offline.domain.repository.ReminderRepository;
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
public final class ScheduleReminderUseCase_Factory implements Factory<ScheduleReminderUseCase> {
  private final Provider<ReminderRepository> reminderRepositoryProvider;

  private final Provider<ActionItemRepository> actionItemRepositoryProvider;

  public ScheduleReminderUseCase_Factory(Provider<ReminderRepository> reminderRepositoryProvider,
      Provider<ActionItemRepository> actionItemRepositoryProvider) {
    this.reminderRepositoryProvider = reminderRepositoryProvider;
    this.actionItemRepositoryProvider = actionItemRepositoryProvider;
  }

  @Override
  public ScheduleReminderUseCase get() {
    return newInstance(reminderRepositoryProvider.get(), actionItemRepositoryProvider.get());
  }

  public static ScheduleReminderUseCase_Factory create(
      Provider<ReminderRepository> reminderRepositoryProvider,
      Provider<ActionItemRepository> actionItemRepositoryProvider) {
    return new ScheduleReminderUseCase_Factory(reminderRepositoryProvider, actionItemRepositoryProvider);
  }

  public static ScheduleReminderUseCase newInstance(ReminderRepository reminderRepository,
      ActionItemRepository actionItemRepository) {
    return new ScheduleReminderUseCase(reminderRepository, actionItemRepository);
  }
}
