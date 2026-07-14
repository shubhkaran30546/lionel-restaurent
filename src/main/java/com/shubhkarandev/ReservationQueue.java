package com.shubhkarandev;
import java.util.*;

public class ReservationQueue {

    private final String employeeName;
    private final int maxCapacity;

    private final Queue<Person> waitingList = new LinkedList<>();
    private final List<Person> orderTable = new ArrayList<>();

    public ReservationQueue(String employeeName, int maxCapacity) {
        this.employeeName = employeeName;
        this.maxCapacity = maxCapacity;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    /** How many people are currently waiting in THIS queue. */
    public int size() {
        return waitingList.size();
    }

    public boolean isFull() {
        return waitingList.size() >= maxCapacity;
    }

    public List<Person> getorderTable() {
        return orderTable;
    }

    /** Add a person to the back of the line. */
    public void addCustomer(Person person) {
        if (isFull()) {
            System.out.println("Waitlist is full");
        }
        waitingList.offer(person);
    }

    /**
     * Remove and return the person at the front of the line, and move them into orderTable.
     * Returns null if nobody is waiting (poll() already does this for us).
     */
    public Person serveNext() {
        Person nextPerson = waitingList.poll(); // poll() removes from the FRONT -> FIFO
        if (nextPerson != null) {
            orderTable.add(nextPerson);
        }
        return nextPerson;
    }
}
