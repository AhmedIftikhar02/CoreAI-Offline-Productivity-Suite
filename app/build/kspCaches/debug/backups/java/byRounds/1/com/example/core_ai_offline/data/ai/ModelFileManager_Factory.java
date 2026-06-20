package com.example.core_ai_offline.data.ai;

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
public final class ModelFileManager_Factory implements Factory<ModelFileManager> {
  private final Provider<Context> contextProvider;

  public ModelFileManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ModelFileManager get() {
    return newInstance(contextProvider.get());
  }

  public static ModelFileManager_Factory create(Provider<Context> contextProvider) {
    return new ModelFileManager_Factory(contextProvider);
  }

  public static ModelFileManager newInstance(Context context) {
    return new ModelFileManager(context);
  }
}
