package com.smartqueue;

public class QueueEntry {
    private String entryId;
    private int positionInQueue;
    private String userId;
    private String status;

    public QueueEntry(String entryId, int positionInQueue, String userId) {
        this.entryId = entryId;
        this.positionInQueue = positionInQueue;
        this.userId = userId;
        this.status = "Waiting";
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    public Time calculateEstimatedTime(Time averageWait, int currentPosition) {
        int waitingPosition = positionInQueue - currentPosition;
        if (waitingPosition <= 0) return new Time(0, 0);
        int totalMinutes = averageWait.toMinutes() * waitingPosition;
        return Time.fromMinutes(totalMinutes);
    }

    public String getEntryId() { return entryId; }
    public int getPositionInQueue() { return positionInQueue; }
    public String getUserId() { return userId; }
    public String getStatus() { return status; }
    public void setPositionInQueue(int position) { this.positionInQueue = position; }
}
