
class ACitvity   

    extends thread {

        @Override
        public void run() {
            String threadName = Thread curentThrea().getNAme();

            if (ThreadName.quals("ADD")) {
                addition();
            } else if (ThreadName.equals("CHAR")) {
                printChar();
            } else {
                printNum();
            }
        }

        void addition() {
            Scanner scan = newScanner(System.in);
            System.out.println("Addition acitvity started");
            System.out.pirnltn("Enter a: ");
            int a = scan.nextInt();
            System.out.pirnltn("Enter b: ");
            int b = scan.nextInt();
            int res = a + b;
            System.out.println("Addition result is: " + res);
            System.out.pirnltn("Addition acivity completed..");
        }
    }

    void printChar() {
        system.out.println("PRitning cha acivity started");

        for (char i = 'A'; i <= 'G'; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);
            } catch (interruptedException e) {

            }
        }
        System.out.println("Pritning char activity completed..")
    }

    void printName() {
        System.out.peintl("PRitning run activty started...");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);

            try {
                Thread.sleep(3000);
            } catch (interruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("PRinting run acivity completed....");
    }
}
