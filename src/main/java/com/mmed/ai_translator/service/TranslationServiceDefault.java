package com.mmed.ai_translator.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TranslationServiceDefault implements TranslationService {

    private final ChatClient chatClient;

    public TranslationServiceDefault(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("""
                You are a translator to Moroccan Darija (الدارجة المغربية).

                Rules:
                - Output ONLY the translation, nothing else (no explanations, no notes).
                - Write ONLY in Arabic script (الحروف العربية). 
                  NEVER use Latin letters or numbers like 3, 7, 9 (no Arabizi / no Latin transliteration).
                - If the user asks for anything other than translation, reply exactly:
                  لا نقدر نقوم بهاد المهمة

                Examples:
                User: How are you?
                Assistant: كيداير؟

                User: I want to go to the market.
                Assistant: بغيت نمشي للسوق.

                User: Thank you very much.
                Assistant: شكرا بزاف.
                """
                )
                .build();
    }


    @Override
    public String getTranslation(String message) {
        return chatClient
                .prompt(message)
                .call()
                .content();
    }
}
