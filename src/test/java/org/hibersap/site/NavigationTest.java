package org.hibersap.site;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class NavigationTest {

    @Test
    void menuEntryOfTheCurrentPageIsThePage() {
        assertEquals("page", Navigation.ariaCurrent("/details/", "/details/"));
        assertEquals("page", Navigation.ariaCurrent("/details", "/details/"));
        assertEquals("page", Navigation.ariaCurrent("/", "/"));
    }

    @Test
    void menuEntryAbovePageIsCurrentSection() {
        assertEquals("true", Navigation.ariaCurrent("/news/2019/10/30/hibersap-1-4-0-released/", "/news/"));
        assertEquals("true", Navigation.ariaCurrent("/documentation/reference/", "/documentation/"));
    }

    @Test
    void homeIsOnlyCurrentOnTheHomePage() {
        assertNull(Navigation.ariaCurrent("/details/", "/"));
    }

    @Test
    void otherMenuEntriesAreNotCurrent() {
        assertNull(Navigation.ariaCurrent("/details/", "/example/"));
        assertNull(Navigation.ariaCurrent("/newsletter/", "/news/"));
    }
}
