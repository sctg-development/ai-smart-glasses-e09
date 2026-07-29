package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class hh0 implements uq2 {
    public static final int a = 2;
    public static final uq2 b = new hh0();

    public static final class a implements z2b<t33.a.AbstractC0664a> {
        public static final a a = new a();
        public static final cg5 b = cg5.of("arch");
        public static final cg5 c = cg5.of("libraryName");
        public static final cg5 d = cg5.of("buildId");

        private a() {
        }

        @Override // defpackage.dt4
        public void encode(t33.a.AbstractC0664a abstractC0664a, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0664a.getArch());
            a3bVar.add(c, abstractC0664a.getLibraryName());
            a3bVar.add(d, abstractC0664a.getBuildId());
        }
    }

    public static final class b implements z2b<t33.a> {
        public static final b a = new b();
        public static final cg5 b = cg5.of("pid");
        public static final cg5 c = cg5.of("processName");
        public static final cg5 d = cg5.of("reasonCode");
        public static final cg5 e = cg5.of("importance");
        public static final cg5 f = cg5.of("pss");
        public static final cg5 g = cg5.of("rss");
        public static final cg5 h = cg5.of("timestamp");
        public static final cg5 i = cg5.of("traceFile");
        public static final cg5 j = cg5.of("buildIdMappingForArch");

        private b() {
        }

        @Override // defpackage.dt4
        public void encode(t33.a aVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, aVar.getPid());
            a3bVar.add(c, aVar.getProcessName());
            a3bVar.add(d, aVar.getReasonCode());
            a3bVar.add(e, aVar.getImportance());
            a3bVar.add(f, aVar.getPss());
            a3bVar.add(g, aVar.getRss());
            a3bVar.add(h, aVar.getTimestamp());
            a3bVar.add(i, aVar.getTraceFile());
            a3bVar.add(j, aVar.getBuildIdMappingForArch());
        }
    }

    public static final class c implements z2b<t33.d> {
        public static final c a = new c();
        public static final cg5 b = cg5.of("key");
        public static final cg5 c = cg5.of("value");

        private c() {
        }

        @Override // defpackage.dt4
        public void encode(t33.d dVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, dVar.getKey());
            a3bVar.add(c, dVar.getValue());
        }
    }

    public static final class d implements z2b<t33> {
        public static final d a = new d();
        public static final cg5 b = cg5.of("sdkVersion");
        public static final cg5 c = cg5.of("gmpAppId");
        public static final cg5 d = cg5.of("platform");
        public static final cg5 e = cg5.of("installationUuid");
        public static final cg5 f = cg5.of("firebaseInstallationId");
        public static final cg5 g = cg5.of("firebaseAuthenticationToken");
        public static final cg5 h = cg5.of("appQualitySessionId");
        public static final cg5 i = cg5.of("buildVersion");
        public static final cg5 j = cg5.of("displayVersion");
        public static final cg5 k = cg5.of(hoe.b);
        public static final cg5 l = cg5.of("ndkPayload");
        public static final cg5 m = cg5.of("appExitInfo");

        private d() {
        }

        @Override // defpackage.dt4
        public void encode(t33 t33Var, a3b a3bVar) throws IOException {
            a3bVar.add(b, t33Var.getSdkVersion());
            a3bVar.add(c, t33Var.getGmpAppId());
            a3bVar.add(d, t33Var.getPlatform());
            a3bVar.add(e, t33Var.getInstallationUuid());
            a3bVar.add(f, t33Var.getFirebaseInstallationId());
            a3bVar.add(g, t33Var.getFirebaseAuthenticationToken());
            a3bVar.add(h, t33Var.getAppQualitySessionId());
            a3bVar.add(i, t33Var.getBuildVersion());
            a3bVar.add(j, t33Var.getDisplayVersion());
            a3bVar.add(k, t33Var.getSession());
            a3bVar.add(l, t33Var.getNdkPayload());
            a3bVar.add(m, t33Var.getAppExitInfo());
        }
    }

    public static final class e implements z2b<t33.e> {
        public static final e a = new e();
        public static final cg5 b = cg5.of("files");
        public static final cg5 c = cg5.of("orgId");

        private e() {
        }

        @Override // defpackage.dt4
        public void encode(t33.e eVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, eVar.getFiles());
            a3bVar.add(c, eVar.getOrgId());
        }
    }

    public static final class f implements z2b<t33.e.b> {
        public static final f a = new f();
        public static final cg5 b = cg5.of(MediaInformation.KEY_FILENAME);
        public static final cg5 c = cg5.of("contents");

        private f() {
        }

        @Override // defpackage.dt4
        public void encode(t33.e.b bVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, bVar.getFilename());
            a3bVar.add(c, bVar.getContents());
        }
    }

    public static final class g implements z2b<t33.f.a> {
        public static final g a = new g();
        public static final cg5 b = cg5.of("identifier");
        public static final cg5 c = cg5.of("version");
        public static final cg5 d = cg5.of("displayVersion");
        public static final cg5 e = cg5.of("organization");
        public static final cg5 f = cg5.of("installationUuid");
        public static final cg5 g = cg5.of("developmentPlatform");
        public static final cg5 h = cg5.of("developmentPlatformVersion");

        private g() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.a aVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, aVar.getIdentifier());
            a3bVar.add(c, aVar.getVersion());
            a3bVar.add(d, aVar.getDisplayVersion());
            a3bVar.add(e, aVar.getOrganization());
            a3bVar.add(f, aVar.getInstallationUuid());
            a3bVar.add(g, aVar.getDevelopmentPlatform());
            a3bVar.add(h, aVar.getDevelopmentPlatformVersion());
        }
    }

    public static final class h implements z2b<t33.f.a.b> {
        public static final h a = new h();
        public static final cg5 b = cg5.of("clsId");

        private h() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.a.b bVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, bVar.getClsId());
        }
    }

    public static final class i implements z2b<t33.f.c> {
        public static final i a = new i();
        public static final cg5 b = cg5.of("arch");
        public static final cg5 c = cg5.of("model");
        public static final cg5 d = cg5.of("cores");
        public static final cg5 e = cg5.of("ram");
        public static final cg5 f = cg5.of("diskSpace");
        public static final cg5 g = cg5.of("simulator");
        public static final cg5 h = cg5.of(androidx.media3.exoplayer.offline.a.n);
        public static final cg5 i = cg5.of(dr1.z);
        public static final cg5 j = cg5.of("modelClass");

        private i() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.c cVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, cVar.getArch());
            a3bVar.add(c, cVar.getModel());
            a3bVar.add(d, cVar.getCores());
            a3bVar.add(e, cVar.getRam());
            a3bVar.add(f, cVar.getDiskSpace());
            a3bVar.add(g, cVar.isSimulator());
            a3bVar.add(h, cVar.getState());
            a3bVar.add(i, cVar.getManufacturer());
            a3bVar.add(j, cVar.getModelClass());
        }
    }

    public static final class j implements z2b<t33.f> {
        public static final j a = new j();
        public static final cg5 b = cg5.of("generator");
        public static final cg5 c = cg5.of("identifier");
        public static final cg5 d = cg5.of("appQualitySessionId");
        public static final cg5 e = cg5.of("startedAt");
        public static final cg5 f = cg5.of("endedAt");
        public static final cg5 g = cg5.of("crashed");
        public static final cg5 h = cg5.of("app");
        public static final cg5 i = cg5.of("user");
        public static final cg5 j = cg5.of("os");
        public static final cg5 k = cg5.of(dr1.w);
        public static final cg5 l = cg5.of("events");
        public static final cg5 m = cg5.of("generatorType");

        private j() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f fVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, fVar.getGenerator());
            a3bVar.add(c, fVar.getIdentifierUtf8Bytes());
            a3bVar.add(d, fVar.getAppQualitySessionId());
            a3bVar.add(e, fVar.getStartedAt());
            a3bVar.add(f, fVar.getEndedAt());
            a3bVar.add(g, fVar.isCrashed());
            a3bVar.add(h, fVar.getApp());
            a3bVar.add(i, fVar.getUser());
            a3bVar.add(j, fVar.getOs());
            a3bVar.add(k, fVar.getDevice());
            a3bVar.add(l, fVar.getEvents());
            a3bVar.add(m, fVar.getGeneratorType());
        }
    }

    public static final class k implements z2b<t33.f.d.a> {
        public static final k a = new k();
        public static final cg5 b = cg5.of("execution");
        public static final cg5 c = cg5.of("customAttributes");
        public static final cg5 d = cg5.of("internalKeys");
        public static final cg5 e = cg5.of("background");
        public static final cg5 f = cg5.of("currentProcessDetails");
        public static final cg5 g = cg5.of("appProcessDetails");
        public static final cg5 h = cg5.of("uiOrientation");

        private k() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a aVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, aVar.getExecution());
            a3bVar.add(c, aVar.getCustomAttributes());
            a3bVar.add(d, aVar.getInternalKeys());
            a3bVar.add(e, aVar.getBackground());
            a3bVar.add(f, aVar.getCurrentProcessDetails());
            a3bVar.add(g, aVar.getAppProcessDetails());
            a3bVar.add(h, aVar.getUiOrientation());
        }
    }

    public static final class l implements z2b<t33.f.d.a.b.AbstractC0669a> {
        public static final l a = new l();
        public static final cg5 b = cg5.of("baseAddress");
        public static final cg5 c = cg5.of(MediaInformation.KEY_SIZE);
        public static final cg5 d = cg5.of("name");
        public static final cg5 e = cg5.of("uuid");

        private l() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b.AbstractC0669a abstractC0669a, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0669a.getBaseAddress());
            a3bVar.add(c, abstractC0669a.getSize());
            a3bVar.add(d, abstractC0669a.getName());
            a3bVar.add(e, abstractC0669a.getUuidUtf8Bytes());
        }
    }

    public static final class m implements z2b<t33.f.d.a.b> {
        public static final m a = new m();
        public static final cg5 b = cg5.of("threads");
        public static final cg5 c = cg5.of("exception");
        public static final cg5 d = cg5.of("appExitInfo");
        public static final cg5 e = cg5.of("signal");
        public static final cg5 f = cg5.of("binaries");

        private m() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b bVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, bVar.getThreads());
            a3bVar.add(c, bVar.getException());
            a3bVar.add(d, bVar.getAppExitInfo());
            a3bVar.add(e, bVar.getSignal());
            a3bVar.add(f, bVar.getBinaries());
        }
    }

    public static final class n implements z2b<t33.f.d.a.b.c> {
        public static final n a = new n();
        public static final cg5 b = cg5.of("type");
        public static final cg5 c = cg5.of("reason");
        public static final cg5 d = cg5.of("frames");
        public static final cg5 e = cg5.of("causedBy");
        public static final cg5 f = cg5.of("overflowCount");

        private n() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b.c cVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, cVar.getType());
            a3bVar.add(c, cVar.getReason());
            a3bVar.add(d, cVar.getFrames());
            a3bVar.add(e, cVar.getCausedBy());
            a3bVar.add(f, cVar.getOverflowCount());
        }
    }

    public static final class o implements z2b<t33.f.d.a.b.AbstractC0673d> {
        public static final o a = new o();
        public static final cg5 b = cg5.of("name");
        public static final cg5 c = cg5.of(ax4.e);
        public static final cg5 d = cg5.of(brb.c);

        private o() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b.AbstractC0673d abstractC0673d, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0673d.getName());
            a3bVar.add(c, abstractC0673d.getCode());
            a3bVar.add(d, abstractC0673d.getAddress());
        }
    }

    public static final class p implements z2b<t33.f.d.a.b.e> {
        public static final p a = new p();
        public static final cg5 b = cg5.of("name");
        public static final cg5 c = cg5.of("importance");
        public static final cg5 d = cg5.of("frames");

        private p() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b.e eVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, eVar.getName());
            a3bVar.add(c, eVar.getImportance());
            a3bVar.add(d, eVar.getFrames());
        }
    }

    public static final class q implements z2b<t33.f.d.a.b.e.AbstractC0676b> {
        public static final q a = new q();
        public static final cg5 b = cg5.of("pc");
        public static final cg5 c = cg5.of("symbol");
        public static final cg5 d = cg5.of("file");
        public static final cg5 e = cg5.of(svg.c.R);
        public static final cg5 f = cg5.of("importance");

        private q() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.b.e.AbstractC0676b abstractC0676b, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0676b.getPc());
            a3bVar.add(c, abstractC0676b.getSymbol());
            a3bVar.add(d, abstractC0676b.getFile());
            a3bVar.add(e, abstractC0676b.getOffset());
            a3bVar.add(f, abstractC0676b.getImportance());
        }
    }

    public static final class r implements z2b<t33.f.d.a.c> {
        public static final r a = new r();
        public static final cg5 b = cg5.of("processName");
        public static final cg5 c = cg5.of("pid");
        public static final cg5 d = cg5.of("importance");
        public static final cg5 e = cg5.of("defaultProcess");

        private r() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.a.c cVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, cVar.getProcessName());
            a3bVar.add(c, cVar.getPid());
            a3bVar.add(d, cVar.getImportance());
            a3bVar.add(e, cVar.isDefaultProcess());
        }
    }

    public static final class s implements z2b<t33.f.d.c> {
        public static final s a = new s();
        public static final cg5 b = cg5.of("batteryLevel");
        public static final cg5 c = cg5.of("batteryVelocity");
        public static final cg5 d = cg5.of("proximityOn");
        public static final cg5 e = cg5.of("orientation");
        public static final cg5 f = cg5.of("ramUsed");
        public static final cg5 g = cg5.of("diskUsed");

        private s() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.c cVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, cVar.getBatteryLevel());
            a3bVar.add(c, cVar.getBatteryVelocity());
            a3bVar.add(d, cVar.isProximityOn());
            a3bVar.add(e, cVar.getOrientation());
            a3bVar.add(f, cVar.getRamUsed());
            a3bVar.add(g, cVar.getDiskUsed());
        }
    }

    public static final class t implements z2b<t33.f.d> {
        public static final t a = new t();
        public static final cg5 b = cg5.of("timestamp");
        public static final cg5 c = cg5.of("type");
        public static final cg5 d = cg5.of("app");
        public static final cg5 e = cg5.of(dr1.w);
        public static final cg5 f = cg5.of("log");
        public static final cg5 g = cg5.of("rollouts");

        private t() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d dVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, dVar.getTimestamp());
            a3bVar.add(c, dVar.getType());
            a3bVar.add(d, dVar.getApp());
            a3bVar.add(e, dVar.getDevice());
            a3bVar.add(f, dVar.getLog());
            a3bVar.add(g, dVar.getRollouts());
        }
    }

    public static final class u implements z2b<t33.f.d.AbstractC0679d> {
        public static final u a = new u();
        public static final cg5 b = cg5.of("content");

        private u() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.AbstractC0679d abstractC0679d, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0679d.getContent());
        }
    }

    public static final class v implements z2b<t33.f.d.e> {
        public static final v a = new v();
        public static final cg5 b = cg5.of("rolloutVariant");
        public static final cg5 c = cg5.of(esd.c);
        public static final cg5 d = cg5.of(esd.d);
        public static final cg5 e = cg5.of(esd.e);

        private v() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.e eVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, eVar.getRolloutVariant());
            a3bVar.add(c, eVar.getParameterKey());
            a3bVar.add(d, eVar.getParameterValue());
            a3bVar.add(e, eVar.getTemplateVersion());
        }
    }

    public static final class w implements z2b<t33.f.d.e.b> {
        public static final w a = new w();
        public static final cg5 b = cg5.of(esd.a);
        public static final cg5 c = cg5.of(esd.b);

        private w() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.e.b bVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, bVar.getRolloutId());
            a3bVar.add(c, bVar.getVariantId());
        }
    }

    public static final class x implements z2b<t33.f.d.AbstractC0680f> {
        public static final x a = new x();
        public static final cg5 b = cg5.of("assignments");

        private x() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.d.AbstractC0680f abstractC0680f, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0680f.getRolloutAssignments());
        }
    }

    public static final class y implements z2b<t33.f.e> {
        public static final y a = new y();
        public static final cg5 b = cg5.of("platform");
        public static final cg5 c = cg5.of("version");
        public static final cg5 d = cg5.of("buildVersion");
        public static final cg5 e = cg5.of("jailbroken");

        private y() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.e eVar, a3b a3bVar) throws IOException {
            a3bVar.add(b, eVar.getPlatform());
            a3bVar.add(c, eVar.getVersion());
            a3bVar.add(d, eVar.getBuildVersion());
            a3bVar.add(e, eVar.isJailbroken());
        }
    }

    public static final class z implements z2b<t33.f.AbstractC0681f> {
        public static final z a = new z();
        public static final cg5 b = cg5.of("identifier");

        private z() {
        }

        @Override // defpackage.dt4
        public void encode(t33.f.AbstractC0681f abstractC0681f, a3b a3bVar) throws IOException {
            a3bVar.add(b, abstractC0681f.getIdentifier());
        }
    }

    private hh0() {
    }

    @Override // defpackage.uq2
    public void configure(gt4<?> gt4Var) {
        d dVar = d.a;
        gt4Var.registerEncoder(t33.class, dVar);
        gt4Var.registerEncoder(xh0.class, dVar);
        j jVar = j.a;
        gt4Var.registerEncoder(t33.f.class, jVar);
        gt4Var.registerEncoder(ei0.class, jVar);
        g gVar = g.a;
        gt4Var.registerEncoder(t33.f.a.class, gVar);
        gt4Var.registerEncoder(fi0.class, gVar);
        h hVar = h.a;
        gt4Var.registerEncoder(t33.f.a.b.class, hVar);
        gt4Var.registerEncoder(gi0.class, hVar);
        z zVar = z.a;
        gt4Var.registerEncoder(t33.f.AbstractC0681f.class, zVar);
        gt4Var.registerEncoder(xi0.class, zVar);
        y yVar = y.a;
        gt4Var.registerEncoder(t33.f.e.class, yVar);
        gt4Var.registerEncoder(wi0.class, yVar);
        i iVar = i.a;
        gt4Var.registerEncoder(t33.f.c.class, iVar);
        gt4Var.registerEncoder(hi0.class, iVar);
        t tVar = t.a;
        gt4Var.registerEncoder(t33.f.d.class, tVar);
        gt4Var.registerEncoder(ii0.class, tVar);
        k kVar = k.a;
        gt4Var.registerEncoder(t33.f.d.a.class, kVar);
        gt4Var.registerEncoder(ji0.class, kVar);
        m mVar = m.a;
        gt4Var.registerEncoder(t33.f.d.a.b.class, mVar);
        gt4Var.registerEncoder(ki0.class, mVar);
        p pVar = p.a;
        gt4Var.registerEncoder(t33.f.d.a.b.e.class, pVar);
        gt4Var.registerEncoder(oi0.class, pVar);
        q qVar = q.a;
        gt4Var.registerEncoder(t33.f.d.a.b.e.AbstractC0676b.class, qVar);
        gt4Var.registerEncoder(pi0.class, qVar);
        n nVar = n.a;
        gt4Var.registerEncoder(t33.f.d.a.b.c.class, nVar);
        gt4Var.registerEncoder(mi0.class, nVar);
        b bVar = b.a;
        gt4Var.registerEncoder(t33.a.class, bVar);
        gt4Var.registerEncoder(zh0.class, bVar);
        a aVar = a.a;
        gt4Var.registerEncoder(t33.a.AbstractC0664a.class, aVar);
        gt4Var.registerEncoder(ai0.class, aVar);
        o oVar = o.a;
        gt4Var.registerEncoder(t33.f.d.a.b.AbstractC0673d.class, oVar);
        gt4Var.registerEncoder(ni0.class, oVar);
        l lVar = l.a;
        gt4Var.registerEncoder(t33.f.d.a.b.AbstractC0669a.class, lVar);
        gt4Var.registerEncoder(li0.class, lVar);
        c cVar = c.a;
        gt4Var.registerEncoder(t33.d.class, cVar);
        gt4Var.registerEncoder(bi0.class, cVar);
        r rVar = r.a;
        gt4Var.registerEncoder(t33.f.d.a.c.class, rVar);
        gt4Var.registerEncoder(qi0.class, rVar);
        s sVar = s.a;
        gt4Var.registerEncoder(t33.f.d.c.class, sVar);
        gt4Var.registerEncoder(ri0.class, sVar);
        u uVar = u.a;
        gt4Var.registerEncoder(t33.f.d.AbstractC0679d.class, uVar);
        gt4Var.registerEncoder(si0.class, uVar);
        x xVar = x.a;
        gt4Var.registerEncoder(t33.f.d.AbstractC0680f.class, xVar);
        gt4Var.registerEncoder(vi0.class, xVar);
        v vVar = v.a;
        gt4Var.registerEncoder(t33.f.d.e.class, vVar);
        gt4Var.registerEncoder(ti0.class, vVar);
        w wVar = w.a;
        gt4Var.registerEncoder(t33.f.d.e.b.class, wVar);
        gt4Var.registerEncoder(ui0.class, wVar);
        e eVar = e.a;
        gt4Var.registerEncoder(t33.e.class, eVar);
        gt4Var.registerEncoder(ci0.class, eVar);
        f fVar = f.a;
        gt4Var.registerEncoder(t33.e.b.class, fVar);
        gt4Var.registerEncoder(di0.class, fVar);
    }
}
