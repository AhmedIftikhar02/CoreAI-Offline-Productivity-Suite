package com.example.core_ai_offline.core.security;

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
public final class PassphraseManager_Factory implements Factory<PassphraseManager> {
  private final Provider<Context> contextProvider;

  public PassphraseManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PassphraseManager get() {
    return newInstance(contextProvider.get());
  }

  public static PassphraseManager_Factory create(Provider<Context> contextProvider) {
    return new PassphraseManager_Factory(contextProvider);
  }

  public static PassphraseManager newInstance(Context context) {
    return new PassphraseManager(context);
  }
}
