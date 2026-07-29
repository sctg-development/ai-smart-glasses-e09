package defpackage;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes7.dex */
public class s9g<T extends Throwable> extends fvg<T> {
    public final oi9<? extends Throwable> c;

    public s9g(oi9<? extends Throwable> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <T extends Throwable> oi9<T> hasCause(oi9<? extends Throwable> oi9Var) {
        return new s9g(oi9Var);
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void describeMismatchSafely(T t, i04 i04Var) {
        i04Var.appendText("cause ");
        this.c.describeMismatch(t.getCause(), i04Var);
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean matchesSafely(T t) {
        return this.c.matches(t.getCause());
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        i04Var.appendText("exception with cause ");
        i04Var.appendDescriptionOf(this.c);
    }
}
