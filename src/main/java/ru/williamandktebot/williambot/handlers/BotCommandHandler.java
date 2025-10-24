package ru.williamandktebot.williambot.handlers;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class BotCommandHandler {

    public SendMessage handleCommand(String command, Long chatId) {
        return switch (command.toLowerCase()) {
            case "/start" -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Привет, я бот Уильям & Кейт! 🫖\nГотов начать смену?")
                    .build();

            case "/утро" -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Вот список задач на утро:\n1. Открыть смену\n2. Протереть столы\n3. Проверить запасы")
                    .build();

            default -> SendMessage.builder()
                    .chatId(chatId)
                    .text("Неизвестная команда. Напиши /start чтобы начать.")
                    .build();
        };
    }
}
