package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class a90 {
    public static void assumeFalse(boolean z) {
        assumeTrue(!z);
    }

    public static void assumeNoException(Throwable th) {
        assumeThat(th, f03.nullValue());
    }

    public static void assumeNotNull(Object... objArr) {
        assumeThat(Arrays.asList(objArr), f03.everyItem(f03.notNullValue()));
    }

    public static <T> void assumeThat(T t, oi9<T> oi9Var) {
        if (!oi9Var.matches(t)) {
            throw new c90(t, oi9Var);
        }
    }

    public static void assumeTrue(boolean z) {
        assumeThat(Boolean.valueOf(z), f03.is(Boolean.TRUE));
    }

    public static void assumeFalse(String str, boolean z) {
        assumeTrue(str, !z);
    }

    public static void assumeNoException(String str, Throwable th) {
        assumeThat(str, th, f03.nullValue());
    }

    public static void assumeTrue(String str, boolean z) {
        if (!z) {
            throw new c90(str);
        }
    }

    public static <T> void assumeThat(String str, T t, oi9<T> oi9Var) {
        if (!oi9Var.matches(t)) {
            throw new c90(str, t, oi9Var);
        }
    }
}
