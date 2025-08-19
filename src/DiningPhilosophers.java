public class DiningPhilosophers {

    public static void main(String[] args) {
        Object[] forks = new Object[5];
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Object();
        }

        Philosopher[] philosophers = new Philosopher[5];
        for (int i = 0; i < philosophers.length; i++) {
            Object leftFork = forks[i];
            Object rightFork = forks[(i + 1) % forks.length];

            if (i == philosophers.length - 1) {
                philosophers[i] = new Philosopher(rightFork, leftFork, "Философ " + (i + 1));
            } else {
                philosophers[i] = new Philosopher(leftFork, rightFork, "Философ " + (i + 1));
            }

            new Thread(philosophers[i]).start();
        }
    }
}