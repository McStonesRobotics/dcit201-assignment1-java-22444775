// Name: Noble Ekpe Thompson
// Student ID: 22444775
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your registration deadline is Friday. Please complete it on time."
        ));

        service.add(new EmailNotification(
                "student@example.com",
                "The faculty would like to remind all students about the upcoming examinations."
        ));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notice in the student app."
        ));

        service.add(new SmsNotification(
                "12345",
                "This phone number is invalid."
        ));

        String longSmsMessage =
                "The faculty meeting will take place on Friday at 10 AM. "
                + "Please arrive early and bring your student identification card. "
                + "Important updates about registration and examinations "
                + "will also be shared with everyone attending.";

        service.add(new SmsNotification(
                "0247654321",
                longSmsMessage
        ));

        System.out.println("STUDENT NOTIFICATION SERVICE");
        System.out.println("----------------------------------------");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        System.out.println("----------------------------------------");

        System.out.println("SCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-30 09:00");

        
    }
}
