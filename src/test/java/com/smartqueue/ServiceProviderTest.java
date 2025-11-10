package com.smartqueue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServiceProviderTest {

    @Test
    void testCreateAndCloseQueue() {
        ServiceProvider sp = new ServiceProvider("SP100", "sp_test", "sp@test.com", "Provider", "Salon");
        Queue queue = sp.createQueue("Haircut", new Time(0, 20));
        assertNotNull(queue);
        assertTrue(sp.closeQueue(queue.getQueueId()));
    }

    @Test
    void testLogin() {
        ServiceProvider sp = new ServiceProvider("SP200", "service_pro", "pro@xyz.com", "XYZ", "Clinic");
        assertTrue(sp.login("SP200"));
        assertFalse(sp.login("SP999"));
    }
}
