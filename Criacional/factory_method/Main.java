public class Main {
    public static void main(String[] args) {
        NotificationService emailService = new NotificationService(new EmailNotificationFactory());
        emailService.notifyUser("Bem-vindo ao sistema!");

        NotificationService smsService = new NotificationService(new SMSNotificationFactory());
        smsService.notifyUser("Bem-vindo ao sistema!");

        NotificationService pushService = new NotificationService(new PushNotificationFactory());
        pushService.notifyUser("Bem-vindo ao sistema!");
    }
}
