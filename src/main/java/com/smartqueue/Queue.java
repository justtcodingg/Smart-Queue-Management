package com.smartqueue;

import java.util.*;

public class Queue {
    private String queueId;
    private String name;
    private String status;
    private Time averageWait;
    private List<QueueEntry> entryList;
    private int currentServed;

    public Queue(String queueId, String name, Time averageWait) {
        this.queueId = queueId;
        this.name = name;
        this.status = "Active";
        this.averageWait = averageWait;
        this.entryList = new ArrayList<>();
        this.currentServed = 0;
    }

    public boolean addCustomer(Customer customer) {
        int position = entryList.size() + 1;
        String entryId = queueId + "_" + customer.getUserId() + "_" + System.currentTimeMillis();
        QueueEntry entry = new QueueEntry(entryId, position, customer.getUserId());
        entryList.add(entry);
        System.out.println("Customer " + customer.getUsername() + " added to queue at position " + position);
        return true;
    }

    public boolean removeCustomer(Customer customer) {
        QueueEntry toRemove = null;
        for (QueueEntry entry : entryList) {
            if (entry.getUserId().equals(customer.getUserId())) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            entryList.remove(toRemove);
            reorderPositions();
            System.out.println("Customer " + customer.getUsername() + " removed from queue");
            return true;
        }
        return false;
    }

    private void reorderPositions() {
        for (int i = 0; i < entryList.size(); i++)
            entryList.get(i).setPositionInQueue(i + 1);
    }

    public Time calculateWaitTime(String userId) {
        for (QueueEntry entry : entryList)
            if (entry.getUserId().equals(userId))
                return entry.calculateEstimatedTime(averageWait, currentServed);
        return new Time(0, 0);
    }

    public void serveNext() {
        if (currentServed < entryList.size()) {
            entryList.get(currentServed).updateStatus("Being Served");
            currentServed++;
            System.out.println("Now serving position " + currentServed);
        }
    }

    public String getQueueId() { return queueId; }
    public String getName() { return name; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getCurrentServed() { return currentServed; }
    public int getQueueSize() { return entryList.size(); }

    public void displayQueue() {
        System.out.println("\n=== Queue: " + name + " ===");
        System.out.println("Queue ID: " + queueId);
        System.out.println("Status: " + status);
        System.out.println("Currently serving: " + currentServed + "/" + entryList.size());
        System.out.println("Average wait time: " + averageWait);
        System.out.println("\nEntries:");
        for (QueueEntry entry : entryList)
            System.out.println("  Position " + entry.getPositionInQueue() +
                    ": User " + entry.getUserId() + " - Status: " + entry.getStatus());
    }
}
