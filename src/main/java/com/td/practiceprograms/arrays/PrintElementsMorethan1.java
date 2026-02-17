package com.td.practiceprograms.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PrintElementsMorethan1 {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5,6,7,1,4,10,6};

        Set<Integer> s1= new HashSet<>();

       List<Integer> output= Arrays.stream(array).filter(x-> !s1.add(x)).mapToObj(x->(int)x).collect(Collectors.toList());
        System.out.println(output);

        // here maptoObj helped us to convert from Int stream to normal stream

    }
}
