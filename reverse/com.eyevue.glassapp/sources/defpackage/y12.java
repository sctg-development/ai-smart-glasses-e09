package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class y12 {
    public static final int a = 1051;
    public static final nq6.h<m04.d0, List<String>> b;
    public static final int c = 1049;
    public static final nq6.h<m04.l0, String> d;
    public static final int e = 1050;
    public static final nq6.h<m04.l0, String> f;

    static {
        m04.d0 defaultInstance = m04.d0.getDefaultInstance();
        kwh.b bVar = kwh.b.L;
        b = nq6.newRepeatedGeneratedExtension(defaultInstance, null, null, a, bVar, false, String.class);
        d = nq6.newSingularGeneratedExtension(m04.l0.getDefaultInstance(), "", null, null, 1049, bVar, String.class);
        f = nq6.newSingularGeneratedExtension(m04.l0.getDefaultInstance(), "", null, null, e, bVar, String.class);
    }

    private y12() {
    }

    public static void registerAllExtensions(r75 r75Var) {
        r75Var.add((nq6.h<?, ?>) b);
        r75Var.add((nq6.h<?, ?>) d);
        r75Var.add((nq6.h<?, ?>) f);
    }
}
