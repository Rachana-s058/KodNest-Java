public class Iterable {
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(170);
        al.add(200);
        al.add(250);

        System.out.println(al);

        System.out.println("Using for-loop");
        for(int i=0; i<=al.size()-1; i++){
            System.out.println(al.get(i)+"");
        }
        System.out.println();
        System.out.println("Using Adv_forloop");

        for(Object x: al ){
            System.out.println(x+"");
        }
        System.out.println();
        System.out.println("Using iterator.....");

        Iterator itr = al.iterator();

        System.out.println(it.hasNext());
        System.out.println(itr.next());

        while(itr.hasNext()){
            System.out.println(itr.next()+ "");
        }
}