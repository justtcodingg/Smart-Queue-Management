package com.smartqueue;

import java.util.*;

public class Admin {
    private static Admin instance = null;
    private String adminId;
    private List<String> userList;
    private List<Queue> queueList;

    private Admin(String adminId) {
        this.adminId = adminId;
        this.userList = new ArrayList<>();
        this.queueList = new ArrayList<>();
    }

    public static Admin getInstance() {
        if (instance == null)
            instance = new Admin("ADMIN_001");
        return instance;
    }

    public boolean addToUserList(String userId) {
        if (!userList.contains(userId)) {
            userList.add(userId);
            System.out.println("User " + userId + " registered in system");
            return true;
        }
        return false;
    }

    public boolean addToQueueList(Queue queue) {
        queueList.add(queue);
        System.out.println("Queue " + queue.getName() + " created successfully");
        return true;
    }

    public boolean removeFromQueueList(String queueId) {
        Queue toRemove = null;
        for (Queue queue : queueList) {
            if (queue.getQueueId().equals(queueId)) {
                toRemove = queue;
                break;
            }
        }
        if (toRemove != null) {
            queueList.remove(toRemove);
            System.out.println("Queue " + queueId + " deleted successfully");
            return true;
        }
        return false;
    }

    public Queue findQueue(String queueId) {
        for (Queue queue : queueList)
            if (queue.getQueueId().equals(queueId))
                return queue;
        return null;
    }

    public void viewQueues() {
        System.out.println("\n=== All Queues ===");
        if (queueList.isEmpty()) {
            System.out.println("No queues available");
        } else {
            for (Queue queue : queueList)
                System.out.println("Queue ID: " + queue.getQueueId() +
                        " | Name: " + queue.getName() +
                        " | Status: " + queue.getStatus() +
                        " | Size: " + queue.getQueueSize());
        }
    }

    public Time viewEstimatedWait(String queueId, String userId) {
        Queue queue = findQueue(queueId);
        if (queue != null)
            return queue.calculateWaitTime(userId);
        return new Time(0, 0);
    }

    public String getAdminId() { return adminId; }
    public int getTotalUsers() { return userList.size(); }
    public int getTotalQueues() { return queueList.size(); }
}
