package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class pi9 {
    public static <T> void assertThat(T t, oi9<? super T> oi9Var) {
        assertThat("", t, oi9Var);
    }

    public static <T> void assertThat(String str, T t, oi9<? super T> oi9Var) {
        if (oi9Var.matches(t)) {
            return;
        }
        ckf ckfVar = new ckf();
        ckfVar.appendText(str).appendText("\nExpected: ").appendDescriptionOf(oi9Var).appendText("\n     but: ");
        oi9Var.describeMismatch(t, ckfVar);
        throw new AssertionError(ckfVar.toString());
    }

    public static void assertThat(String str, boolean z) {
        if (!z) {
            throw new AssertionError(str);
        }
    }
}
