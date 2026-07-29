package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class jod {
    public static final int a = 1055;
    public static final nq6.h<m04.p, lod> b;
    public static final int c = 1053;
    public static final nq6.h<m04.v, List<tnd>> d;
    public static final int e = 1053;
    public static final nq6.h<m04.z, tnd> f;

    static {
        m04.p defaultInstance = m04.p.getDefaultInstance();
        lod defaultInstance2 = lod.getDefaultInstance();
        lod defaultInstance3 = lod.getDefaultInstance();
        kwh.b bVar = kwh.b.N;
        b = nq6.newSingularGeneratedExtension(defaultInstance, defaultInstance2, defaultInstance3, null, a, bVar, lod.class);
        d = nq6.newRepeatedGeneratedExtension(m04.v.getDefaultInstance(), tnd.getDefaultInstance(), null, 1053, bVar, false, tnd.class);
        f = nq6.newSingularGeneratedExtension(m04.z.getDefaultInstance(), tnd.getDefaultInstance(), tnd.getDefaultInstance(), null, 1053, bVar, tnd.class);
    }

    private jod() {
    }

    public static void registerAllExtensions(r75 r75Var) {
        r75Var.add((nq6.h<?, ?>) b);
        r75Var.add((nq6.h<?, ?>) d);
        r75Var.add((nq6.h<?, ?>) f);
    }
}
