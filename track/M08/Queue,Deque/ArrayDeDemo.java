
import java.util.*;

public class ArrayDeDemo {

    public static void main(String[] args) {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.add(10);
        ad.add(20);
        ad.add(30);
        System.out.println(ad);

        ad.addFirst(99);
        ad.addFirst(88);
        System.out.println(ad);
        System.out.println(ad.remove());        // NoSuchElementException
        System.out.println(ad.removeFirst());
        System.out.println(ad);
        System.out.println(ad.removeLast());
        System.out.println(ad);

        System.out.println(ad.poll());         // Null
        System.out.println(ad);
        System.out.println(ad.pollFirst());

    }
}
