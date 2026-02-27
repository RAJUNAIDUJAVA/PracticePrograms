package com.td.practiceprograms.arrays;

public class MergeTwoArraysWithoutUsingNewArray {


    public static void main(String[] args) {
        int [] i1= {1,2,3,4,5,6};
        int [] i2 = {2,4,5,6};

        int count = 0;


        i1=new int[i1.length+ i2.length];
        for(int i= i1.length-i2.length; i<i1.length; i++){
            i1[i]= i2[count];
            count++;
        }

        for(int i: i1){
            System.out.println(i1[i]);
        }
    }
}
