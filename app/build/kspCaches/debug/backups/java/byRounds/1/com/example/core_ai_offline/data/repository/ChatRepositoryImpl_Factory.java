package com.example.core_ai_offline.data.repository;

import com.example.core_ai_offline.data.ai.LlmInferenceDataSource;
import com.example.core_ai_offline.database.dao.ChatMessageDao;
import com.example.core_ai_offline.database.dao.ChatSessionDao;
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
public final class ChatRepositoryImpl_Factory implements Factory<ChatRepositoryImpl> {
  private final Provider<ChatSessionDao> sessionDaoProvider;

  private final Provider<ChatMessageDao> messageDaoProvider;

  private final Provider<LlmInferenceDataSource> llmDataSourceProvider;

  public ChatRepositoryImpl_Factory(Provider<ChatSessionDao> sessionDaoProvider,
      Provider<ChatMessageDao> messageDaoProvider,
      Provider<LlmInferenceDataSource> llmDataSourceProvider) {
    this.sessionDaoProvider = sessionDaoProvider;
    this.messageDaoProvider = messageDaoProvider;
    this.llmDataSourceProvider = llmDataSourceProvider;
  }

  @Override
  public ChatRepositoryImpl get() {
    return newInstance(sessionDaoProvider.get(), messageDaoProvider.get(), llmDataSourceProvider.get());
  }

  public static ChatRepositoryImpl_Factory create(Provider<ChatSessionDao> sessionDaoProvider,
      Provider<ChatMessageDao> messageDaoProvider,
      Provider<LlmInferenceDataSource> llmDataSourceProvider) {
    return new ChatRepositoryImpl_Factory(sessionDaoProvider, messageDaoProvider, llmDataSourceProvider);
  }

  public static ChatRepositoryImpl newInstance(ChatSessionDao sessionDao, ChatMessageDao messageDao,
      LlmInferenceDataSource llmDataSource) {
    return new ChatRepositoryImpl(sessionDao, messageDao, llmDataSource);
  }
}
