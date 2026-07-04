import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int[] number = new int[]{1, 2, 3};
        float[] fraction = {1.57f, 7.654f, 9.986f};
        int[] free = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

        System.out.println("Задача 2");
        for (int i = 0; i < number.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(number[i]);
        }
        System.out.println();
        for (int i = 0; i < fraction.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(fraction[i]);
        }
        System.out.println();

        for (int i = 0; i < free.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(free[i]);
        }
        System.out.println();

        System.out.println("Задача 3");
        int[] numbers = new int[]{1, 2, 3};
        for (int i = number.length - 1; i >= 0; i--) {
            System.out.print(number[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        float[] fractions = {1.57f, 7.654f, 9.986f};
        for (int i = fractions.length - 1; i >= 0; i--) {
            System.out.print(fractions[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = free.length - 1; i >= 0; i--) {
            System.out.print(free[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println("Задача 4");
        for (int i = 0; i < number.length; i++) {
            if (i % 2 == 0) {
                number[i] = number[i] + 1;
            }
        }
        System.out.print(Arrays.toString(number));


    }
}




















