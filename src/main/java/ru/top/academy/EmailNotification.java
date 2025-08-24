package ru.top.academy;

public class EmailNotification extends Notification {

    private static final String EMAIL_PATTERN =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public EmailNotification(String email) {
        isValid(email, EMAIL_PATTERN);
    }

    @Override
    public void isValid(String email, String pattern) {
        super.isValid(email, pattern);
    }

    @Override
    public String describe() {
        return "Email: " + super.getType();
    }

    @Override
    public boolean canSendNow() {
        return true;
    }

    @Override
    public String getErrorMessage() {
        return "";
    }


}
