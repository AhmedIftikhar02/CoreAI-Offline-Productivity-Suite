package com.example.core_ai_offline.data.repository;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ReminderRepositoryImpl_Factory implements Factory<ReminderRepositoryImpl> {
  private final Provider<Context> contextProvider;

  public ReminderRepositoryImpl_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ReminderRepositoryImpl get() {
    return newInstance(contextProvider.get());
  }

  public static ReminderRepositoryImpl_Factory create(Provider<Context> contextProvider) {
    return new ReminderRepositoryImpl_Factory(contextProvider);
  }

  public static ReminderRepositoryImpl newInstance(Context context) {
    return new ReminderRepositoryImpl(context);
  }
}
