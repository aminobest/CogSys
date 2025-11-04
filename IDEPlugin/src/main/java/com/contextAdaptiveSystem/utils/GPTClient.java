package com.contextAdaptiveSystem.utils;

import com.contextAdaptiveSystem.domain.OpenAIConfig;
import com.theokanning.openai.completion.chat.ChatCompletionChoice;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;

import com.theokanning.openai.service.OpenAiService;
import org.apache.commons.collections.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class GPTClient {


    static OpenAIConfig settings = new OpenAIConfig();



    public static List<ChatCompletionChoice> callChatGPT(String code) {



        try {
            Locale.setDefault(Locale.getDefault());
            OpenAiService service = new OpenAiService(settings.getGptKey());

            // Prepare chat messages
            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.SYSTEM.value(), settings.getExplanationQuery()));
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), code));

            // Filter redundant messages
            List<ChatMessage> filteredMessages = filterMessages(messages);

            // Create chat completion request
            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model(settings.getGptModel())
                    .messages(filteredMessages)
                    .maxTokens(settings.getGptMaxTokens())
                    .temperature(settings.getModelTemperature())
                    .build();

            return service.createChatCompletion(chatCompletionRequest).getChoices();

        } catch (Exception e) {
            System.out.println(e);
            throw e;
        }
    }

    // Method to filter redundant messages
    private static List<ChatMessage> filterMessages(List<ChatMessage> messages) {
        return messages.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    public static String deriveResponse(List<ChatCompletionChoice> choices) {
        if (CollectionUtils.isEmpty(choices)) {
            return "ChatGPT response is empty, please check your network or config!";
        }
        return choices.get(0).getMessage().getContent().toString();
    }
}
