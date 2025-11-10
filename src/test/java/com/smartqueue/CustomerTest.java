package com.smartqueue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void testCustomerLogin() {
        Customer c = new Customer("C101", "user1", "email@test.com", "User 1");
        assertTrue(c.login("C101"));
        assertFalse(c.login("C999"));
    }

    @Test
    void testJoinAndLeaveQueue() {
        Admin admin = Admin.getInstance();
        ServiceProvider sp = new ServiceProvider("SP001", "prov", "prov@test.com", "Prov Name", "Banking");
        Queue queue = sp.createQueue("Main Queue", new Time(0, 5));

        Customer c = new Customer("C202", "test", "test@a.com", "Test User");
        assertTrue(c.joinQueue(queue.getQueueId()));
        assertTrue(c.leaveQueue(queue.getQueueId()));
    }
}
