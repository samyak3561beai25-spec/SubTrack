
package com.subtrack.utility;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

public class DateUtility {

    public static LocalDate parseDate(String date) {

        try {
            return LocalDate.parse(date);
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }

    public static YearMonth parseMonth(String month) {

        try {
            return YearMonth.parse(month);
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }
}
