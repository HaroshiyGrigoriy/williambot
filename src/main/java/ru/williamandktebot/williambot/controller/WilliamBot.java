package ru.williamandktebot.williambot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.AfterBotRegistration;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.williamandktebot.williambot.handlers.BotCommandHandler;

@Component
public class WilliamBot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer {
    private TelegramClient telegramClient;

    private String botToken;
    @Override
    public String getBotToken() {
        return botToken;
    }
    @Autowired
    private BotCommandHandler commandHandler;

    public WilliamBot(@Value("${telegram.bot.token}") String botToken){
        this.botToken = botToken;
        this.telegramClient = new OkHttpTelegramClient(getBotToken());
    }

    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public void consume(Update update) {
    if(update.hasMessage() && update.getMessage().hasText()) {
        String text = update.getMessage().getText();
        long chatId = update.getMessage().getChatId();

        SendMessage message = commandHandler.handleCommand(text,chatId);
        try {
            telegramClient.execute(message);
        }catch (TelegramApiException e){
            e.printStackTrace();
        }
    }
    }
    @AfterBotRegistration
    public void afterRegistration(BotSession session){
        System.out.println("Бот запущен: " + session.isRunning());
    }
}
