package main;

import java.util.*;
import main.scheduler.*;
import main.scheduler.impl.*;


class TestCase {
    String name;
    Proc[] procs;
    String expected;
    TestCase(String name, Proc[] p, String expected) {
        this.name = name;
        this.procs = p;
        this.expected = expected;
    }
}

public class Main {
    
    public static void main(String[] args) {
        testFCFS();
        testSJF();
        testSRTF();
        testRR();
        
        Scheduler scheduler = new RRScheduler(new Proc[]{
            new Proc(1, 0, 3),
            new Proc(2, 0, 5),
            new Proc(3, 0, 1),
            new Proc(4, 0, 1),
            new Proc(5, 0, 4),
        }, 3);
        scheduler.schedule();
        System.out.println(Scheduler.gantt(scheduler));
    }
    
    private static boolean ganttTest(String name, Scheduler scheduler, String expected) {
        boolean pass = false;
        System.out.println("--- " + name + " ---");
        String actual = Scheduler.gantt(scheduler);
        if (!expected.equals(actual)) {
            System.out.println("FAIL");
            System.out.println("Actual:\n" + actual);
            System.out.println("Expected:\n" + expected);
        } else {
            System.out.println("PASS");
            pass = true;
        }
        System.out.println("---------");
        return pass;
    }
    
    private static void testFCFS() {
        System.out.println("===== Testing FCFS Scheduler =====");
        
        boolean allPass = false;

        if (ganttTest(
            "FCFS: General", 
            new FCFSScheduler(new Proc[]{
                new Proc(1, 0, 14),
                new Proc(2, 4, 16),
                new Proc(3, 1, 7),
                new Proc(4, 7, 7),
                new Proc(5, 5, 15)
            }),
             "pid:1, 0-14\n" + 
            "pid:3, 14-21\n" + 
            "pid:2, 21-37\n" + 
            "pid:5, 37-52\n" + 
            "pid:4, 52-59\n"
        )) allPass = true;

        if (ganttTest(
            "FCFS: Same Arrival Time", 
            new FCFSScheduler(new Proc[]{
                new Proc(1, 0, 3),
                new Proc(2, 3, 4),
                new Proc(3, 3, 2)
            }),
            "pid:1, 0-3\n" +
            "pid:2, 3-7\n" +
            "pid:3, 7-9\n"
        )) allPass = true;

        if (ganttTest(
            "FCFS: Front Idle", 
            new FCFSScheduler(new Proc[]{
                new Proc(1, 5, 3)  // 0~4 idle
            }),
            "pid:-1, 0-5\n" +
            "pid:1, 5-8\n"
        )) allPass = true;

        if (ganttTest(
            "FCFS: Middle Idle", 
            new FCFSScheduler(new Proc[]{
                new Proc(1, 0, 3),
                new Proc(2, 10, 2)  // 3~9 idle
            }),
            "pid:1, 0-3\n" +
            "pid:-1, 3-10\n" +
            "pid:2, 10-12\n"
        )) allPass = true;

        if (ganttTest(
            "FCFS: Single Process Late Arrival", 
            new FCFSScheduler(new Proc[]{
                new Proc(7, 8, 4)
            }),
            "pid:-1, 0-8\n" +
            "pid:7, 8-12\n"
        )) allPass = true;

        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }

    private static void testSJF() {
        System.out.println("===== Testing SJF Scheduler =====");
        
        boolean allPass = false;

        if (ganttTest(
            "SJF: General", 
            new SJFScheduler(new Proc[]{
                new Proc(1, 0, 14),
                new Proc(2, 4, 16),
                new Proc(3, 1, 7),
                new Proc(4, 7, 7),
                new Proc(5, 5, 15)
            }),
            "pid:1, 0-14\n" +
            "pid:3, 14-21\n" +
            "pid:4, 21-28\n" +
            "pid:5, 28-43\n" +
            "pid:2, 43-59\n"
        )) allPass = true;

        if (ganttTest(
            "SJF: Same Arrival Time", 
            new SJFScheduler(new Proc[]{
                new Proc(1, 0, 3),
                new Proc(2, 3, 4),
                new Proc(3, 3, 2)
            }),
            "pid:1, 0-3\n" +
            "pid:3, 3-5\n" +
            "pid:2, 5-9\n"
        )) allPass = true;

        if (ganttTest(
            "SJF: Front Idle", 
            new SJFScheduler(new Proc[]{
                new Proc(1, 5, 3)
            }),
            "pid:-1, 0-5\n" +
            "pid:1, 5-8\n"
        )) allPass = true;

        if (ganttTest(
            "SJF: Middle Idle", 
            new SJFScheduler(new Proc[]{
                new Proc(1, 0, 3),
                new Proc(2, 10, 2)
            }),
            "pid:1, 0-3\n" +
            "pid:-1, 3-10\n" +
            "pid:2, 10-12\n"
        )) allPass = true;

        if (ganttTest(
            "SJF: Single Process Late Arrival", 
            new SJFScheduler(new Proc[]{
                new Proc(7, 8, 4)
            }),
            "pid:-1, 0-8\n" +
            "pid:7, 8-12\n"
        )) allPass = true;

        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }

