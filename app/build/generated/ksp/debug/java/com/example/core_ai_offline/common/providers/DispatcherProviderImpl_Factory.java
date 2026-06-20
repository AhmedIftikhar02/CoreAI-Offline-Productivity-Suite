package com.example.core_ai_offline.common.providers;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class DispatcherProviderImpl_Factory implements Factory<DispatcherProviderImpl> {
  @Override
  public DispatcherProviderImpl get() {
    return newInstance();
  }

  public static DispatcherProviderImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DispatcherProviderImpl newInstance() {
    return new DispatcherProviderImpl();
  }

  private static final class InstanceHolder {
    private static final DispatcherProviderImpl_Factory INSTANCE = new DispatcherProviderImpl_Factory();
  }
}
