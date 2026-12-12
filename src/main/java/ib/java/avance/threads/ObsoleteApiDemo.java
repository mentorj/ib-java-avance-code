package ib.java.avance.threads;

public class ObsoleteApiDemo {
    static void main() {
        Thread t1 = Thread.ofVirtual()
                .unstarted(() -> System.out.println("hello"));
        t1.setPriority(Thread.MAX_PRIORITY);
        //t1.setDaemon(false);

        System.out.println("Thread isDaemon ="+ t1.isDaemon() + "\npriority ="+ t1.getPriority());
    }
}
