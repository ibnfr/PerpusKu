package com.example.perpusku.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Format tanggal dalam bahasa Indonesia, contoh: "12 Des 2026". */
public final class TanggalUtil {

    public static final long SATU_HARI = 24L * 60 * 60 * 1000;

    private TanggalUtil() {
    }

    public static String format(long millis) {
        return new SimpleDateFormat("dd MMM yyyy", Locale.forLanguageTag("id-ID")).format(new Date(millis));
    }
}
