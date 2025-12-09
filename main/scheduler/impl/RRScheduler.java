package main.scheduler.impl;

import java.util.*;
import main.scheduler.*;

public class RRScheduler implements Scheduler {
    private int timeSlice;
    private List<Proc> scheduleSeq=new ArrayList<>();
    private Queue<Proc> processQueue=new ArrayDeque<>();
    private Queue<Proc> readyQueue=new ArrayDeque<>();
    private int t;
    private Proc workingProcess = null;
    private int workingTime = 0;
    private void working() {
        if (workingProcess == null || workingProcess.remainTime == 0) {
            workingTime = 0;
            workingProcess = readyQueue.poll();
        }
        if (workingProcess == null) return;
        if (workingTime == timeSlice) { // Time slice over, switch process
            readyQueue.offer(workingProcess);
            workingProcess = readyQueue.poll();
            workingTime = 0;
        }
        workingProcess.remainTime --;
        workingTime ++;
    }
    private boolean hasNext() {
        return !(workingProcess == null && processQueue.isEmpty() && readyQueue.isEmpty());
    }

    public RRScheduler(Proc[] processArr, int timeSlice) {
        this.timeSlice = timeSlice;
        Arrays.sort(processArr, (p1, p2) -> p1.arriveTime == p2.arriveTime ? p1.pid - p2.pid : p1.arriveTime - p2.arriveTime);
        for (Proc p : processArr) {
            processQueue.offer(p);
        }
    }
    
    @Override
    public List<Proc> schedule(){
        if (!scheduleSeq.isEmpty()) return scheduleSeq;
        while (hasNext()){
            while (!processQueue.isEmpty() && t == processQueue.peek().arriveTime) {
                readyQueue.offer(processQueue.poll());
            }
            working();
            scheduleSeq.add(workingProcess);
            t ++;
        }
        return scheduleSeq;
    }
}