package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class lh0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new lh0();

    public static final class a implements z2b<fsd> {
        public static final a a = new a();
        public static final cg5 b = cg5.of(esd.a);
        public static final cg5 c = cg5.of(esd.c);
        public static final cg5 d = cg5.of(esd.d);
        public static final cg5 e = cg5.of(esd.b);
        public static final cg5 f = cg5.of(esd.e);

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(fsd fsdVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, fsdVar.getRolloutId());
            a3bVar.add(c, fsdVar.getParameterKey());
            a3bVar.add(d, fsdVar.getParameterValue());
            a3bVar.add(e, fsdVar.getVariantId());
            a3bVar.add(f, fsdVar.getTemplateVersion());
        }
    }

    private lh0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        a aVar = a.a;
        gt4Var.registerEncoder(fsd.class, aVar);
        gt4Var.registerEncoder(zj0.class, aVar);
    }
}
