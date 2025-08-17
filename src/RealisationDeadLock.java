import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//Реализация DeadLock
public class RealisationDeadLock {
    public static void main(String[] args) throws InterruptedException {
        Lock lock = new ReentrantLock();

        Runnable task = () ->{
                System.out.println("Создается и запускается второй поток thr1");
                System.out.println("Происходит попытка захвата лока, но он занят Main`ом, thr1 встает в ожидание");
                lock.lock();
                System.out.println("Успешно захватываем Lock");
                lock.unlock();

        };
        lock.lock();
        Thread thr1 = new Thread(task);
        thr1.start();
        System.out.println("Лок захвачен главным потоком Main");
        Thread.currentThread().sleep(2000);
        System.out.println("Намеренно забываем указать lock.unlock()");
        System.out.println("После такого thr1 встает на вечное ожидание");
        System.out.println("Происходит DeadLock");
    }
}