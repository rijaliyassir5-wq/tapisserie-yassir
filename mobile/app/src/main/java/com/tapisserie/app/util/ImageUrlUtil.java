package com.tapisserie.app.util;

import com.tapisserie.app.BuildConfig;

/** Turns a relative server path (e.g. /uploads/x.jpg) into an absolute URL the device can load. */
public final class ImageUrlUtil {

    private ImageUrlUtil() {}

    public static String abs(String path) {
        if (path == null || path.isEmpty()) return null;
        if (path.startsWith("http")) return path;
        String base = BuildConfig.BASE_URL;        // e.g. http://10.0.2.2:8080/
        if (base.endsWith("/")) base = base.substring(0, base.length() - 1);
        if (!path.startsWith("/")) path = "/" + path;
        return base + path;
    }
}
