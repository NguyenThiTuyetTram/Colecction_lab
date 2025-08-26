package demo;
import java.util.ArrayList;
public class ArrayList_Demo {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("apple");
        list.add("banana");
        list.add("orange");

        String searchElement = "apple";
        boolean found = false;

        for (String fruit : list) {
            if (fruit.equals(searchElement)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(searchElement + " found in list");
        } else {
            System.out.println(searchElement + " not exist in list");
        }
    }
}
