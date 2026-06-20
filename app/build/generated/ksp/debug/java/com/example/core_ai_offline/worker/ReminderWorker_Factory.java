package com.example.core_ai_offline.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.example.core_ai_offline.domain.repository.ActionItemRepository;
import dagger.internal.DaggerGenerated;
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
public final class ReminderWorker_Factory {
  private final Provider<ActionItemRepository> actionItemRepositoryProvider;

  public ReminderWorker_Factory(Provider<ActionItemRepository> actionItemRepositoryProvider) {
    this.actionItemRepositoryProvider = actionItemRepositoryProvider;
  }

  public ReminderWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, actionItemRepositoryProvider.get());
  }

  public static ReminderWorker_Factory create(
      Provider<ActionItemRepository> actionItemRepositoryProvider) {
    return new ReminderWorker_Factory(actionItemRepositoryProvider);
  }

  public static ReminderWorker newInstance(Context context, WorkerParameters params,
      ActionItemRepository actionItemRepository) {
    return new ReminderWorker(context, params, actionItemRepository);
  }
}
