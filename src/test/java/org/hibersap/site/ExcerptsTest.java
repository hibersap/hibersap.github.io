package org.hibersap.site;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExcerptsTest {

    private static final String TEASER = "<p>Hibersap 1.4.0 is out.</p>\n";
    private static final String REST = "<p>Here are the changes.</p>";

    @Test
    void excerptEndsBeforeMarker() {
        assertEquals(TEASER, Excerpts.excerpt(TEASER + Excerpts.MORE_MARKER + REST).getValue());
    }

    @Test
    void excerptIsWholePostWithoutMarker() {
        assertEquals(TEASER + REST, Excerpts.excerpt(TEASER + REST).getValue());
    }

    @Test
    void hasMoreOnlyWithMarker() {
        assertTrue(Excerpts.hasMore(TEASER + Excerpts.MORE_MARKER + REST));
        assertFalse(Excerpts.hasMore(TEASER + REST));
    }
}
