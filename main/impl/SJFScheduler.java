package main.impl;

import java.util.*;
import main.Scheduler;
import main.Process;

public class SJFScheduler implements Scheduler {
    private List<Process> scheduleSeq=new ArrayList<>();
    private Queue<Process> processQueue=new ArrayDeque<>();
    private Queue<Process> readyQueue=new PriorityQueue<>((p1, p2) -> p1.burstTime == p2.burstTime ? p1.pid - p2.pid : p1.burstTime - p2.burstTime);
    private int t;
    private Process workingProcess = null;
    private void working() {
        if (workingProcess == null || workingProcess.remainTime == 0) {
            workingProcess = readyQueue.poll();
        }
        if (workingProcess == null) return;
        workingProcess.remainTime --;
    }
    private boolean hasNext() {
        if (workingProcess == null && processQueue.isEmpty() && readyQueue.isEmpty()) return false;
        while (!processQueue.isEmpty() && t == processQueue.peek().arriveTime) {
            readyQueue.offer(processQueue.poll());
        }
        t ++;
        return true;
    }

    public SJFScheduler(Process[] processes) {
        Arrays.sort(processes, (p1, p2) -> p1.arriveTime == p2.arriveTime ? p1.pid - p2.pid : p1.arriveTime - p2.arriveTime);
        for (Process p : processes) {
            processQueue.offer(p);
        }
    }
    
    @Override
    public List<Process> schedule(){
        if (!scheduleSeq.isEmpty()) return scheduleSeq;
        while (hasNext()){
            working();
            scheduleSeq.add(workingProcess);
        }
        return scheduleSeq;
    }
}
