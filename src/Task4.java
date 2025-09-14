import java.util.HashSet;
import java.util.Set;

public class Task4 {
    public static void main(String[] args) {

        String cumle = "Salam dunya! Java ile proqramlasmaq cox maraqlidir.";
        Set<Character> unikalHerfler = new HashSet<>();

        for (int i = 0; i < cumle.length(); i++) {
            char c = cumle.charAt(i);

            if (Character.isLetter(c)) {
                unikalHerfler.add(Character.toLowerCase(c));
            }
        }
        System.out.print("Unikal herfler: ");
        System.out.println(unikalHerfler);
        System.out.print("Unikal herlferin sayi: ");
        System.out.print(unikalHerfler.size());


    }
}
