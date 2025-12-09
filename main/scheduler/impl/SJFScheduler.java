package main.scheduler.impl;

import java.util.*;
import main.scheduler.*;

public class SJFScheduler implements Scheduler {
    private List<Proc> scheduleSeq=new ArrayList<>();
    private Queue<Proc> processQueue=new ArrayDeque<>();
    private Queue<Proc> readyQueue=new PriorityQueue<>((p1, p2) -> p1.burstTime == p2.burstTime ? p1.pid - p2.pid : p1.burstTime - p2.burstTime);
    private int t;
    private Proc workingProcess = null;
    private void working() {
        if (workingProcess == null || workingProcess.remainTime == 0) {
            workingProcess = readyQueue.poll();
        }
        if (workingProcess == null) return;
        workingProcess.remainTime --;
    }
    private boolean hasNext() {
        return !(workingProcess == null && processQueue.isEmpty() && readyQueue.isEmpty());
    }

    public SJFScheduler(Proc[] processArr) {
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
