package com.td.practiceprograms.strings;

import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String name = "Rajunaidu";
        Optional<Character> result =name.chars().mapToObj(x-> (char)x).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(obj-> obj.getValue()==1).map(x-> x.getKey()).findFirst();
        result.ifPresentOrElse(x -> System.out.println(x), new Runnable() {
            @Override
            public void run() {
                System.out.println("value was not available");
            }
        });

        // here i used ifPresentOrElse .it will take consumer as first method parameter and runnable as second method parameter
    }
}
