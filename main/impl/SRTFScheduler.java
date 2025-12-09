package main.impl;

import java.util.*;
import main.Scheduler;
import main.Process;

public class SRTFScheduler implements Scheduler {
    private List<Process> scheduleSeq=new ArrayList<>();
    private Queue<Process> processQueue=new ArrayDeque<>();
    private Queue<Process> readyQueue=new PriorityQueue<>((p1, p2) -> p1.remainTime == p2.remainTime ? p1.pid - p2.pid : p1.remainTime - p2.remainTime);
    private int t;
    private Process workingProcess = null;
    private void working() {
        if (workingProcess == null || workingProcess.remainTime == 0) {
            workingProcess = readyQueue.poll();
        }
        if (workingProcess == null) return;
        if (!readyQueue.isEmpty() && workingProcess.remainTime > readyQueue.peek().remainTime) { // Preemptive
            System.out.println("t="+t+", process "+workingProcess.pid+" preempted by process "+readyQueue.peek().pid);
            readyQueue.offer(workingProcess);
            workingProcess = readyQueue.poll();
        }
        workingProcess.remainTime --;
    }
    private boolean hasNext() {
        return !(workingProcess == null && processQueue.isEmpty() && readyQueue.isEmpty());
    }

    public SRTFScheduler(Process[] processes) {
        Arrays.sort(processes, (p1, p2) -> p1.arriveTime == p2.arriveTime ? p1.pid - p2.pid : p1.arriveTime - p2.arriveTime);
        for (Process p : processes) {
            processQueue.offer(p);
        }
    }
    
    @Override
    public List<Process> schedule(){
        if (!scheduleSeq.isEmpty()) return scheduleSeq;
        while (hasNext()){
            while (!processQueue.isEmpty() && t == processQueue.peek().arriveTime) {
                readyQueue.offer(processQueue.poll());
            }
            working();
            scheduleSeq.add(workingProcess);
            t++;
        }
        return scheduleSeq;
    }
}
