public class all_the_methods extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running");

        System.out.println("Current Thread: "
                + Thread.currentThread().getName());

        System.out.println("Thread ID: "
                + Thread.currentThread().getId());

        System.out.println("Priority: "
                + Thread.currentThread().getPriority());

        System.out.println("Is Daemon: "
                + Thread.currentThread().isDaemon());

        try {
            System.out.println("Sleeping for 2 seconds...");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }

        Thread.yield();

        System.out.println("Run method completed");
    }

    public static void main(String[] args) {

        all_the_methods t1 = new all_the_methods();

        // setName()
        t1.setName("Worker-1");

        // setPriority()
        t1.setPriority(Thread.MAX_PRIORITY);

        // getName()
        System.out.println("Thread Name: " + t1.getName());

        // getPriority()
        System.out.println("Priority: " + t1.getPriority());

        // getState()
        System.out.println("State before start: "
                + t1.getState());

        // start()
        t1.start();

        // isAlive()
        System.out.println("Is Alive: "
                + t1.isAlive());

        try {
            // join()
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // getState()
        System.out.println("State after completion: "
                + t1.getState());

        // currentThread()
        System.out.println("Main Thread: "
                + Thread.currentThread().getName());

        // interrupted()
        System.out.println("Interrupted Status: "
                + Thread.interrupted());
    }
} 
