package com.td.practiceprograms.streams;

import java.util.stream.Stream;

public class InfiniteSteamWithoutLimit {

    public static void main(String[] args) {
        //Stream.generate(Math::random).forEach(System.out::println);
        // here it will create the infinite stream and stream will not commplete at any cost

        // so we must need to limit the stream

        Stream.generate(Math::random).limit(10).forEach(System.out::println);
    }
}
