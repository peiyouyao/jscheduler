package main;

public class Process {
    public int pid;
    public int arriveTime;
    public int burstTime;
    public int remainTime;
    public Process(int pid, int arriveTime, int burstTime) {
        this.pid = pid;
        this.arriveTime = arriveTime;
        this.burstTime = burstTime;
        this.remainTime = burstTime;
    }
    public String toString(){
        return String.valueOf(pid);
    }
}