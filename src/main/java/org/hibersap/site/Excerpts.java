package org.hibersap.site;

import io.quarkus.qute.RawString;
import io.quarkus.qute.TemplateExtension;

/**
 * Teasers for news posts.
 * <p>
 * A post marks the end of its teaser with {@value #MORE_MARKER}, written in AsciiDoc as a passthrough block:
 *
 * <pre>
 * ++++
 * &lt;!--more--&gt;
 * ++++
 * </pre>
 *
 * The marker is an HTML comment, so it is invisible on the full post page.
 */
@TemplateExtension
public final class Excerpts {

    static final String MORE_MARKER = "<!--more-->";

    private Excerpts() {
    }

    /**
     * The rendered post up to the marker, or the whole post if it has none. Usage: {@code {html.excerpt}}
     */
    public static RawString excerpt(String html) {
        int markerIndex = html.indexOf(MORE_MARKER);
        return new RawString(markerIndex < 0 ? html : html.substring(0, markerIndex));
    }

    /**
     * Whether the rendered post continues after its teaser. Usage: {@code {#if html.hasMore}}
     */
    public static boolean hasMore(String html) {
        return html.contains(MORE_MARKER);
    }
}
