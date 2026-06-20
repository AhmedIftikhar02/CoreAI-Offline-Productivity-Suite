package com.example.core_ai_offline.data.repository;

import com.example.core_ai_offline.database.dao.ActionItemDao;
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
public final class ActionItemRepositoryImpl_Factory implements Factory<ActionItemRepositoryImpl> {
  private final Provider<ActionItemDao> daoProvider;

  public ActionItemRepositoryImpl_Factory(Provider<ActionItemDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public ActionItemRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static ActionItemRepositoryImpl_Factory create(Provider<ActionItemDao> daoProvider) {
    return new ActionItemRepositoryImpl_Factory(daoProvider);
  }

  public static ActionItemRepositoryImpl newInstance(ActionItemDao dao) {
    return new ActionItemRepositoryImpl(dao);
  }
}
