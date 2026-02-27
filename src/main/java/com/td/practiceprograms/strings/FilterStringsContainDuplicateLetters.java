package com.td.practiceprograms.strings;

import javax.crypto.SecretKeyFactory;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FilterStringsContainDuplicateLetters {



    public static void main(String[] args) {
        List<String> l1 = Arrays.asList("Raju is a good boy","Raju contains a qeual a ","Raju Raju");


        HashSet<String> s1 = new HashSet<>();
        List<String> res=l1.stream().filter(x-> filterDuplicates(x)).collect(Collectors.toList());
        System.out.println(res);


    }

    public static boolean filterDuplicates(String s){
        List<String> strings=Arrays.asList(s.split( " "));

        Set<String> set = new HashSet<>();
        for(String s1 : strings){
            if(!set.add(s1)){
                return true;
            }

        }
        return false;
    }

}
