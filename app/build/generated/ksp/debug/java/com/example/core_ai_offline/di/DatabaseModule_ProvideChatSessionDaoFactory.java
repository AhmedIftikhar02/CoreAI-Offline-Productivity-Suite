package com.example.core_ai_offline.di;

import com.example.core_ai_offline.database.CoreAiDatabase;
import com.example.core_ai_offline.database.dao.ChatSessionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DatabaseModule_ProvideChatSessionDaoFactory implements Factory<ChatSessionDao> {
  private final Provider<CoreAiDatabase> dbProvider;

  public DatabaseModule_ProvideChatSessionDaoFactory(Provider<CoreAiDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ChatSessionDao get() {
    return provideChatSessionDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideChatSessionDaoFactory create(
      Provider<CoreAiDatabase> dbProvider) {
    return new DatabaseModule_ProvideChatSessionDaoFactory(dbProvider);
  }

  public static ChatSessionDao provideChatSessionDao(CoreAiDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideChatSessionDao(db));
  }
}
