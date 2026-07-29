package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class wya {
    public static String lowerCase(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static String normalize(String str) {
        return lowerCase(str).trim();
    }
}
