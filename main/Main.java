package main;

import java.util.*;
import main.impl.*;

public class Main {
    static class TestCase {
        String name;
        Process[] procs;
        String expected;
        TestCase(String name, Process[] p, String expected) {
            this.name = name;
            this.procs = p;
            this.expected = expected;
        }
    }

    public static void main(String[] args) {
        // testFCFS();
        // testSJF();
        testSRTF();
    }

    private static void testFCFS() {
        // ====== Test Cases with Expected Gantt ======
        List<TestCase> tests = Arrays.asList(
            new TestCase(
                "FCFS Case",
                new Process[]{
                    new Process(1, 0, 14),
                    new Process(2, 4, 16),
                    new Process(3, 1, 7),
                    new Process(4, 7, 7),
                    new Process(5, 5, 15)
                },
                // 这里填你期望的输出
                "pid:1, 0-14\n" + 
                "pid:3, 14-21\n" + 
                "pid:2, 21-37\n" + 
                "pid:5, 37-52\n" + 
                "pid:4, 52-59\n"
            ),

            new TestCase(
                "Same Arrival Time",
                new Process[]{
                    new Process(1, 0, 3),
                    new Process(2, 3, 4),
                    new Process(3, 3, 2)  // 同时到达
                },
                "pid:1, 0-3\n" +
                "pid:2, 3-7\n" +
                "pid:3, 7-9\n"
            ),

            new TestCase(
                "Front Idle",
                new Process[]{
                    new Process(1, 5, 3)  // 0~4 idle
                },
                // idle 用 pid:-1
                "pid:-1, 0-5\n" +
                "pid:1, 5-8\n"
            ),

            new TestCase(
                "Middle Idle",
                new Process[]{
                    new Process(1, 0, 3),
                    new Process(2, 10, 2)  // 3~9 idle
                },
                "pid:1, 0-3\n" +
                "pid:-1, 3-10\n" +
                "pid:2, 10-12\n"
            ),

            new TestCase(
                "Single Process Late Arrival",
                new Process[]{
                    new Process(7, 8, 4)
                },
                "pid:-1, 0-8\n" +
                "pid:7, 8-12\n"
            )
        );

        // ====== Run All Tests ======
        boolean allPass = true;
        for (TestCase tc : tests) {
            System.out.println("========== " + tc.name + " ==========");

            Scheduler scheduler = new FCFSScheduler(tc.procs);
            scheduler.schedule();
            String actual = Scheduler.gantt(scheduler);
            System.out.println("Actual:\n" + actual);
            System.out.println("Expected:\n" + tc.expected);

            // assert
            if (!actual.equals(tc.expected)) {
                System.out.println("FAIL");
                allPass = false;
            }
            else System.out.println("PASS");
        }
        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }

    private static void testSJF() {
        List<TestCase> tests = Arrays.asList(
            new TestCase(
                "SJF Case",
                new Process[]{
                    new Process(1, 0, 14),
                    new Process(2, 4, 16),
                    new Process(3, 1, 7),
                    new Process(4, 7, 7),
                    new Process(5, 5, 15)
                },
                "pid:1, 0-14\n" +
                "pid:3, 14-21\n" +
                "pid:4, 21-28\n" +
                "pid:5, 28-43\n" +
                "pid:2, 43-59\n"
            ),
    
            new TestCase(
                "Same Arrival Time",
                new Process[]{
                    new Process(1, 0, 3),
                    new Process(2, 3, 4),
                    new Process(3, 3, 2)
                },
                "pid:1, 0-3\n" +
                "pid:3, 3-5\n" +
                "pid:2, 5-9\n"
            ),
    
            new TestCase(
                "Front Idle",
                new Process[]{
                    new Process(1, 5, 3)
                },
                "pid:-1, 0-5\n" +
                "pid:1, 5-8\n"
            ),
    
            new TestCase(
                "Middle Idle",
                new Process[]{
                    new Process(1, 0, 3),
                    new Process(2, 10, 2)
                },
                "pid:1, 0-3\n" +
                "pid:-1, 3-10\n" +
                "pid:2, 10-12\n"
            ),
    
            new TestCase(
                "Single Process Late Arrival",
                new Process[]{
                    new Process(7, 8, 4)
                },
                "pid:-1, 0-8\n" +
                "pid:7, 8-12\n"
            )
        );
    
        boolean allPass = true;
    
        for (TestCase tc : tests) {
            System.out.println("========== " + tc.name + " ==========");
    
            Scheduler scheduler = new SJFScheduler(tc.procs);
            scheduler.schedule();
            String actual = Scheduler.gantt(scheduler);
    
            System.out.println("Actual:\n" + actual);
            System.out.println("Expected:\n" + tc.expected);
    
            if (!actual.equals(tc.expected)) {
                System.out.println("FAIL");
                allPass = false;
            } else {
                System.out.println("PASS");
            }
        }
    
        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }

