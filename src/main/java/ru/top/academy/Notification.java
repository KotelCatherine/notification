package ru.top.academy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Notification {

    private final Random random = new Random();
    private final List<String> messageHistories = new ArrayList<>();
    private String type;
    private String lastStatus;

    public void isValid(String type, String pattern) {

        if (type.matches(pattern)) {
            this.type = type;
        } else {
            throw new IllegalArgumentException("Invalid format");
        }

    }

    public void sendMessage(String message) {

        if (canSendNow()) {

            extracted();

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            String historyEntry = String.format("[%s] %s: \"%s\"", timestamp, lastStatus, message);

            messageHistories.add(historyEntry);

        } else {
            System.out.println(getErrorMessage());
        }

    }

    public String getStatus() {
        return lastStatus != null ? lastStatus : "Еще не было отправлений.";
    }

    public String getType() {
        return type;
    }

    public String messageHistory() {

        System.out.println(describe());

        return messageHistories.isEmpty() ? "История сообщений пуста." : String.valueOf(messageHistories);

    }

    public abstract String describe();

    public abstract boolean canSendNow();

    public abstract String getErrorMessage();

    private boolean isSuccess() {
        return random.nextInt(100) >= 10;
    }

    private void extracted() {
        String result = isSuccess() ? "sent" : "failed";
        this.lastStatus = result;
    }

}
