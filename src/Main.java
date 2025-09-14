import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(4);
        numbers.add(5);
        numbers.add(3);

        for (int i = 0; i < 10; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " found");
            } else {
                System.out.println(i + " not found");
            }
        }

        HashSet<String>qrup1= new HashSet<>();
        HashSet<String>qrup2= new HashSet<>();

        qrup1.add("Azer");
        qrup1.add("Eli");
        qrup1.add("Aydin");

        qrup2.add("Azer");
        qrup2.add("Hasan");
        qrup2.add("Ferdi");


        HashSet<String>ortaqdostlar= new HashSet<>();

        ortaqdostlar.addAll(qrup1);
        ortaqdostlar.addAll(qrup2);

        System.out.println(ortaqdostlar);

        System.out.println(qrup1.retainAll(qrup2));
        System.out.println(qrup1);


    }
}
