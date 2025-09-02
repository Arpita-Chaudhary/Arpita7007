// [20] Write a program to declare a volatile variable and explain its use in multithreading:

public class VolatileEg {
    
    // Volatile variable
    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        
        // Thread that keeps running while 'running' is true
        Thread worker = new Thread(() -> {
            System.out.println("Worker thread started...");
            while (running) {
                // Simulate work
            }
            System.out.println("Worker thread stopped.");
        });

        worker.start(); // Start the worker thread

        // Main thread sleeps for 2 seconds
        Thread.sleep(2000);

        // Change 'running' to false to stop the worker thread
        System.out.println("Main thread changing 'running' to false.");
        running = false;

        // Wait for the worker to finish
        worker.join();
        System.out.println("Main thread finished.");
    }
}
