import java.util.ArrayList;
import java.util.LinkedList;

public class MainJavaCollections {

    public static void main(String[] args) {

        ArrayList<Double> listD = new ArrayList<>();

        listD.add(8.25);
        listD.add(15.7);
        listD.add(2.4);
        listD.add(19.8);
        listD.add(11.3);

        System.out.println(listD);

        ComparatorDoubleReverse comD =
                new ComparatorDoubleReverse();

        listD.sort(comD);

        System.out.println(listD);


        LinkedList<Integer> listInt =
                new LinkedList<>();

        listInt.add(12);
        listInt.add(45);
        listInt.add(7);
        listInt.add(31);
        listInt.add(18);

        System.out.println(listInt);

        ComparatorIntegerReverse comInt =
                new ComparatorIntegerReverse();

        listInt.sort(comInt);

        System.out.println(listInt);
    }
}