    private static void testSRTF() {
        System.out.println("===== Testing SRTF Scheduler =====");
        
        boolean allPass = false;

        if (ganttTest(
            "SRTF: General", 
            new SRTFScheduler(new Proc[]{
                new Proc(1, 0, 14),
                new Proc(2, 4, 16),
                new Proc(3, 1, 7),
                new Proc(4, 7, 7),
                new Proc(5, 5, 15)
            }),
            "pid:1, 0-1\n" +
            "pid:3, 1-8\n" +
            "pid:4, 8-15\n" +
            "pid:1, 15-28\n" +
            "pid:5, 28-43\n" +
            "pid:2, 43-59\n"
        )) allPass = true;

        if (ganttTest(
            "SRTF: All Arrival Same Time", 
            new SRTFScheduler(new Proc[]{
                new Proc(1, 0, 6),
                new Proc(2, 0, 2),
                new Proc(3, 0, 4)
            }),
            "pid:2, 0-2\n" +
            "pid:3, 2-6\n" +
            "pid:1, 6-12\n"
        )) allPass = true;

        if (ganttTest(
            "SRTF: Repeated Preemption", 
            new SRTFScheduler(new Proc[]{
                new Proc(1, 0, 20),
                new Proc(2, 5, 2),
                new Proc(3, 7, 1)
            }),
            "pid:1, 0-5\n" +
            "pid:2, 5-7\n" +
            "pid:3, 7-8\n" +
            "pid:1, 8-23\n"
        )) allPass = true;

        if (ganttTest(
            "SRTF: Front Idle", 
            new SRTFScheduler(new Proc[]{
                new Proc(1, 3, 4),
                new Proc(2, 8, 2)
            }),
            "pid:-1, 0-3\n" +
            "pid:1, 3-7\n" +
            "pid:-1, 7-8\n" +
            "pid:2, 8-10\n"
        )) allPass = true;

        if (ganttTest(
            "SRTF: High-Frequency Preemption", 
            new SRTFScheduler(new Proc[]{
                new Proc(1, 0, 10),
                new Proc(2, 1, 9),
                new Proc(3, 2, 8),
                new Proc(4, 3, 7),
                new Proc(5, 4, 6)
            }),
            "pid:1, 0-10\n" +
            "pid:5, 10-16\n" +
            "pid:4, 16-23\n" +
            "pid:3, 23-31\n" +
            "pid:2, 31-40\n"
        )) allPass = true;

        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }

    private static void testRR() {
        System.out.println("===== Testing RR Scheduler =====");
        
        boolean allPass = false;

        if (ganttTest(
            "RR: General", 
            new RRScheduler(new Proc[]{
                new Proc(1, 0, 3),
                new Proc(2, 0, 5),
                new Proc(3, 0, 1),
                new Proc(4, 0, 1),
                new Proc(5, 0, 4),
            }, 3), 
            "pid:1, 0-3\n" + 
            "pid:2, 3-6\n" + 
            "pid:3, 6-7\n" + 
            "pid:4, 7-8\n" + 
            "pid:5, 8-11\n" + 
            "pid:2, 11-13\n" + 
            "pid:5, 13-14\n"
        )) allPass = true;

        if (ganttTest(
            "RR: All Arrival Same Time", 
            new RRScheduler(new Proc[]{
                new Proc(1, 0, 5),
                new Proc(2, 0, 3),
                new Proc(3, 0, 6)
            }, 2), 
            "pid:1, 0-2\n" +
            "pid:2, 2-4\n" +
            "pid:3, 4-6\n" +
            "pid:1, 6-8\n" +
            "pid:3, 8-10\n" +
            "pid:1, 10-11\n" + 
            "pid:3, 11-12\n"
        )) allPass = true;

        if (ganttTest(
            "RR: Front Idle", 
            new RRScheduler(new Proc[]{
                new Proc(1, 5, 4),
                new Proc(2, 7, 3)
            }, 2), 
            "pid:-1, 0-5\n" +
            "pid:1, 5-7\n" +
            "pid:2, 7-9\n" +
            "pid:1, 9-11\n" +
            "pid:2, 11-12\n" 
        )) allPass = true;

        if (ganttTest(
            "RR: Late Arrivals Interleave", 
            new RRScheduler(new Proc[]{
                new Proc(1, 0, 5),
                new Proc(2, 3, 4),
                new Proc(3, 4, 6)
            }, 2), 
            "pid:1, 0-2\n" +
            "pid:1, 2-3\n" + 
            "pid:2, 3-5\n" +
            "pid:3, 5-7\n" +
            "pid:1, 7-8\n" +
            "pid:2, 8-10\n" +
            "pid:3, 10-12\n" +
            "pid:1, 12-13\n" + 
            "pid:3, 13-15\n" + 
            "pid:2, 15-16\n"
        )) allPass = true;

        if (ganttTest(
            "RR: Short Job Among Long Jobs", 
            new RRScheduler(new Proc[]{
                new Proc(1, 0, 10),
                new Proc(2, 0, 1),
                new Proc(3, 0, 10)
            }, 2), 
            "pid:1, 0-2\n" +
            "pid:2, 2-3\n" + 
            "pid:3, 3-5\n" +
            "pid:1, 5-7\n" +
            "pid:3, 7-9\n" +
            "pid:1, 9-11\n" +
            "pid:3, 11-13\n" +
            "pid:1, 13-15\n" +
            "pid:3, 15-17\n" +
            "pid:1, 17-19\n" + 
            "pid:3, 19-21\n" 
        )) allPass = true;

        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }
}











