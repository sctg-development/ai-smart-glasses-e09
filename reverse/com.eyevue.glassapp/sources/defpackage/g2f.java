package defpackage;

import android.net.Uri;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class g2f extends dq0 {
    public final qg3 C;
    public final hg3.a F;
    public final androidx.media3.common.a H;
    public final long L;
    public final ez8 M;
    public final boolean N;
    public final gcg Q;
    public final h1a X;

    @l1b
    public final qqf<wfd> Y;

    @l1b
    public zmg Z;

    public static final class b {
        public final hg3.a a;
        public ez8 b = new vq3();
        public boolean c = true;

        @l1b
        public Object d;

        @l1b
        public String e;

        @l1b
        public qqf<wfd> f;

        public b(hg3.a aVar) {
            this.a = (hg3.a) r80.checkNotNull(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ wfd lambda$setDownloadExecutor$0(qqf qqfVar, qu2 qu2Var) {
            return wfd.from((Executor) qqfVar.get(), qu2Var);
        }

        public g2f createMediaSource(h1a.k kVar, long j) {
            return new g2f(this.e, kVar, this.a, j, this.b, this.c, this.d, this.f);
        }

        @vn1
        public <T extends Executor> b setDownloadExecutor(final qqf<T> qqfVar, final qu2<T> qu2Var) {
            this.f = new qqf() { // from class: h2f
                @Override // defpackage.qqf
                public final Object get() {
                    return g2f.b.lambda$setDownloadExecutor$0(qqfVar, qu2Var);
                }
            };
            return this;
        }

        @vn1
        public b setLoadErrorHandlingPolicy(@l1b ez8 ez8Var) {
            if (ez8Var == null) {
                ez8Var = new vq3();
            }
            this.b = ez8Var;
            return this;
        }

        @vn1
        public b setTag(@l1b Object obj) {
            this.d = obj;
            return this;
        }

        @vn1
        @Deprecated
        public b setTrackId(@l1b String str) {
            this.e = str;
            return this;
        }

        @vn1
        public b setTreatLoadErrorsAsEndOfStream(boolean z) {
            this.c = z;
            return this;
        }
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        qg3 qg3Var = this.C;
        hg3.a aVar = this.F;
        zmg zmgVar = this.Z;
        androidx.media3.common.a aVar2 = this.H;
        long j2 = this.L;
        ez8 ez8Var = this.M;
        y8a.a aVarE = e(bVar);
        boolean z = this.N;
        qqf<wfd> qqfVar = this.Y;
        return new f2f(qg3Var, aVar, zmgVar, aVar2, j2, ez8Var, aVarE, z, qqfVar != null ? qqfVar.get() : null);
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        return this.X;
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        this.Z = zmgVar;
        m(this.Q);
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        ((f2f) o4aVar).release();
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
    }

    private g2f(@l1b String str, h1a.k kVar, hg3.a aVar, long j, ez8 ez8Var, boolean z, @l1b Object obj, @l1b qqf<wfd> qqfVar) {
        this.F = aVar;
        this.L = j;
        this.M = ez8Var;
        this.N = z;
        h1a h1aVarBuild = new h1a.c().setUri(Uri.EMPTY).setMediaId(kVar.a.toString()).setSubtitleConfigurations(qk7.of(kVar)).setTag(obj).build();
        this.X = h1aVarBuild;
        androidx.media3.common.a.b label = new androidx.media3.common.a.b().setSampleMimeType((String) tia.firstNonNull(kVar.b, hfa.r0)).setLanguage(kVar.c).setSelectionFlags(kVar.d).setRoleFlags(kVar.e).setLabel(kVar.f);
        String str2 = kVar.g;
        this.H = label.setId(str2 == null ? str : str2).build();
        this.C = new qg3.b().setUri(kVar.a).setFlags(1).build();
        this.Q = new v1f(j, true, false, false, (Object) null, h1aVarBuild);
        this.Y = qqfVar;
    }
}
