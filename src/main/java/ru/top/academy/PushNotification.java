package ru.top.academy;

import ru.top.academy.entity.UserImpl;

public class PushNotification extends Notification {

    UserImpl user;

    private static final String PUSH_PATTERN =
            "^.{8,}$";

    public PushNotification(String device, UserImpl user) {

        super.isValid(device, PUSH_PATTERN);
        this.user = user;

    }

    @Override
    public String describe() {
        return "Push: " + super.getType();
    }

    @Override
    public boolean canSendNow() {
        return user.isOnline();
    }

    @Override
    public String getErrorMessage() {
        return "Отправка невозможна — пользователь не онлайн";
    }

}
