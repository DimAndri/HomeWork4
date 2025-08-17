import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

    public class OneAndTwo {
        private static Lock lock = new ReentrantLock();
        private static Condition cond = lock.newCondition();
        private static boolean oneAndTwo = true;

        public static void main(String[] args) {

            Thread thr1 = new Thread(() -> {
                while (true) {
                    lock.lock();
                    try {
                        while (!oneAndTwo) {
                            cond.await();
                        }
                        System.out.println("1");
                        Thread.currentThread().sleep(500);
                        oneAndTwo = false;
                        cond.signal();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        lock.unlock();
                    }
                }
            });

            Thread thr2 = new Thread(() -> {
                while (true) {
                    lock.lock();
                    try {
                        while (oneAndTwo) {
                            cond.await();
                        }
                        System.out.println("2");
                        Thread.currentThread().sleep(500);
                        oneAndTwo = true;
                        cond.signal();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        lock.unlock();
                    }
                }
            });

            thr1.start();
            thr2.start();
        }
    }

