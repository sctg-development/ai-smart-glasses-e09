package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dq6 {
    public static final void toCharArray(@dza String str, @dza char[] cArr, int i, int i2, int i3) {
        t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        str.getChars(i2, i3, cArr, i);
    }
}
