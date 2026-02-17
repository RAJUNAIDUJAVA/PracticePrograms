package com.td.practiceprograms.arrays;

public class FibannocciSeries {

    public static void main(String[] args) {
        Integer number = 10;
        int a=0;
        int b= 1;
        int count=0;
        int[] array = new int[number];
        for(int i=1; i<number; i++){
            array[count]=a;
            int c= a+b;
            a=b;
            b=c;
            count++;
        }

        for(int i=0; i<array.length; i++){
            System.out.println(array[i]);
        }
    }
}
