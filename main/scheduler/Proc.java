package main.scheduler;

public class Proc {
    public int pid;
    public int arriveTime;
    public int burstTime;
    public int remainTime;
    public Proc(int pid, int arriveTime, int burstTime) {
        this.pid = pid;
        this.arriveTime = arriveTime;
        this.burstTime = burstTime;
        this.remainTime = burstTime;
    }
    public String toString(){
        return String.valueOf(pid);
    }
}