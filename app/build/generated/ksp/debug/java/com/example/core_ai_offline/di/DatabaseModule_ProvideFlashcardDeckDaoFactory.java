package com.example.core_ai_offline.di;

import com.example.core_ai_offline.database.CoreAiDatabase;
import com.example.core_ai_offline.database.dao.FlashcardDeckDao;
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
public final class DatabaseModule_ProvideFlashcardDeckDaoFactory implements Factory<FlashcardDeckDao> {
  private final Provider<CoreAiDatabase> dbProvider;

  public DatabaseModule_ProvideFlashcardDeckDaoFactory(Provider<CoreAiDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FlashcardDeckDao get() {
    return provideFlashcardDeckDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideFlashcardDeckDaoFactory create(
      Provider<CoreAiDatabase> dbProvider) {
    return new DatabaseModule_ProvideFlashcardDeckDaoFactory(dbProvider);
  }

  public static FlashcardDeckDao provideFlashcardDeckDao(CoreAiDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideFlashcardDeckDao(db));
  }
}
