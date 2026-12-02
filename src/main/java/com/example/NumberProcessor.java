package com.example;

public class NumberProcessor {

    public int sumPositiveEvens(int[] numbers) {
        if (numbers == null) {
            return -1;
        }

        int sum = 0;
        for (int n : numbers) {
            if (n > 0 && n % 2 == 0) {
                sum += n;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        int result = processor.sumPositiveEvens(new int[]{2, -4, 3, 6});
        System.out.println("Tong so chan duong: " + result);
    }
}