package main.scheduler;

import java.util.List;

public interface Scheduler {
    List<Proc> schedule();
    
    static String gantt(Scheduler scheduler) {
        List<Proc> scheduleSeq = scheduler.schedule();
        StringBuilder sb = new StringBuilder();
        int start = 0;
        int currentPid = (scheduleSeq.get(0) == null ? -1 : scheduleSeq.get(0).pid);
        for (int t = 1; t <= scheduleSeq.size(); t++) {
            int pid = (t < scheduleSeq.size() && scheduleSeq.get(t) != null) ? scheduleSeq.get(t).pid : -1;
            if (pid != currentPid) {
                sb.append(String.format("pid:%d, %d-%d\n", currentPid, start, t));
                start = t;
                currentPid = pid;
            }
        }
        return sb.toString();
    }

    static String timeSeq(Scheduler scheduler) {
        List<Proc> scheduleSeq = scheduler.schedule();
        StringBuilder sb = new StringBuilder();
        for (int t = 0; t < scheduleSeq.size(); t++) {
            sb.append(String.format("t=%d, pid:%d\n", t, scheduleSeq.get(t) == null ? -1 : scheduleSeq.get(t).pid));
        }
        return sb.toString();
    }
}