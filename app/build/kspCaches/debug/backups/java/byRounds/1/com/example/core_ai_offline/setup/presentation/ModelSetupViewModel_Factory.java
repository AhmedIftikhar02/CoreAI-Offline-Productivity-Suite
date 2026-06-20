package com.example.core_ai_offline.setup.presentation;

import com.example.core_ai_offline.common.providers.DispatcherProvider;
import com.example.core_ai_offline.data.ai.LlmInferenceDataSource;
import com.example.core_ai_offline.data.ai.ModelFileManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ModelSetupViewModel_Factory implements Factory<ModelSetupViewModel> {
  private final Provider<ModelFileManager> modelFileManagerProvider;

  private final Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public ModelSetupViewModel_Factory(Provider<ModelFileManager> modelFileManagerProvider,
      Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.modelFileManagerProvider = modelFileManagerProvider;
    this.llmInferenceDataSourceProvider = llmInferenceDataSourceProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public ModelSetupViewModel get() {
    return newInstance(modelFileManagerProvider.get(), llmInferenceDataSourceProvider.get(), dispatchersProvider.get());
  }

  public static ModelSetupViewModel_Factory create(
      Provider<ModelFileManager> modelFileManagerProvider,
      Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new ModelSetupViewModel_Factory(modelFileManagerProvider, llmInferenceDataSourceProvider, dispatchersProvider);
  }

  public static ModelSetupViewModel newInstance(ModelFileManager modelFileManager,
      LlmInferenceDataSource llmInferenceDataSource, DispatcherProvider dispatchers) {
    return new ModelSetupViewModel(modelFileManager, llmInferenceDataSource, dispatchers);
  }
}
