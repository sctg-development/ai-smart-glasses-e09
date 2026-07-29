package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@hp4
public final class n6h {
    public static final String b = "-._~!$'()*,;&=@:";
    public static final String a = "-_.*";
    public static final fx4 c = new r6c(a, true);
    public static final fx4 d = new r6c("-._~!$'()*,;&=@:+", false);
    public static final fx4 e = new r6c("-._~!$'()*,;&=@:+/?", false);

    private n6h() {
    }

    public static fx4 urlFormParameterEscaper() {
        return c;
    }

    public static fx4 urlFragmentEscaper() {
        return e;
    }

    public static fx4 urlPathSegmentEscaper() {
        return d;
    }
}
