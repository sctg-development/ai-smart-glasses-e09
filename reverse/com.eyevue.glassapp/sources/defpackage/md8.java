package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public interface md8 {
    public static final String a = "UTF-8";
    public static final Charset b = Charset.forName("UTF-8");

    boolean equals(Object obj);

    int hashCode();

    void updateDiskCacheKey(@kya MessageDigest messageDigest);
}
