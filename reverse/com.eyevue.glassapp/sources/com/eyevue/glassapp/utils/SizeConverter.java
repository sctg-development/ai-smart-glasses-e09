package com.eyevue.glassapp.utils;

/* JADX INFO: loaded from: classes4.dex */
public class SizeConverter {
    private static final long GB = 1073741824;
    private static final long KB = 1024;
    private static final long MB = 1048576;

    public static String formatKb(long kb) {
        long j = 1024 * kb;
        if (j >= GB) {
            return String.format("%.1f GB", Double.valueOf(j / 1.073741824E9d));
        }
        return j >= 1048576 ? String.format("%.1f MB", Double.valueOf(j / 1048576.0d)) : String.format("%d KB", Long.valueOf(kb));
    }
}
