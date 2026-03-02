import com.example.tickets.IncidentTicket;
import com.example.tickets.TicketService;

import java.util.List;

public class TryIt {

    public static void main(String[] args) {
        TicketService service = new TicketService();

        IncidentTicket t = service.createTicket("TCK-1001", "reporter@example.com", "Payment failing on checkout");
        System.out.println("Created: " + t);

        IncidentTicket assigned = service.assign(t, "agent@example.com");
        System.out.println("\nAfter assign (new object): " + assigned);
        System.out.println("Original unchanged: " + t);

        IncidentTicket escalated = service.escalateToCritical(assigned);
        System.out.println("\nAfter escalate (new object): " + escalated);
        System.out.println("Assigned ticket unchanged: " + assigned);

        List<String> tags = escalated.getTags();
        try {
            tags.add("HACKED_FROM_OUTSIDE");
            System.out.println("\nTag mutation succeeded (unexpected)");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nTag mutation blocked — list is unmodifiable (expected)");
        }

        IncidentTicket custom = IncidentTicket.builder()
                .id("TCK-2001")
                .reporterEmail("admin@example.com")
                .title("DB connection pool exhausted")
                .priority("HIGH")
                .slaMinutes(60)
                .source("WEBHOOK")
                .customerVisible(true)
                .addTag("DB")
                .addTag("INFRA")
                .build();
        System.out.println("\nCustom ticket: " + custom);
    }
}
