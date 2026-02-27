package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class mapToStringsbytheirLength {
    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi","Raju");

       Map<Integer,List<String>> result = l1.stream().collect(Collectors.groupingBy(x->x.length(),Collectors.toList()));

        group();
    }

    // if i want to map just to string with ther lehgth

    public static void group(){
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi");

        Map<String,Integer> result =l1.stream().collect(Collectors.toMap(Function.identity(),String::length));

        System.out.println(result);
    }
}
