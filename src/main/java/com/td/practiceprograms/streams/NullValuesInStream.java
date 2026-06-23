package com.td.practiceprograms.streams;

import java.util.stream.Stream;

public class NullValuesInStream {

    public static void main(String[] args) {
        //Stream s = Stream.of(null);
       // s.forEach(x-> System.out.println(x)); // here we got null pointer exception
        // to avoid the null pointer excpetion we can use Stream.ofNullable method
        Stream<String> m = Stream.ofNullable(null);
        m.forEach(x-> System.out.println(x));
    }
}
