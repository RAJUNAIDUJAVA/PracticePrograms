package com.td.practiceprograms.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParllelStreamWithNonThreadSafety {
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>();


        IntStream.range(1,1000).parallel().forEach(x-> l1.add(x));
        System.out.println(l1.size());
        // here when we are using parallel it will share the elements to all work threads
        // and when it is trying to add elements into ArrayList becuase of non threadsafe
        // 2 threads will insert records into same index and count may get decreased
        // because of race condtion it will add always  diffrent qty to the list


        // to avoid race condition we can use collectors. it will collect everything and then it will add to list
        List<Integer> l2 =IntStream.range(1,1000).parallel().boxed().collect(Collectors.toList());
        // what is the use of boxed method  .it will convert each primitive int to Integer . becuase collector will
        // accept only reference data type
        System.out.println(l2.size());
    }
}
