package com.example.core_ai_offline.domain.usecase;

import com.example.core_ai_offline.domain.repository.ChatRepository;
import com.example.core_ai_offline.domain.repository.LlmRepository;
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
public final class SendMessageUseCase_Factory implements Factory<SendMessageUseCase> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<LlmRepository> llmRepositoryProvider;

  public SendMessageUseCase_Factory(Provider<ChatRepository> chatRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.llmRepositoryProvider = llmRepositoryProvider;
  }

  @Override
  public SendMessageUseCase get() {
    return newInstance(chatRepositoryProvider.get(), llmRepositoryProvider.get());
  }

  public static SendMessageUseCase_Factory create(Provider<ChatRepository> chatRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider) {
    return new SendMessageUseCase_Factory(chatRepositoryProvider, llmRepositoryProvider);
  }

  public static SendMessageUseCase newInstance(ChatRepository chatRepository,
      LlmRepository llmRepository) {
    return new SendMessageUseCase(chatRepository, llmRepository);
  }
}
