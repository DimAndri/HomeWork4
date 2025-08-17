import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RealisationLiveLock {
    public static void main(String[] args) throws InterruptedException{
        Lock lock1 = new ReentrantLock();
        Lock lock2 = new ReentrantLock();

// здесь можно прописать любой код, который должен срабатывать, когда один из потоков сможет захватить обе блокировки

        Runnable task = () ->{
            boolean locked1 = false;
            boolean locked2 = false;
            int sec = 0;
            System.out.println("Создается поток " + Thread.currentThread().getName());
            try {
                while (!locked1 || !locked2) {
                    locked1 = lock1.tryLock(1, TimeUnit.MILLISECONDS);
                    Thread.currentThread().sleep(1000);
                    sec = sec + 1;
                    System.out.println("Захват блокировки lock1 потоком " + Thread.currentThread().getName() + ": " + locked1);
                    System.out.println("Количество итераций " + sec);
                    locked2 = lock2.tryLock(1, TimeUnit.MILLISECONDS);
                    Thread.currentThread().sleep(1000);
                    sec = sec + 1;
                    System.out.println("Захват блокировки lock2 потоком " + Thread.currentThread().getName() + ": " + locked2);
                    System.out.println("Количество итераций " + sec);
                }
                lock1.unlock();
                lock2.unlock();
            }
            catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };

        Thread thr1 = new Thread(task);
        Thread thr2 = new Thread(task);
        thr1.start();
        thr2.start();
    }
}
