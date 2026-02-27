package com.td.practiceprograms.date;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertListOfDatesToLocalDates {

    public static void main(String[] args) {
        List<Date> dates = Arrays.asList(new Date(),new Date(System.currentTimeMillis()-86400000L));

        List<LocalDate> localDates =dates.stream().map(date -> date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()).collect(Collectors.toList());
        System.out.println(localDates);
    }
}
