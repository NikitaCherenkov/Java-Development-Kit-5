import java.util.concurrent.TimeUnit;

class Philosopher implements Runnable {
    private final Object leftFork;
    private final Object rightFork;
    private final String name;
    private int mealsEaten = 0;

    public Philosopher(Object leftFork, Object rightFork, String name) {
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.name = name;
    }

    private void think() throws InterruptedException {
        System.out.println(name + " размышляет");
        TimeUnit.MILLISECONDS.sleep(750);
    }

    private void eat() throws InterruptedException {
        synchronized (leftFork) {
            System.out.println(name + " взял левую вилку");
            synchronized (rightFork) {
                System.out.println(name + " взял правую вилку и начинает есть");
                mealsEaten++;
                System.out.println(name + " ест (прием пищи №" + mealsEaten + ")");
                TimeUnit.MILLISECONDS.sleep(1000);
                System.out.println(name + " кладёт правую вилку");
            }
            System.out.println(name + " кладёт левую вилку и возвращается к размышлениям");
        }
    }

    @Override
    public void run() {
        try {
            while (mealsEaten < 3) {
                think();
                eat();
            }
            System.out.println(name + " наелся");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}