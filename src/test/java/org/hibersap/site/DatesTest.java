package org.hibersap.site;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Locale;

import org.junit.jupiter.api.Test;

class DatesTest {

    private static final ZonedDateTime LAUNCH = ZonedDateTime.of(2015, 3, 13, 0, 0, 0, 0, ZoneId.of("Europe/Berlin"));

    @Test
    void displayDateIsEnglishRegardlessOfDefaultLocale() {
        Locale defaultLocale = Locale.getDefault();
        try {
            Locale.setDefault(Locale.GERMANY);
            assertEquals("Friday, March 13, 2015", Dates.displayDate(LAUNCH));
        } finally {
            Locale.setDefault(defaultLocale);
        }
    }
}
