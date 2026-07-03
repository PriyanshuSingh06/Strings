import java.lang.*;
class Thread_1 implements Runnable{
    @Override
    public void run(){
        System.out.println("Runnable thread is running");
    }
} 
class Thread_2 extends Thread_1{
    @Override
    public void run(){
        System.out.println("Thread class thread is running");
    }
}
public class Threads {
    public static void main(String[] args) {
        Thread_1 t1 = new Thread_1();
        Thread_2 t2 = new Thread_2();
        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);
        thread1.start();
        thread2.start();
        thread1.setName("Runnable Thread");
        System.out.println(Thread.currentThread().getName() + " is the main thread");
        

    }
}
