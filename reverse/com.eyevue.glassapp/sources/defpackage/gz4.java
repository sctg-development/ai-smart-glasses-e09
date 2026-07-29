package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class gz4 {
    public static void illegalArgument(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }
}
