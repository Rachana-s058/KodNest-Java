public class Collection {
    public static void main(String[] args) {
        ArrayList al1  = new ArrayList();
        al1.add(50);
        al.add(20);
        al1.add(30);
        al1.add(10);
        al1.add(40);

        System.out.println("Before sorting....");
        System.out.println(al1);

        Collections.sort(al1);
        System.out.println("After sorting.....");
        System.out.println(al1);

        System.out.println(Collections.max(al1));
        System.out.println(Collections.min(al1));

        ArrayList al2  = new ArrayList();
        al2.add("Rachana");
        al2.add("Shwetha");
        al2.add("Sahana");
        al2.add("Bhavana");
        al2.add("Sneha");
        System.out.println(al2);
        Collections.sort(al2);
        System.out.println("After sorting....");
        System.out.println(al2);
    }
}