package com.tapisserie.app.util;

import android.content.Context;
import android.net.Uri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/** Helpers to create a temp camera file and copy gallery content into a real File for upload. */
public final class FileUtil {

    private FileUtil() {}

    public static File createImageFile(Context context) {
        File dir = new File(context.getCacheDir(), "images");
        if (!dir.exists()) dir.mkdirs();
        return new File(dir, "photo_" + System.currentTimeMillis() + ".jpg");
    }

    /** Copies the content behind a (gallery) Uri to a cache file and returns it. */
    public static File fromUri(Context context, Uri uri) {
        try {
            File out = createImageFile(context);
            try (InputStream in = context.getContentResolver().openInputStream(uri);
                 OutputStream os = new FileOutputStream(out)) {
                if (in == null) return null;
                byte[] buffer = new byte[4096];
                int read;
                while ((read = in.read(buffer)) != -1) {
                    os.write(buffer, 0, read);
                }
            }
            return out;
        } catch (Exception e) {
            return null;
        }
    }
}
