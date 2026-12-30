package com.google.rohzek.simplefoods.util;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class DatingHelper {
   public static String getTimeTogether() {
      LocalDateTime fromDateTime = LocalDateTime.of(2016, 10, 24, 0, 0);
      LocalDateTime toDateTime = LocalDateTime.now();
      LocalDateTime tempDateTime = LocalDateTime.from(fromDateTime);
      long years = tempDateTime.until(toDateTime, ChronoUnit.YEARS);
      tempDateTime = tempDateTime.plusYears(years);
      long months = tempDateTime.until(toDateTime, ChronoUnit.MONTHS);
      tempDateTime = tempDateTime.plusMonths(months);
      long days = tempDateTime.until(toDateTime, ChronoUnit.DAYS);
      tempDateTime.plusDays(days);
      String partOne = years > 1L ? years + " years " : (years == 1L ? years + " year " : "");
      String partTwo = years > 0L && months > 0L ? " and " : "";
      String partThree = months > 1L ? months + " months" : (months == 1L ? months + " month" : "");
      String partFour = ". <3";
      String output = partOne + partTwo + partThree + partFour;
      return output;
   }
}
