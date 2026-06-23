package com.td.practiceprograms.streams;

import java.util.stream.Stream;

public class ReuseAConsumedStream {

    public static void main(String[] args) {
        Stream<String> s = Stream.of("1","3","5");
        s.forEach(m-> System.out.println(m)); // upto here we dont have

        s.forEach(m1-> System.out.println(m1)); // when we are tryingg to reusing streams we will get IllegalStateException
        // because stream already opened or closed
        //


    }




}
