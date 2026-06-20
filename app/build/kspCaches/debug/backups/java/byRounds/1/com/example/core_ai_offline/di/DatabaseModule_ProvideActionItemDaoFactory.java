package com.example.core_ai_offline.di;

import com.example.core_ai_offline.database.CoreAiDatabase;
import com.example.core_ai_offline.database.dao.ActionItemDao;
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
public final class DatabaseModule_ProvideActionItemDaoFactory implements Factory<ActionItemDao> {
  private final Provider<CoreAiDatabase> dbProvider;

  public DatabaseModule_ProvideActionItemDaoFactory(Provider<CoreAiDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ActionItemDao get() {
    return provideActionItemDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideActionItemDaoFactory create(
      Provider<CoreAiDatabase> dbProvider) {
    return new DatabaseModule_ProvideActionItemDaoFactory(dbProvider);
  }

  public static ActionItemDao provideActionItemDao(CoreAiDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideActionItemDao(db));
  }
}
