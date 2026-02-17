package com.td.practiceprograms.strings;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class onlyOnceinaString {

    public static void main(String[] args) {
        String s = "Rajunaidu";
        List<Character> output=s.chars().mapToObj(x->(char)x).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().filter(x->x.getValue()==1).map(x->x.getKey()).collect(Collectors.toList());
        System.out.println(output);
    }
}
