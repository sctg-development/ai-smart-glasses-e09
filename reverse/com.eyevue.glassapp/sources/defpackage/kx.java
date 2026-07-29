package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class kx {
    private kx() {
    }

    public static tw a(r98 r98Var, s99 s99Var) throws IOException {
        return new tw(parse(r98Var, s99Var, x92.a));
    }

    public static ex b(r98 r98Var, s99 s99Var) throws IOException {
        return new ex(parse(r98Var, s99Var, za4.a));
    }

    public static vw c(r98 r98Var, s99 s99Var, int i) throws IOException {
        return new vw(parse(r98Var, s99Var, new lw6(i)));
    }

    public static ww d(r98 r98Var, s99 s99Var) throws IOException {
        return new ww(parse(r98Var, s99Var, jv7.a));
    }

    public static ax e(r98 r98Var, s99 s99Var) throws IOException {
        return new ax(tf8.a(r98Var, s99Var, h9h.dpScale(), tjc.a, true));
    }

    public static bx f(r98 r98Var, s99 s99Var) throws IOException {
        return new bx((List<pf8<i4e>>) parse(r98Var, s99Var, j4e.a));
    }

    public static cx g(r98 r98Var, s99 s99Var) throws IOException {
        return new cx(parse(r98Var, h9h.dpScale(), s99Var, rpe.a));
    }

    private static <T> List<pf8<T>> parse(r98 r98Var, s99 s99Var, vah<T> vahVar) throws IOException {
        return tf8.a(r98Var, s99Var, 1.0f, vahVar, false);
    }

    public static uw parseFloat(r98 r98Var, s99 s99Var) throws IOException {
        return parseFloat(r98Var, s99Var, true);
    }

    private static <T> List<pf8<T>> parse(r98 r98Var, float f, s99 s99Var, vah<T> vahVar) throws IOException {
        return tf8.a(r98Var, s99Var, f, vahVar, false);
    }

    public static uw parseFloat(r98 r98Var, s99 s99Var, boolean z) throws IOException {
        return new uw(parse(r98Var, z ? h9h.dpScale() : 1.0f, s99Var, ft5.a));
    }
}
