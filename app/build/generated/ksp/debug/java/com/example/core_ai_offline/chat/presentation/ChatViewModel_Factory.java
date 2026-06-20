package com.example.core_ai_offline.chat.presentation;

import com.example.core_ai_offline.common.providers.DispatcherProvider;
import com.example.core_ai_offline.domain.repository.ChatRepository;
import com.example.core_ai_offline.domain.repository.LlmRepository;
import com.example.core_ai_offline.domain.usecase.SendMessageUseCase;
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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<LlmRepository> llmRepositoryProvider;

  private final Provider<SendMessageUseCase> sendMessageUseCaseProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public ChatViewModel_Factory(Provider<ChatRepository> chatRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider,
      Provider<SendMessageUseCase> sendMessageUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.llmRepositoryProvider = llmRepositoryProvider;
    this.sendMessageUseCaseProvider = sendMessageUseCaseProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(chatRepositoryProvider.get(), llmRepositoryProvider.get(), sendMessageUseCaseProvider.get(), dispatchersProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<ChatRepository> chatRepositoryProvider,
      Provider<LlmRepository> llmRepositoryProvider,
      Provider<SendMessageUseCase> sendMessageUseCaseProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new ChatViewModel_Factory(chatRepositoryProvider, llmRepositoryProvider, sendMessageUseCaseProvider, dispatchersProvider);
  }

  public static ChatViewModel newInstance(ChatRepository chatRepository,
      LlmRepository llmRepository, SendMessageUseCase sendMessageUseCase,
      DispatcherProvider dispatchers) {
    return new ChatViewModel(chatRepository, llmRepository, sendMessageUseCase, dispatchers);
  }
}
