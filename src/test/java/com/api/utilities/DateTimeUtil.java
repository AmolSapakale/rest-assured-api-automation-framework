package com.api.utilities;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class DateTimeUtil {

    private DateTimeUtil(){}


    public static String getPastTimeWithUserInputDays(int days){
        return (Instant.now().minus(days, ChronoUnit.DAYS)).toString();
    }



}
