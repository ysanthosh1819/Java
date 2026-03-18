class GoodMorningThread extends Thread {
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
                System.out.println("Good Morning");
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class HelloThread extends Thread {
    public void run() {
        while (true) {
            try {
                Thread.sleep(2000);
                System.out.println("Hello");
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class WelcomeThread extends Thread {
    public void run() {
        while (true) {
            try {
                Thread.sleep(3000);
                System.out.println("Welcome");
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultiThreadDemo {
    public static void main(String[] args) {
        GoodMorningThread gm = new GoodMorningThread();
        HelloThread ht = new HelloThread();
        WelcomeThread wt = new WelcomeThread();

        gm.start();
        ht.start();
        wt.start();
    }
}