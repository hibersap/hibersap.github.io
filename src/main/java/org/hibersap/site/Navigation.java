package org.hibersap.site;

import io.quarkus.qute.TemplateExtension;

/**
 * Highlighting of the current menu entry in the site navigation.
 */
@TemplateExtension
public final class Navigation {

    private static final String HOME = "/";

    private Navigation() {
    }

    /**
     * The value of the {@code aria-current} attribute for a menu link: {@code "page"} if the current page is the menu
     * entry itself, {@code "true"} if it lies below the menu entry (e.g. a news post below {@code /news/}), otherwise
     * {@code null}. The home entry is only current on the home page itself. Usage:
     * {@code {page.url.path.ariaCurrent('/news/')}}
     */
    public static String ariaCurrent(String currentPath, String menuPath) {
        String current = withTrailingSlash(currentPath);
        String menu = withTrailingSlash(menuPath);
        if (current.equals(menu)) {
            return "page";
        }
        if (!menu.equals(HOME) && current.startsWith(menu)) {
            return "true";
        }
        return null;
    }

    private static String withTrailingSlash(String path) {
        return path.endsWith("/") ? path : path + "/";
    }
}
