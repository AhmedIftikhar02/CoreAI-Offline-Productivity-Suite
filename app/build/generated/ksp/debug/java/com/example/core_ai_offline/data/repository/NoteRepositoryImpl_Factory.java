package com.example.core_ai_offline.data.repository;

import com.example.core_ai_offline.database.dao.FlashcardDeckDao;
import com.example.core_ai_offline.database.dao.NoteDao;
import com.squareup.moshi.Moshi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class NoteRepositoryImpl_Factory implements Factory<NoteRepositoryImpl> {
  private final Provider<NoteDao> noteDaoProvider;

  private final Provider<FlashcardDeckDao> deckDaoProvider;

  private final Provider<Moshi> moshiProvider;

  public NoteRepositoryImpl_Factory(Provider<NoteDao> noteDaoProvider,
      Provider<FlashcardDeckDao> deckDaoProvider, Provider<Moshi> moshiProvider) {
    this.noteDaoProvider = noteDaoProvider;
    this.deckDaoProvider = deckDaoProvider;
    this.moshiProvider = moshiProvider;
  }

  @Override
  public NoteRepositoryImpl get() {
    return newInstance(noteDaoProvider.get(), deckDaoProvider.get(), moshiProvider.get());
  }

  public static NoteRepositoryImpl_Factory create(Provider<NoteDao> noteDaoProvider,
      Provider<FlashcardDeckDao> deckDaoProvider, Provider<Moshi> moshiProvider) {
    return new NoteRepositoryImpl_Factory(noteDaoProvider, deckDaoProvider, moshiProvider);
  }

  public static NoteRepositoryImpl newInstance(NoteDao noteDao, FlashcardDeckDao deckDao,
      Moshi moshi) {
    return new NoteRepositoryImpl(noteDao, deckDao, moshi);
  }
}
