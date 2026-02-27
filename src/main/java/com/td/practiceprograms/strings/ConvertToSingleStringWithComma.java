package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToSingleStringWithComma {
    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi","aa","Raju");
        String result=l1.stream().collect(Collectors.joining(","));
        System.out.println(result);

    }
}
