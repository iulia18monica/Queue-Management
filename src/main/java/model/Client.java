package model;

public class Client {
    private final int id;
    private final int arrivalTime;
    private final int serviceTime;
    private int waitingTime;
    private int remainingServiceTime;

    public Client(int id, int arrivalTime, int serviceTime) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.serviceTime = serviceTime;
        this.remainingServiceTime = serviceTime;
        this.waitingTime = 0;// Inițial se setează timpul de servire la timpul total
    }

    public int getArrivalTime() { return arrivalTime; }
    public int getServiceTime() { return serviceTime; }
    public int getWaitingTime() { return waitingTime; }
    public int getRemainingServiceTime() { return remainingServiceTime; }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public void setRemainingServiceTime(int time) {
        this.remainingServiceTime = time;
    }

    @Override
    public String toString() {
        return "(" + arrivalTime +  "t, " + remainingServiceTime + "s)";
    }
}
