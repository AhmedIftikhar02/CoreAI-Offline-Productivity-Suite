package com.example.core_ai_offline.di;

import android.content.Context;
import com.example.core_ai_offline.core.security.PassphraseManager;
import com.example.core_ai_offline.database.CoreAiDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideCoreAiDatabaseFactory implements Factory<CoreAiDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<PassphraseManager> passphraseManagerProvider;

  public DatabaseModule_ProvideCoreAiDatabaseFactory(Provider<Context> contextProvider,
      Provider<PassphraseManager> passphraseManagerProvider) {
    this.contextProvider = contextProvider;
    this.passphraseManagerProvider = passphraseManagerProvider;
  }

  @Override
  public CoreAiDatabase get() {
    return provideCoreAiDatabase(contextProvider.get(), passphraseManagerProvider.get());
  }

  public static DatabaseModule_ProvideCoreAiDatabaseFactory create(
      Provider<Context> contextProvider, Provider<PassphraseManager> passphraseManagerProvider) {
    return new DatabaseModule_ProvideCoreAiDatabaseFactory(contextProvider, passphraseManagerProvider);
  }

  public static CoreAiDatabase provideCoreAiDatabase(Context context,
      PassphraseManager passphraseManager) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCoreAiDatabase(context, passphraseManager));
  }
}
