import java.util.ArrayList;
import java.util.LinkedList;

public class linkedList {
    static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.add(5);
        l1.add(6);
        l1.addLast(7);
        l1.addFirst(0);
        for (int i = 0; i < l1.size(); i++) {
            System.out.println(l1);
        }
        System.out.println(l1.contains(9));
    }
}
