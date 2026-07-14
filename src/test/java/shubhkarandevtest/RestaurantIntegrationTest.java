package shubhkarandevtest;

import com.shubhkarandev.Person;
import com.shubhkarandev.ReservationQueue;
import com.shubhkarandev.RestaurantQueueSystem;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * verifying proper functioning of synchronized queue system among workers
 * for managing restaurant reservations and waitlists, ensuring no duplicates and respecting max capacity.
 */
class RestaurantIntegrationTest {

    @Test
    void fullRestaurantScenarioBehavesCorrectlyEndToEnd() {

        RestaurantQueueSystem restaurant =
                new RestaurantQueueSystem("Lionel's Sports Bar", 1000);
        restaurant.addEmployee("Lionel");

        List<String> alreadyWaiting = new ArrayList<>();
        for (int i = 1; i <= 500; i++) {
            alreadyWaiting.add("Guest " + i);
        }
        int addedInStepTwo = restaurant.registerFromWaitlist(alreadyWaiting);

        assertEquals(500, addedInStepTwo);
        assertEquals(500, restaurant.totalWaiting());

        Person firstServed = restaurant.serveNextFrom("Lionel");
        Person secondServed = restaurant.serveNextFrom("Lionel");

        assertEquals("Guest 1", firstServed.getName());
        assertEquals("Guest 2", secondServed.getName());
        assertEquals(498, restaurant.totalWaiting());

        ReservationQueue lionelQueue = restaurant.getQueues().get(0);
        assertEquals(2, lionelQueue.getorderTable().size());

        restaurant.addEmployee("Ronaldo");
        assertEquals(2, restaurant.getQueues().size());

        List<String> newWaitlist = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            newWaitlist.add("Waitlist Guest " + i);
        }
        int addedInStepFive = restaurant.registerFromWaitlist(newWaitlist);

        assertEquals(502, addedInStepFive);
        assertEquals(1000, restaurant.totalWaiting());
        assertTrue(restaurant.totalWaiting() <= restaurant.getMaxTotalCapacity());

        ReservationQueue ronaldoQueue = restaurant.getQueues().get(1);
        assertEquals(500, lionelQueue.size());
        assertEquals(500, ronaldoQueue.size());
    }

    @Test
    void scalingToAThirdEmployeeStillRespectsSharedCapacityAndNoDuplicates() {

        RestaurantQueueSystem restaurant = new RestaurantQueueSystem("Lionel's Sports Bar", 9);
        restaurant.addEmployee("Lionel");
        restaurant.addEmployee("Ronaldo");
        restaurant.addEmployee("Messi"); // a third employee, hired later

        List<String> guests = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            guests.add("Guest " + i);
        }
        int added = restaurant.registerFromWaitlist(guests);

        assertEquals(9, added);
        assertEquals(9, restaurant.totalWaiting());

        for (ReservationQueue q : restaurant.getQueues()) {
            assertEquals(3, q.size());
        }
    }
}
