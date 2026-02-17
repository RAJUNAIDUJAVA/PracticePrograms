package com.td.practiceprograms.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class HeighestNumberInArray {

    public static void main(String[] args) {
        int[] array = {10,1,2,3,4,5,6,3,2,41,42,5,6};

        Optional<Integer> l1 = Arrays.stream(array).asDoubleStream().mapToObj(x-> (int)x).sorted((x,y) ->y.compareTo(x)).findFirst();


        System.out.println(l1.get());

        // here we need to convert explicitly from
        // here we need to convert explicitly from DoubleStream to normal Stream
    }
}