    private static void testSRTF() {
        // ====== Test Cases with Expected Gantt ======
        List<TestCase> tests = Arrays.asList(
            // ========== Case 1: 你自己写的例子 ==========
            new TestCase(
                "SRTF Case",
                new Process[]{
                    new Process(1, 0, 14),
                    new Process(2, 4, 16),
                    new Process(3, 1, 7),
                    new Process(4, 7, 7),
                    new Process(5, 5, 15),
                },
                "pid:1, 0-1\n" +
                "pid:3, 1-8\n" +
                "pid:4, 8-15\n" +
                "pid:1, 15-28\n" +
                "pid:5, 28-43\n" +
                "pid:2, 43-59\n"
            ),
    
            // ========== Edge Case 1: 所有进程同时间到达 ==========
            new TestCase(
                "All Arrival Same Time",
                new Process[]{
                    new Process(1, 0, 6),
                    new Process(2, 0, 2),
                    new Process(3, 0, 4)
                },
                // SRTF becomes SJF
                "pid:2, 0-2\n" +
                "pid:3, 2-6\n" +
                "pid:1, 6-12\n"
            ),
    
            // ========== Edge Case 2: 持续被后来更短的抢占 ==========
            new TestCase(
                "Repeated Preemption",
                new Process[]{
                    new Process(1, 0, 20),
                    new Process(2, 5, 2),
                    new Process(3, 7, 1)
                },
                "pid:1, 0-5\n" +
                "pid:2, 5-7\n" +
                "pid:3, 7-8\n" +
                "pid:1, 8-23\n"
            ),
    
            // ========== Edge Case 3: 前面 idle ==========
            new TestCase(
                "Front Idle",
                new Process[]{
                    new Process(1, 3, 4),
                    new Process(2, 8, 2)
                },
                "pid:-1, 0-3\n" +
                "pid:1, 3-7\n" +
                "pid:-1, 7-8\n" +
                "pid:2, 8-10\n"
            ),
    
            // ========== Edge Case 4: 高频抢占，恶心级 ==========
            new TestCase(
                "High-Frequency Preemption",
                new Process[]{
                    new Process(1, 0, 10),
                    new Process(2, 1, 9),
                    new Process(3, 2, 8),
                    new Process(4, 3, 7),
                    new Process(5, 4, 6)
                },
                "pid:1, 0-10\n" +
                "pid:5, 10-16\n" +
                "pid:4, 16-23\n" +
                "pid:3, 23-31\n" +
                "pid:2, 31-40\n"
            )
        );
    
        // ====== Run All Tests ======
        boolean allPass = true;
        for (TestCase tc : tests) {
            System.out.println("========== " + tc.name + " ==========");
    
            Scheduler scheduler = new SRTFScheduler(tc.procs);
            scheduler.schedule();
            String actual = Scheduler.gantt(scheduler);
            System.out.println("Actual:\n" + actual);
            System.out.println("Expected:\n" + tc.expected);
    
            // assert
            if (!actual.equals(tc.expected)) {
                System.out.println("FAIL");
                allPass = false;
            } else {
                System.out.println("PASS");
            }
        }
    
        if (allPass) System.out.println("========== ALL PASS ==========");
        else System.out.println("========== SOME FAIL ==========");
    }
}











