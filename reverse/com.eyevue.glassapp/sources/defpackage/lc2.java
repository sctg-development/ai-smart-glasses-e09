package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public abstract class lc2 {
    public static lc2 compile(String pattern) {
        return pfc.a(pattern);
    }

    public static boolean isPcreLike() {
        return pfc.f();
    }

    public abstract int flags();

    public abstract kc2 matcher(CharSequence t);

    public abstract String pattern();

    public abstract String toString();
}
