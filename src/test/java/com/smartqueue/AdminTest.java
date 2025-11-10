package com.smartqueue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminTest {

    @Test
    void testSingletonInstance() {
        Admin admin1 = Admin.getInstance();
        Admin admin2 = Admin.getInstance();
        assertSame(admin1, admin2, "Admin should be singleton");
    }

    @Test
    void testAddQueueAndFind() {
        Admin admin = Admin.getInstance();
        Queue queue = new Queue("Q001", "Test Queue", new Time(0, 10));
        admin.addToQueueList(queue);
        assertEquals(queue, admin.findQueue("Q001"), "Queue should be found after adding");
    }
}
