package com.td.practiceprograms.arrays;

public class PrintStars {
    public static void main(String[] args) {
        int number = 10;
        for(int i=number; i>0; i--){
            if(i%2!=1){
                for(int j=0; j<i-1; j++){
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
    }
}
