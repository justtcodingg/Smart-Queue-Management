package com.smartqueue;

public class ServiceProvider extends User {
    private String providerName;
    private String serviceType;

    public ServiceProvider(String userId, String username, String email,
                           String providerName, String serviceType) {
        super(userId, username, email);
        this.providerName = providerName;
        this.serviceType = serviceType;
        admin.addToUserList(userId);
    }

    @Override
    public boolean login(String userId) {
        if (this.userId.equals(userId)) {
            System.out.println("Service Provider " + username + " logged in successfully");
            return true;
        }
        return false;
    }

    public Queue createQueue(String name, Time averageWait) {
        String queueId = "Q_" + userId + "_" + System.currentTimeMillis();
        Queue queue = new Queue(queueId, name, averageWait);
        admin.addToQueueList(queue);
        return queue;
    }

    public boolean closeQueue(String queueId) {
        return admin.removeFromQueueList(queueId);
    }

    public void serveNextInQueue(String queueId) {
        Queue queue = admin.findQueue(queueId);
        if (queue != null)
            queue.serveNext();
        else
            System.out.println("Queue not found");
    }

    public String getProviderName() { return providerName; }
    public String getServiceType() { return serviceType; }
}
