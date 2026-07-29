package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class oh0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new oh0();

    public static final class a implements z2b<no> {
        public static final a a = new a();
        public static final cg5 b = cg5.of("packageName");
        public static final cg5 c = cg5.of("versionName");
        public static final cg5 d = cg5.of("appBuildVersion");
        public static final cg5 e = cg5.of("deviceManufacturer");
        public static final cg5 f = cg5.of("currentProcessDetails");
        public static final cg5 g = cg5.of("appProcessDetails");

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(no noVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, noVar.getPackageName());
            a3bVar.add(c, noVar.getVersionName());
            a3bVar.add(d, noVar.getAppBuildVersion());
            a3bVar.add(e, noVar.getDeviceManufacturer());
            a3bVar.add(f, noVar.getCurrentProcessDetails());
            a3bVar.add(g, noVar.getAppProcessDetails());
        }
    }

    public static final class b implements z2b<g40> {
        public static final b a = new b();
        public static final cg5 b = cg5.of("appId");
        public static final cg5 c = cg5.of("deviceModel");
        public static final cg5 d = cg5.of("sessionSdkVersion");
        public static final cg5 e = cg5.of("osVersion");
        public static final cg5 f = cg5.of("logEnvironment");
        public static final cg5 g = cg5.of("androidAppInfo");

        private b() {
        }

        @Override // defpackage.dt4
        public void encode(g40 g40Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, g40Var.getAppId());
            a3bVar.add(c, g40Var.getDeviceModel());
            a3bVar.add(d, g40Var.getSessionSdkVersion());
            a3bVar.add(e, g40Var.getOsVersion());
            a3bVar.add(f, g40Var.getLogEnvironment());
            a3bVar.add(g, g40Var.getAndroidAppInfo());
        }
    }

    public static final class c implements z2b<hf3> {
        public static final c a = new c();
        public static final cg5 b = cg5.of("performance");
        public static final cg5 c = cg5.of("crashlytics");
        public static final cg5 d = cg5.of("sessionSamplingRate");

        private c() {
        }

        @Override // defpackage.dt4
        public void encode(hf3 hf3Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, hf3Var.getPerformance());
            a3bVar.add(c, hf3Var.getCrashlytics());
            a3bVar.add(d, hf3Var.getSessionSamplingRate());
        }
    }

    public static final class d implements z2b<bvc> {
        public static final d a = new d();
        public static final cg5 b = cg5.of("processName");
        public static final cg5 c = cg5.of("pid");
        public static final cg5 d = cg5.of("importance");
        public static final cg5 e = cg5.of("defaultProcess");

        private d() {
        }

        @Override // defpackage.dt4
        public void encode(bvc bvcVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, bvcVar.getProcessName());
            a3bVar.add(c, bvcVar.getPid());
            a3bVar.add(d, bvcVar.getImportance());
            a3bVar.add(e, bvcVar.isDefaultProcess());
        }
    }

    public static final class e implements z2b<dme> {
        public static final e a = new e();
        public static final cg5 b = cg5.of("eventType");
        public static final cg5 c = cg5.of("sessionData");
        public static final cg5 d = cg5.of("applicationInfo");

        private e() {
        }

        @Override // defpackage.dt4
        public void encode(dme dmeVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, dmeVar.getEventType());
            a3bVar.add(c, dmeVar.getSessionData());
            a3bVar.add(d, dmeVar.getApplicationInfo());
        }
    }

    public static final class f implements z2b<mme> {
        public static final f a = new f();
        public static final cg5 b = cg5.of("sessionId");
        public static final cg5 c = cg5.of("firstSessionId");
        public static final cg5 d = cg5.of("sessionIndex");
        public static final cg5 e = cg5.of("eventTimestampUs");
        public static final cg5 f = cg5.of("dataCollectionStatus");
        public static final cg5 g = cg5.of("firebaseInstallationId");
        public static final cg5 h = cg5.of("firebaseAuthenticationToken");

        private f() {
        }

        @Override // defpackage.dt4
        public void encode(mme mmeVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, mmeVar.getSessionId());
            a3bVar.add(c, mmeVar.getFirstSessionId());
            a3bVar.add(d, mmeVar.getSessionIndex());
            a3bVar.add(e, mmeVar.getEventTimestampUs());
            a3bVar.add(f, mmeVar.getDataCollectionStatus());
            a3bVar.add(g, mmeVar.getFirebaseInstallationId());
            a3bVar.add(h, mmeVar.getFirebaseAuthenticationToken());
        }
    }

    private oh0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        gt4Var.registerEncoder(dme.class, e.a);
        gt4Var.registerEncoder(mme.class, f.a);
        gt4Var.registerEncoder(hf3.class, c.a);
        gt4Var.registerEncoder(g40.class, b.a);
        gt4Var.registerEncoder(no.class, a.a);
        gt4Var.registerEncoder(bvc.class, d.a);
    }
}
