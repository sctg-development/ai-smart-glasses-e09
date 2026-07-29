package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class xg0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new xg0();

    public static final class a implements z2b<dq> {
        public static final a a = new a();
        public static final cg5 b = cg5.of("sdkVersion");
        public static final cg5 c = cg5.of("model");
        public static final cg5 d = cg5.of(dr1.v);
        public static final cg5 e = cg5.of(dr1.w);
        public static final cg5 f = cg5.of(dr1.x);
        public static final cg5 g = cg5.of("osBuild");
        public static final cg5 h = cg5.of(dr1.z);
        public static final cg5 i = cg5.of(dr1.A);
        public static final cg5 j = cg5.of(dr1.B);
        public static final cg5 k = cg5.of(dr1.C);
        public static final cg5 l = cg5.of("mccMnc");
        public static final cg5 m = cg5.of("applicationBuild");

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(dq dqVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, dqVar.getSdkVersion());
            a3bVar.add(c, dqVar.getModel());
            a3bVar.add(d, dqVar.getHardware());
            a3bVar.add(e, dqVar.getDevice());
            a3bVar.add(f, dqVar.getProduct());
            a3bVar.add(g, dqVar.getOsBuild());
            a3bVar.add(h, dqVar.getManufacturer());
            a3bVar.add(i, dqVar.getFingerprint());
            a3bVar.add(j, dqVar.getLocale());
            a3bVar.add(k, dqVar.getCountry());
            a3bVar.add(l, dqVar.getMccMnc());
            a3bVar.add(m, dqVar.getApplicationBuild());
        }
    }

    public static final class b implements z2b<xu0> {
        public static final b a = new b();
        public static final cg5 b = cg5.of("logRequest");

        private b() {
        }

        @Override // defpackage.dt4
        public void encode(xu0 xu0Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, xu0Var.getLogRequests());
        }
    }

    public static final class c implements z2b<r12> {
        public static final c a = new c();
        public static final cg5 b = cg5.of("clientType");
        public static final cg5 c = cg5.of("androidClientInfo");

        private c() {
        }

        @Override // defpackage.dt4
        public void encode(r12 r12Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, r12Var.getClientType());
            a3bVar.add(c, r12Var.getAndroidClientInfo());
        }
    }

    public static final class d implements z2b<gj2> {
        public static final d a = new d();
        public static final cg5 b = cg5.of("privacyContext");
        public static final cg5 c = cg5.of("productIdOrigin");

        private d() {
        }

        @Override // defpackage.dt4
        public void encode(gj2 gj2Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, gj2Var.getPrivacyContext());
            a3bVar.add(c, gj2Var.getProductIdOrigin());
        }
    }

    public static final class e implements z2b<y45> {
        public static final e a = new e();
        public static final cg5 b = cg5.of("clearBlob");
        public static final cg5 c = cg5.of("encryptedBlob");

        private e() {
        }

        @Override // defpackage.dt4
        public void encode(y45 y45Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, y45Var.getClearBlob());
            a3bVar.add(c, y45Var.getEncryptedBlob());
        }
    }

    public static final class f implements z2b<c85> {
        public static final f a = new f();
        public static final cg5 b = cg5.of("originAssociatedProductId");

        private f() {
        }

        @Override // defpackage.dt4
        public void encode(c85 c85Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, c85Var.getOriginAssociatedProductId());
        }
    }

    public static final class g implements z2b<e85> {
        public static final g a = new g();
        public static final cg5 b = cg5.of("prequest");

        private g() {
        }

        @Override // defpackage.dt4
        public void encode(e85 e85Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, e85Var.getPrequest());
        }
    }

    public static final class h implements z2b<v49> {
        public static final h a = new h();
        public static final cg5 b = cg5.of("eventTimeMs");
        public static final cg5 c = cg5.of("eventCode");
        public static final cg5 d = cg5.of("complianceData");
        public static final cg5 e = cg5.of("eventUptimeMs");
        public static final cg5 f = cg5.of("sourceExtension");
        public static final cg5 g = cg5.of("sourceExtensionJsonProto3");
        public static final cg5 h = cg5.of("timezoneOffsetSeconds");
        public static final cg5 i = cg5.of("networkConnectionInfo");
        public static final cg5 j = cg5.of("experimentIds");

        private h() {
        }

        @Override // defpackage.dt4
        public void encode(v49 v49Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, v49Var.getEventTimeMs());
            a3bVar.add(c, v49Var.getEventCode());
            a3bVar.add(d, v49Var.getComplianceData());
            a3bVar.add(e, v49Var.getEventUptimeMs());
            a3bVar.add(f, v49Var.getSourceExtension());
            a3bVar.add(g, v49Var.getSourceExtensionJsonProto3());
            a3bVar.add(h, v49Var.getTimezoneOffsetSeconds());
            a3bVar.add(i, v49Var.getNetworkConnectionInfo());
            a3bVar.add(j, v49Var.getExperimentIds());
        }
    }

    public static final class i implements z2b<f59> {
        public static final i a = new i();
        public static final cg5 b = cg5.of("requestTimeMs");
        public static final cg5 c = cg5.of("requestUptimeMs");
        public static final cg5 d = cg5.of("clientInfo");
        public static final cg5 e = cg5.of("logSource");
        public static final cg5 f = cg5.of("logSourceName");
        public static final cg5 g = cg5.of("logEvent");
        public static final cg5 h = cg5.of("qosTier");

        private i() {
        }

        @Override // defpackage.dt4
        public void encode(f59 f59Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, f59Var.getRequestTimeMs());
            a3bVar.add(c, f59Var.getRequestUptimeMs());
            a3bVar.add(d, f59Var.getClientInfo());
            a3bVar.add(e, f59Var.getLogSource());
            a3bVar.add(f, f59Var.getLogSourceName());
            a3bVar.add(g, f59Var.getLogEvents());
            a3bVar.add(h, f59Var.getQosTier());
        }
    }

    public static final class j implements z2b<nua> {
        public static final j a = new j();
        public static final cg5 b = cg5.of("networkType");
        public static final cg5 c = cg5.of("mobileSubtype");

        private j() {
        }

        @Override // defpackage.dt4
        public void encode(nua nuaVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, nuaVar.getNetworkType());
            a3bVar.add(c, nuaVar.getMobileSubtype());
        }
    }

    private xg0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        b bVar = b.a;
        gt4Var.registerEncoder(xu0.class, bVar);
        gt4Var.registerEncoder(uh0.class, bVar);
        i iVar = i.a;
        gt4Var.registerEncoder(f59.class, iVar);
        gt4Var.registerEncoder(rj0.class, iVar);
        c cVar = c.a;
        gt4Var.registerEncoder(r12.class, cVar);
        gt4Var.registerEncoder(vh0.class, cVar);
        a aVar = a.a;
        gt4Var.registerEncoder(dq.class, aVar);
        gt4Var.registerEncoder(rh0.class, aVar);
        h hVar = h.a;
        gt4Var.registerEncoder(v49.class, hVar);
        gt4Var.registerEncoder(qj0.class, hVar);
        d dVar = d.a;
        gt4Var.registerEncoder(gj2.class, dVar);
        gt4Var.registerEncoder(wh0.class, dVar);
        g gVar = g.a;
        gt4Var.registerEncoder(e85.class, gVar);
        gt4Var.registerEncoder(fj0.class, gVar);
        f fVar = f.a;
        gt4Var.registerEncoder(c85.class, fVar);
        gt4Var.registerEncoder(ej0.class, fVar);
        j jVar = j.a;
        gt4Var.registerEncoder(nua.class, jVar);
        gt4Var.registerEncoder(tj0.class, jVar);
        e eVar = e.a;
        gt4Var.registerEncoder(y45.class, eVar);
        gt4Var.registerEncoder(dj0.class, eVar);
    }
}
