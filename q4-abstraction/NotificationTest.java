// Name: ADANE EDWIN NANA ADARKWA YIADOM | Student ID: 22461391 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "A".repeat(200))); // 2 parts
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new EmailNotification("ama@st.ug.edu.gh",
                "Your exam timetable has been published on the portal."));
        service.add(new EmailNotification("ama.mensah@ug", "No dot after the @."));
        service.add(new PushNotification("tok_abc12345", "Assignment due Friday."));
        service.add(new PushNotification("tok_1", "Token is too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
