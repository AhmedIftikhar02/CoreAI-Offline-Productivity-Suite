package com.example.core_ai_offline;

import androidx.hilt.work.HiltWorkerFactory;
import com.example.core_ai_offline.common.managers.ThemeManager;
import com.example.core_ai_offline.data.ai.LlmInferenceDataSource;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MyApplication_MembersInjector implements MembersInjector<MyApplication> {
  private final Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider;

  private final Provider<ThemeManager> themeManagerProvider;

  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public MyApplication_MembersInjector(
      Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider,
      Provider<ThemeManager> themeManagerProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.llmInferenceDataSourceProvider = llmInferenceDataSourceProvider;
    this.themeManagerProvider = themeManagerProvider;
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<MyApplication> create(
      Provider<LlmInferenceDataSource> llmInferenceDataSourceProvider,
      Provider<ThemeManager> themeManagerProvider,
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new MyApplication_MembersInjector(llmInferenceDataSourceProvider, themeManagerProvider, workerFactoryProvider);
  }

  @Override
  public void injectMembers(MyApplication instance) {
    injectLlmInferenceDataSource(instance, llmInferenceDataSourceProvider.get());
    injectThemeManager(instance, themeManagerProvider.get());
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.example.core_ai_offline.MyApplication.llmInferenceDataSource")
  public static void injectLlmInferenceDataSource(MyApplication instance,
      LlmInferenceDataSource llmInferenceDataSource) {
    instance.llmInferenceDataSource = llmInferenceDataSource;
  }

  @InjectedFieldSignature("com.example.core_ai_offline.MyApplication.themeManager")
  public static void injectThemeManager(MyApplication instance, ThemeManager themeManager) {
    instance.themeManager = themeManager;
  }

  @InjectedFieldSignature("com.example.core_ai_offline.MyApplication.workerFactory")
  public static void injectWorkerFactory(MyApplication instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
