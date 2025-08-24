package ru.top.academy;


import ru.top.academy.entity.User;

public class Main {
    public static void main(String[] args) {

        Notification email = new EmailNotification("academ@ya.com");
        email.sendMessage("Hello my Dear friend!");
        System.out.println(email.messageHistory());

        Notification sms = new SmsNotification("+79333258048");
        sms.sendMessage("Hi mine");
        sms.sendMessage("Hi mini");
        System.out.println(sms.messageHistory());
        System.out.println(sms.getStatus());


        User firstUser = new User();
        firstUser.setOnline(true);

        Notification positivePush = new PushNotification("device ZX80B", firstUser);
        positivePush.sendMessage("Something good.");
        System.out.println(positivePush.messageHistory());

        User secondUser = new User();
        secondUser.setOnline(false);

        Notification negativePush = new PushNotification("device ZX80B", secondUser);
        negativePush.sendMessage("Something wrong.");
        System.out.println(negativePush.messageHistory());

    }
}