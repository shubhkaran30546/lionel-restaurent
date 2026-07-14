package com.shubhkarandev;
import java.util.*;

/**
 * Restaurant Queue Management System managing people waiting to be seated at Restaurant.
 * allowing multiple workers to manage their own queues in sync while ensuring total no of people waiting does not exceed the max capacity
 * each worker has their own queue and the system ensures that a person cannot register twice across all queues.
 *
 */
public class RestaurantQueueSystem {

    private final String restaurantName;
    private final int maxTotalCapacity;

    // Every employee gets their own queue. Starting with just Lionel.
    private final List<ReservationQueue> queues = new ArrayList<>();

    // This set is SHARED by every queue in the restaurant, which is
    // what stops someone from registering twice.
    private final Set<Integer> registeredIds = new HashSet<>();

    // Used only to generate unique demo IDs in this file's example run.
    private int nextId = 1;

    public RestaurantQueueSystem(String restaurantName, int maxTotalCapacity) {
        this.restaurantName = restaurantName;
        this.maxTotalCapacity = maxTotalCapacity;
    }

    /**
     * Hire a new employee -> give them their own queue to manage.
     */
    public void addEmployee(String employeeName) {
        ReservationQueue newQueue = new ReservationQueue(employeeName, maxTotalCapacity);
        queues.add(newQueue);
        System.out.println("[System] " + employeeName + " now has their own queue.");
    }


    /** No of people currently waiting in all queues */
    public int totalWaiting() {
        int total = 0;
        for (ReservationQueue q : queues) {
            total += q.size();
        }
        return total;
    }

    /**
     * Add a person to whichever queue currently has the FEWEST people
     * waiting. This keeps the workload balanced between employees. and people are served in FIFO order within each queue.
     */
    public void registerPerson(Person person) {
        if (registeredIds.contains(person.getId())) {
            System.out.println("[System] " + person.getName() + " is already registered.");
        }

        if (totalWaiting() >= maxTotalCapacity) {
            System.out.println("[System] " + person.getName() + " is full.");
        }

        if (queues.isEmpty()) {
            throw new IllegalStateException("No employees/queues have been set up yet.");
        }

        // Pick the queue with the shortest line (load balancing).
        ReservationQueue shortestQueue = queues.get(0);
        for (ReservationQueue q : queues) {
            if (q.size() < shortestQueue.size()) {
                shortestQueue = q;
            }
        }

        shortestQueue.addCustomer(person);
        registeredIds.add(person.getId());
    }

    /**
     * Convenience helper: registers a batch of new names, generating a
     * unique id for each one, stopping early if the restaurant fills up.
     */
    public int registerFromWaitlist(List<String> names) {
        int added = 0;
        int skipped = 0;

        for (String name : names) {
            if (totalWaiting() >= maxTotalCapacity) {
                skipped++;
                continue;
            }
            Person person = new Person(nextId++, name);
            registerPerson(person);
            added++;
        }

        System.out.println("[System] Registered " + added + " people. "
                + skipped + " stayed on the waitlist (full).");
        return added;
    }

    /** Serve (seat) the next person for a specific employee's queue */
    public Person serveNextFrom(String employeeName) {
        for (ReservationQueue q : queues) {
            if (q.getEmployeeName().equals(employeeName)) {
                return q.serveNext();
            }
        }
        throw new IllegalArgumentException("No queue found for employee '" + employeeName + "'.");
    }

    public List<ReservationQueue> getQueues() {
        return queues;
    }

    public int getMaxTotalCapacity() {
        return maxTotalCapacity;
    }
}

