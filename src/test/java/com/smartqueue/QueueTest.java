package com.smartqueue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    @Test
    void testAddCustomerIncreasesSize() {
        Queue queue = new Queue("Q123", "Demo Queue", new Time(0, 5));
        Customer c1 = new Customer("C001", "testuser", "test@email.com", "Test User");
        queue.addCustomer(c1);
        assertEquals(1, queue.getQueueSize());
    }

    @Test
    void testWaitTimeCalculation() {
        Queue queue = new Queue("Q123", "Demo Queue", new Time(0, 10));
        Customer c1 = new Customer("C001", "A", "a@email.com", "A");
        queue.addCustomer(c1);
        Time wait = queue.calculateWaitTime("C001");
        assertEquals("0h 10m", wait.toString());
    }
}
