
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BookingFrequency {

    public static void main(String[] args) {

        // Step 1: Create a list of booking statuses
        ArrayList<String> bookings = new ArrayList<>();

        bookings.add("PENDING");
        bookings.add("CONFIRMED");
        bookings.add("PENDING");
        bookings.add("COMPLETED");
        bookings.add("CONFIRMED");
        bookings.add("PENDING");
        bookings.add("CANCELLED");
        bookings.add("COMPLETED");

        // Step 2: Create a HashMap
        HashMap<String, Integer> frequency = new HashMap<>();

        // Step 3: Count each booking status
        for (String status : bookings) {

            frequency.put(
                status,
                frequency.getOrDefault(status, 0) + 1
            );
        }

        // Step 4: Display results using entrySet()
        System.out.println("BOOKMYVENUE BOOKING FREQUENCY");
        System.out.println("-----------------------------");

        for (Map.Entry<String, Integer> entry :
                frequency.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        System.out.println("-----------------------------");
        System.out.println("Total bookings: " + bookings.size());
    }
}
