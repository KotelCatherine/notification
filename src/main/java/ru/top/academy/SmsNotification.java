package ru.top.academy;

import java.time.LocalTime;

public class SmsNotification extends Notification {

    private static final String PHONE_PATTERN =
            "^((\\+7|7|8)+([0-9]){10,15})$";

    public SmsNotification(String phoneNumber) {
        super.isValid(phoneNumber, PHONE_PATTERN);
    }

    @Override
    public String describe() {
        return "SMS: " + super.getType();
    }

    @Override
    public boolean canSendNow() {
        int hour = LocalTime.now().getHour();
        return hour >= 8 && hour < 22;
    }

    @Override
    public String getErrorMessage() {
        return "Отправка невозможна — вне допустимого времени";
    }

}
