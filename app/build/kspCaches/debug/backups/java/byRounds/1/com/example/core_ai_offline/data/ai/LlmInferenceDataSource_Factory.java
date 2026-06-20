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
public final class LlmInferenceDataSource_Factory implements Factory<LlmInferenceDataSource> {
  private final Provider<Context> contextProvider;

  private final Provider<ModelFileManager> modelFileManagerProvider;

  public LlmInferenceDataSource_Factory(Provider<Context> contextProvider,
      Provider<ModelFileManager> modelFileManagerProvider) {
    this.contextProvider = contextProvider;
    this.modelFileManagerProvider = modelFileManagerProvider;
  }

  @Override
  public LlmInferenceDataSource get() {
    return newInstance(contextProvider.get(), modelFileManagerProvider.get());
  }

  public static LlmInferenceDataSource_Factory create(Provider<Context> contextProvider,
      Provider<ModelFileManager> modelFileManagerProvider) {
    return new LlmInferenceDataSource_Factory(contextProvider, modelFileManagerProvider);
  }

  public static LlmInferenceDataSource newInstance(Context context,
      ModelFileManager modelFileManager) {
    return new LlmInferenceDataSource(context, modelFileManager);
  }
}
