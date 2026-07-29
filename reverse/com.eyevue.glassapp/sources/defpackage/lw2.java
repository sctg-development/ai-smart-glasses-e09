package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface lw2 {
    public static final String a = "custom_";
    public static final String b = "exo_redir";
    public static final String c = "exo_len";

    static long getContentLength(lw2 lw2Var) {
        return lw2Var.get(c, -1L);
    }

    @l1b
    static Uri getRedirectedUri(lw2 lw2Var) {
        String str = lw2Var.get(b, (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    boolean contains(String str);

    long get(String str, long j);

    @l1b
    String get(String str, @l1b String str2);

    @l1b
    byte[] get(String str, @l1b byte[] bArr);
}
