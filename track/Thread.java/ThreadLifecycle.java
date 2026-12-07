
class Addition extends Thread {

    @Override
    public void run() {
        Scanner scan = new Scaner(System.in);
        System.out.println("Addition acivity started using File: ");
        System.out.println("Enter a: ");
        int a = scan.nextInt();
        System.out.println("Enter b: ");
        int b = scan.nextInt();
        int res = a + b;
        System.out.println("Addition acitivity completed and stopped using File");
    }
}

class PrintChar extends Thread {

    @Override
    public void run() {
        System.out.println("Printing Char activity and using File");

        for (char i = 'A'; i <= 'G'; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);
            } catch (interruptedException e) {

            }
        }
        System.out.println("PRinting char activity completed and stopped using file");
    }

}

class PrintNum extends Thread {

    @Override
    public void run() {
        System.out.println("Priting num activity starrted and using file");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);
            } catch (interruptedException e) {
                e.printStackTrace;
            }
        }
        System.out.println("Pritning num acitvity completed and stopped using file");
    }
}

public class ThreadLifecycle {

    public static void main(String[] args) {
        System.out.println("Main thread excecution started and opened file");
        Addition ad = new Addition();
        PrintNum pn = new PritnNum();
        PrintChar pc = new PritnChar();
        as.start();
        pn.start();
        pc.start();
        try {
            ad.join();
            ad.join();
            pc.join();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Main Thread Excecution completed and Closed Thread");
    }
}
