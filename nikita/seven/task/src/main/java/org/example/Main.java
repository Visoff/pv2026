package org.example;

public class Main {

    public static void main(String[] args) {
        System.out.println("123 -> " + reverse(123));
        System.out.println("-456 -> " + reverse(-456));
        System.out.println("1200 -> " + reverse(1200));
        System.out.println("0 -> " + reverse(0));
    }

    static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        return reversed;
    }
}
