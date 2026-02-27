package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfCharactersAcrossAllTheStrings {
    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju","Naidu","madhavi","aa","Raju");
        String output  =l1.stream().collect(Collectors.joining());
       Map<Character,Long> res= output.chars().mapToObj(x-> (char)x).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(res);
    }
}
