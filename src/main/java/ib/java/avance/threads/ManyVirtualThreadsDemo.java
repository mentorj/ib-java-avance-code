package ib.java.avance.threads;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadFactory;

public class ManyVirtualThreadsDemo {
    private final static int MAX_THREADS=100000;
    static void main() throws InterruptedException {
        final Set<String> carrierThreads = new HashSet<>();
        Runnable r =  ()->{
            try {
                Thread.sleep(25);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            String threadString =  Thread.currentThread().toString();
            System.out.println("Working hard :"+ threadString);
            String carrierName = threadString.substring(threadString.indexOf("@")+1);
            System.out.println("Carrier Thread ="+  carrierName);
            carrierThreads.add(carrierName);
        };
        ThreadFactory factory = Thread.ofVirtual()
                .factory();
        for(int i=0;i<MAX_THREADS;i++){
            Thread t = factory.newThread(r);
            t.setName("VThread-"+i);
            t.start();
        }
        Thread.currentThread().join(2000);
        System.out.println("Number of carrierThreads used = "+ carrierThreads.size() + "\nNumber of cores ="+  Runtime.getRuntime().availableProcessors());
    }
}
