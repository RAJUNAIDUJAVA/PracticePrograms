package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionBasedOnLength {

    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi","aa","Raju");

        Map<Boolean,List<String>> result =l1.stream().collect(Collectors.partitioningBy(x-> x.length()>3,Collectors.toList()));
        System.out.println(result);
    }
}
