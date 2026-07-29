package defpackage;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes7.dex */
public class u9g<T extends Throwable> extends fvg<T> {
    public final oi9<String> c;

    public u9g(oi9<String> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <T extends Throwable> oi9<T> hasMessage(oi9<String> oi9Var) {
        return new u9g(oi9Var);
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void describeMismatchSafely(T t, i04 i04Var) {
        i04Var.appendText("message ");
        this.c.describeMismatch(t.getMessage(), i04Var);
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean matchesSafely(T t) {
        return this.c.matches(t.getMessage());
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("exception with message ");
        i04Var.appendDescriptionOf(this.c);
    }
}
