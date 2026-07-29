package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Throwable;

/* JADX INFO: loaded from: classes7.dex */
public class mdf<T extends Throwable> extends fvg<T> {
    public final oi9<T> c;

    public mdf(oi9<T> oi9Var) {
        this.c = oi9Var;
    }

    @kd5
    public static <T extends Exception> oi9<T> isException(oi9<T> oi9Var) {
        return new mdf(oi9Var);
    }

    @kd5
    public static <T extends Throwable> oi9<T> isThrowable(oi9<T> oi9Var) {
        return new mdf(oi9Var);
    }

    private String readStacktrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void describeMismatchSafely(T t, i04 i04Var) {
        this.c.describeMismatch(t, i04Var);
        i04Var.appendText("\nStacktrace was: ");
        i04Var.appendText(readStacktrace(t));
    }

    @Override // defpackage.fvg
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean matchesSafely(T t) {
        return this.c.matches(t);
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        this.c.describeTo(i04Var);
    }
}
