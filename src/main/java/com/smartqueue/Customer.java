package com.smartqueue;

public class Customer extends User {
    private String customerName;

    public Customer(String userId, String username, String email, String customerName) {
        super(userId, username, email);
        this.customerName = customerName;
        admin.addToUserList(userId);
    }

    @Override
    public boolean login(String userId) {
        if (this.userId.equals(userId)) {
            System.out.println("Customer " + username + " logged in successfully");
            return true;
        }
        return false;
    }

    public boolean joinQueue(String queueId) {
        Queue queue = admin.findQueue(queueId);
        if (queue != null)
            return queue.addCustomer(this);
        System.out.println("Queue not found");
        return false;
    }

    public boolean leaveQueue(String queueId) {
        Queue queue = admin.findQueue(queueId);
        if (queue != null)
            return queue.removeCustomer(this);
        return false;
    }

    public Time viewEstimatedWaitTime(String queueId) {
        return admin.viewEstimatedWait(queueId, userId);
    }

    public String getCustomerName() { return customerName; }
}
