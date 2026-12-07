
public class ThreadScheduler {

    public static void main(String[] args) {
        Addition ad = new Addition(System.in);
        PrintNum pn = new PrintNum();
        PrintChar pc = new PrintChar();
        ad.start();
        pn.start();
        pc.start();
    }
}

class Addition extends Thread {

    @Override
    public void run() {
        System.out.println("Addition activity started");
        System.out.println("Enter a: ");
        int a = scan.nextInt();
        System.out.println("Enter b: ");
        int b = scan.nextInt();
        int res = a + b;
        System.out.println("Addition result is: " + res);
        System.out.println("Adddition activity completed...");
    }
}

class PrintNum extends Thread {

    @Override
    public void run() {
        System.out.println("Printing num activity started");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Printing num activity completed..");
    }
}

class PrintChar extends Thread {

    @Override
    public void run() {
        System.out.println("Printing char activity started...");

        for (char i = 'A'; i <= 'G'; i++) {
            System.out.println(i);
            try {
                System.out.println(3000);
            } catch (InterruptedException e) {

            }
        }
        System.out.println("Pritnig cha activity completed...");
    }
}
