package com.td.practiceprograms.strings;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EachWordInASentence {

    public static void main(String[] args) {
        String sentence = "Raju is a good boy Raju can able to get a 25 lacs CTC";

        String[] array = sentence.split(" ");

        Map<String,Long> res =Arrays.asList(array).stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(res);
    }
}
