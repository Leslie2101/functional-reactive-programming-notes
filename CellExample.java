import nz.sodium.*;
import java.util.Scanner;
public class CellExample {
    public static void main(String[] args) {
        // Reactive variables
        CellSink<Integer> number1 = new CellSink<Integer>(0);
        CellSink<Integer> number2 = new CellSink<Integer>(10);
        Cell<Integer> sum = number1.lift(number2, (n1,n2) -> {
            return n1+n2;
        });

        Cell<Integer> prod = number1.lift(number2, (n1,n2) -> {
            return n1*n2;
        });

        Cell<Integer> div = number1.lift(number2, (n1,n2) -> {
            return n1/n2;
        });



        System.out.println("Number 1: " + number1.sample());
        System.out.println("Number 2: " + number2.sample());
        System.out.println("Sum: " + sum.sample());
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            number1.send(sc.nextInt());
            number2.send(sc.nextInt());
            System.out.println("Number 1: " + number1.sample());
            System.out.println("Number 2: " + number2.sample());
            System.out.println("Sum: " + sum.sample());
            System.out.println("Prod: " + prod.sample());
            System.out.println("Div: " + div.sample());
        }
    }
}
