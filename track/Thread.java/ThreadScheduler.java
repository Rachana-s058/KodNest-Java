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

class Addition extends Thread{
    @Override
    public void run(){
        System.out.println("Addition activity started");
        System.out.println("Enter a: ");
        int a = scan.nextInt();
        System.out.println("Enter b: ");
        int b = scan.nextInt();
        int res = a+B
    }
}