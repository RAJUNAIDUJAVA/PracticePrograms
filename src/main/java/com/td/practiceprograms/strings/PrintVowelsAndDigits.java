package com.td.practiceprograms.strings;

import java.util.List;
import java.util.stream.Collectors;

public class PrintVowelsAndDigits {


    public static void main(String[] args) {
        String s= "Raju have 125$ salary per day";
        List<Character> output=s.chars().mapToObj(x-> (char)x).filter(cr-> "aeiou".indexOf(cr)>-1 || Character.isDigit(cr)).collect(Collectors.toList());
        System.out.println(output);
    }
}
