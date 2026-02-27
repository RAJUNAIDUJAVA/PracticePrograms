package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortStringBasedOnLength {

    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi","aa","Raju");

        List<String>result =l1.stream().sorted(Comparator.comparing(x->x.length())).collect(Collectors.toList());
        System.out.println(result);
    }
}
