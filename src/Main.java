import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Exercise 1.1
        System.out.println("***Задача 1.1***");
        int[] array1 = new int[3];
        int x = 1;
        System.out.print("Значения в массиве ");
        for (int i = 0; i < array1.length; i++) {
            array1[i] = x;
            x++;
            System.out.print(array1[i] + " ");
        }
        System.out.println(" ");
        //Exercise 1.2
        System.out.println("***Задача 1.2***");
        float[] array2 = {1.57f, 7.654f, 9.986f};
        System.out.println("Числа в массиве " + array2[0] + "; " + array2[1] + "; " + array2[2]);
        //Exercise 1.3
        System.out.println("***Задача 1.3***");
        boolean[] array3 = new boolean[3];
        for (int i = 0; i < array3.length; i++) {
            boolean z = array1[i] < array2[i];
            if (i == 2) {
                continue;
            }
            array3[i] = z;
        }
        System.out.println("Значения в массиве " + array3[0] + "; " + array3[1] + "; " + array3[2]);
        //Exercise 2
        System.out.println("***Задача 2***");
        System.out.print("Числа в первом массиве ");
        for (int i = 0; i < array1.length - 1; i++) {
            System.out.print(array1[i] + ", ");
        }
        System.out.println(array1[array1.length - 1]);
        System.out.print("Числа во втором массиве ");
        for (int i = 0; i < array2.length - 1; i++) {
            System.out.print(array2[i] + ", ");
        }
        System.out.println(array2[array2.length - 1]);
        System.out.print("Значения в третьем массиве ");
        for (int i = 0; i < array3.length - 1; i++) {
            System.out.print(array3[i] + ", ");
        }
        System.out.println(array3[array3.length - 1]);
        //Exercise 3
        System.out.println("***Задача 3***");
        System.out.print("Числа c конца в начло в первом массиве ");
        for (int i = array1.length - 1; i > 0; i--) {
            System.out.print(array1[i] + ", ");
        }
        System.out.println(array1[0]);
        System.out.print("Числа c конца в начло во втором массиве ");
        for (int i = array2.length - 1; i > 0; i--) {
            System.out.print(array2[i] + ", ");
        }
        System.out.println(array2[0]);
        System.out.print("Значения c конца в начло в третьем массиве ");
        for (int i = array3.length - 1; i > 0; i--) {
            System.out.print(array3[i] + ", ");
        }
        System.out.println(array3[0]);
        //Exercise 4
        System.out.println("***Задача 4***");
        System.out.print("Новые значения в первом массиве ");
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] % 2 != 0) {
                array1[i] = array1[i] + 1;
            }
        }
        System.out.println(Arrays.toString(array1));
    }
}