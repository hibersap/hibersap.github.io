package org.hibersap.site;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import io.quarkus.qute.TemplateExtension;

/**
 * Date formats for templates, always in English, independent of the build machine's locale.
 */
@TemplateExtension
public final class Dates {

    private static final DateTimeFormatter DISPLAY_DATE = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy",
            Locale.ENGLISH);

    private Dates() {
    }

    /**
     * For example "Friday, March 13, 2015". Usage: {@code {post.date.displayDate}}
     */
    public static String displayDate(ZonedDateTime date) {
        return DISPLAY_DATE.format(date);
    }
}
