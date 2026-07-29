package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class kh0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new kh0();

    public static final class a implements z2b<u12> {
        public static final a a = new a();
        public static final cg5 b = cg5.builder("window").withProperty(va0.builder().tag(1).build()).build();
        public static final cg5 c = cg5.builder("logSourceMetrics").withProperty(va0.builder().tag(2).build()).build();
        public static final cg5 d = cg5.builder("globalMetrics").withProperty(va0.builder().tag(3).build()).build();
        public static final cg5 e = cg5.builder("appNamespace").withProperty(va0.builder().tag(4).build()).build();

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(u12 u12Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, u12Var.getWindowInternal());
            a3bVar.add(c, u12Var.getLogSourceMetricsList());
            a3bVar.add(d, u12Var.getGlobalMetricsInternal());
            a3bVar.add(e, u12Var.getAppNamespace());
        }
    }

    public static final class b implements z2b<bv6> {
        public static final b a = new b();
        public static final cg5 b = cg5.builder("storageMetrics").withProperty(va0.builder().tag(1).build()).build();

        private b() {
        }

        @Override // defpackage.dt4
        public void encode(bv6 bv6Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, bv6Var.getStorageMetricsInternal());
        }
    }

    public static final class c implements z2b<w49> {
        public static final c a = new c();
        public static final cg5 b = cg5.builder("eventsDroppedCount").withProperty(va0.builder().tag(1).build()).build();
        public static final cg5 c = cg5.builder("reason").withProperty(va0.builder().tag(3).build()).build();

        private c() {
        }

        @Override // defpackage.dt4
        public void encode(w49 w49Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, w49Var.getEventsDroppedCount());
            a3bVar.add(c, w49Var.getReason());
        }
    }

    public static final class d implements z2b<j59> {
        public static final d a = new d();
        public static final cg5 b = cg5.builder("logSource").withProperty(va0.builder().tag(1).build()).build();
        public static final cg5 c = cg5.builder("logEventDropped").withProperty(va0.builder().tag(2).build()).build();

        private d() {
        }

        @Override // defpackage.dt4
        public void encode(j59 j59Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, j59Var.getLogSource());
            a3bVar.add(c, j59Var.getLogEventDroppedList());
        }
    }

    public static final class e implements z2b<wyc> {
        public static final e a = new e();
        public static final cg5 b = cg5.of("clientMetrics");

        private e() {
        }

        @Override // defpackage.dt4
        public void encode(wyc wycVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, wycVar.getClientMetrics());
        }
    }

    public static final class f implements z2b<aif> {
        public static final f a = new f();
        public static final cg5 b = cg5.builder("currentCacheSizeBytes").withProperty(va0.builder().tag(1).build()).build();
        public static final cg5 c = cg5.builder("maxCacheSizeBytes").withProperty(va0.builder().tag(2).build()).build();

        private f() {
        }

        @Override // defpackage.dt4
        public void encode(aif aifVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, aifVar.getCurrentCacheSizeBytes());
            a3bVar.add(c, aifVar.getMaxCacheSizeBytes());
        }
    }

    public static final class g implements z2b<xbg> {
        public static final g a = new g();
        public static final cg5 b = cg5.builder("startMs").withProperty(va0.builder().tag(1).build()).build();
        public static final cg5 c = cg5.builder("endMs").withProperty(va0.builder().tag(2).build()).build();

        private g() {
        }

        @Override // defpackage.dt4
        public void encode(xbg xbgVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, xbgVar.getStartMs());
            a3bVar.add(c, xbgVar.getEndMs());
        }
    }

    private kh0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        gt4Var.registerEncoder(wyc.class, e.a);
        gt4Var.registerEncoder(u12.class, a.a);
        gt4Var.registerEncoder(xbg.class, g.a);
        gt4Var.registerEncoder(j59.class, d.a);
        gt4Var.registerEncoder(w49.class, c.a);
        gt4Var.registerEncoder(bv6.class, b.a);
        gt4Var.registerEncoder(aif.class, f.a);
    }
}
