package basics;

import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Hello, World!");

        int a = 5, b = 10;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("2. After swapping: a = " + a + ", b = " + b);

        System.out.print("3. Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        System.out.print("4. Enter three numbers: ");
        int x = sc.nextInt(), y = sc.nextInt(), z = sc.nextInt();
        int largest = (x > y) ? (x > z ? x : z) : (y > z ? y : z);
        
        System.out.print("5. Enter a character: ");
        char ch = sc.next().charAt(0);
        System.out.println("ASCII value of '" + ch + "' is: " + (int) ch);
    }
}
