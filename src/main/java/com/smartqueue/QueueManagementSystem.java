package com.smartqueue;

public class QueueManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== Queue Management System ===\n");

        Admin admin = Admin.getInstance();

        ServiceProvider provider1 = new ServiceProvider(
                "SP001", "john_provider", "john@provider.com",
                "John's Services", "Banking"
        );
        provider1.login("SP001");

        Customer customer1 = new Customer("C001", "alice_customer", "alice@email.com", "Alice Smith");
        Customer customer2 = new Customer("C002", "bob_customer", "bob@email.com", "Bob Johnson");
        Customer customer3 = new Customer("C003", "charlie_customer", "charlie@email.com", "Charlie Brown");

        customer1.login("C001");
        customer2.login("C002");
        customer3.login("C003");

        System.out.println("\n--- Service Provider Creates Queues ---");
        Queue bankQueue = provider1.createQueue("Bank Counter 1", new Time(0, 15));
        Queue loanQueue = provider1.createQueue("Loan Applications", new Time(0, 30));

        admin.viewQueues();

        System.out.println("\n--- Customers Join Queues ---");
        customer1.joinQueue(bankQueue.getQueueId());
        customer2.joinQueue(bankQueue.getQueueId());
        customer3.joinQueue(bankQueue.getQueueId());

        bankQueue.displayQueue();

        System.out.println("\n--- Customer Checks Wait Time ---");
        Time waitTime = customer2.viewEstimatedWaitTime(bankQueue.getQueueId());
        System.out.println("Customer " + customer2.getUsername() +
                " estimated wait time: " + waitTime);

        System.out.println("\n--- Service Provider Serves Customers ---");
        provider1.serveNextInQueue(bankQueue.getQueueId());
        provider1.serveNextInQueue(bankQueue.getQueueId());

        bankQueue.displayQueue();

        System.out.println("\n--- Customer Leaves Queue ---");
        customer3.leaveQueue(bankQueue.getQueueId());

        bankQueue.displayQueue();

        System.out.println("\n--- Service Provider Closes Queue ---");
        provider1.closeQueue(loanQueue.getQueueId());

        admin.viewQueues();

        System.out.println("\n--- System Statistics ---");
        System.out.println("Total Users: " + admin.getTotalUsers());
        System.out.println("Total Active Queues: " + admin.getTotalQueues());
    }
}
