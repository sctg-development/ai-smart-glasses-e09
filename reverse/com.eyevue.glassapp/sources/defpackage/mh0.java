package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class mh0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new mh0();

    public static final class a implements z2b<esd> {
        public static final a a = new a();
        public static final cg5 b = cg5.of(esd.a);
        public static final cg5 c = cg5.of(esd.b);
        public static final cg5 d = cg5.of(esd.c);
        public static final cg5 e = cg5.of(esd.d);
        public static final cg5 f = cg5.of(esd.e);

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(esd esdVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, esdVar.getRolloutId());
            a3bVar.add(c, esdVar.getVariantId());
            a3bVar.add(d, esdVar.getParameterKey());
            a3bVar.add(e, esdVar.getParameterValue());
            a3bVar.add(f, esdVar.getTemplateVersion());
        }
    }

    private mh0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        a aVar = a.a;
        gt4Var.registerEncoder(esd.class, aVar);
        gt4Var.registerEncoder(yj0.class, aVar);
    }
}
