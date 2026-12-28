package org.hibersap.site;

import java.time.Year;

import io.quarkus.qute.TemplateGlobal;

/**
 * Values available in every template.
 */
@TemplateGlobal
public final class SiteGlobals {

    private SiteGlobals() {
    }

    /**
     * The year the site was generated, e.g. for the copyright notice.
     */
    public static int currentYear() {
        return Year.now().getValue();
    }
}
