package Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;

public class EvenOdd {

    public static void main(String[] args) {

        List<Integer> numbers =
                List.of(1, 2, 3, 4, 5, 6, 7, 8);

        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();

        for (int number : numbers) {
            if (number % 2 == 0) {
                even.add(number);
            } else {
                odd.add(number);
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}