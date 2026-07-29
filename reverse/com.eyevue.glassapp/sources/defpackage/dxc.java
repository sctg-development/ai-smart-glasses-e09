package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class dxc extends dq0 implements cxc.c {
    public static final int l1 = 1048576;
    public final hg3.a C;
    public final xwc.a F;
    public final wj4 H;
    public final ez8 L;
    public final int M;
    public final int N;

    @l1b
    public final androidx.media3.common.a Q;

    @l1b
    public final qqf<wfd> X;
    public boolean Y;
    public long Z;
    public boolean g1;
    public boolean h1;

    @l1b
    public zmg i1;

    @k07("this")
    public h1a j1;

    @l1b
    public c k1;

    public class a extends zh6 {
        public a(gcg gcgVar) {
            super(gcgVar);
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            super.getPeriod(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            super.getWindow(i, dVar, j);
            dVar.k = true;
            return dVar;
        }
    }

    public static final class b implements z8a {
        public final hg3.a c;
        public xwc.a d;
        public yj4 e;
        public ez8 f;
        public int g;

        @l1b
        public qqf<wfd> h;
        public int i;

        @l1b
        public androidx.media3.common.a j;

        public b(hg3.a aVar) {
            this(aVar, new qp3());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ xwc lambda$new$0(u85 u85Var, uic uicVar) {
            return new sg1(u85Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ wfd lambda$setDownloadExecutor$1(qqf qqfVar, qu2 qu2Var) {
            return wfd.from((Executor) qqfVar.get(), qu2Var);
        }

        @vn1
        public b c(int i, androidx.media3.common.a aVar) {
            this.i = i;
            this.j = (androidx.media3.common.a) r80.checkNotNull(aVar);
            return this;
        }

        @Override // q8a.a
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @vn1
        public b setContinueLoadingCheckIntervalBytes(int i) {
            this.g = i;
            return this;
        }

        @vn1
        public <T extends Executor> b setDownloadExecutor(final qqf<T> qqfVar, final qu2<T> qu2Var) {
            setDownloadExecutor(new qqf() { // from class: fxc
                @Override // defpackage.qqf
                public final Object get() {
                    return dxc.b.lambda$setDownloadExecutor$1(qqfVar, qu2Var);
                }
            });
            return this;
        }

        public b(hg3.a aVar, final u85 u85Var) {
            this(aVar, new xwc.a() { // from class: exc
                @Override // xwc.a
                public final xwc createProgressiveMediaExtractor(uic uicVar) {
                    return dxc.b.lambda$new$0(u85Var, uicVar);
                }
            });
        }

        @Override // q8a.a
        public dxc createMediaSource(h1a h1aVar) {
            r80.checkNotNull(h1aVar.b);
            return new dxc(h1aVar, this.c, this.d, this.e.get(h1aVar), this.f, this.g, this.i, this.j, this.h, null);
        }

        @vn1
        public q8a.a setDownloadExecutor(qqf<wfd> qqfVar) {
            this.h = qqfVar;
            return this;
        }

        @Override // q8a.a
        @vn1
        public b setDrmSessionManagerProvider(yj4 yj4Var) {
            this.e = (yj4) r80.checkNotNull(yj4Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // q8a.a
        @vn1
        public b setLoadErrorHandlingPolicy(ez8 ez8Var) {
            this.f = (ez8) r80.checkNotNull(ez8Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(hg3.a aVar, xwc.a aVar2) {
            this(aVar, aVar2, new ip3(), new vq3(), 1048576);
        }

        public b(hg3.a aVar, xwc.a aVar2, yj4 yj4Var, ez8 ez8Var, int i) {
            this.c = aVar;
            this.d = aVar2;
            this.e = yj4Var;
            this.f = ez8Var;
            this.g = i;
        }
    }

    public interface c {
        void onSeekMap(q8a q8aVar, lbe lbeVar);
    }

    public /* synthetic */ dxc(h1a h1aVar, hg3.a aVar, xwc.a aVar2, wj4 wj4Var, ez8 ez8Var, int i, int i2, androidx.media3.common.a aVar3, qqf qqfVar, a aVar4) {
        this(h1aVar, aVar, aVar2, wj4Var, ez8Var, i, i2, aVar3, qqfVar);
    }

    private h1a.h getLocalConfiguration() {
        return (h1a.h) r80.checkNotNull(getMediaItem().b);
    }

    private void notifySourceInfoRefreshed() {
        gcg v1fVar = new v1f(this.Z, this.g1, false, this.h1, (Object) null, getMediaItem());
        if (this.Y) {
            v1fVar = new a(v1fVar);
        }
        m(v1fVar);
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        h1a.h localConfiguration = getLocalConfiguration();
        h1a.h hVar = h1aVar.b;
        return hVar != null && hVar.a.equals(localConfiguration.a) && hVar.j == localConfiguration.j && Objects.equals(hVar.f, localConfiguration.f);
    }

    public void clearListener() {
        this.k1 = null;
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        hg3 hg3VarCreateDataSource = this.C.createDataSource();
        zmg zmgVar = this.i1;
        if (zmgVar != null) {
            hg3VarCreateDataSource.addTransferListener(zmgVar);
        }
        h1a.h localConfiguration = getLocalConfiguration();
        Uri uri = localConfiguration.a;
        xwc xwcVarCreateProgressiveMediaExtractor = this.F.createProgressiveMediaExtractor(i());
        wj4 wj4Var = this.H;
        vj4.a aVarB = b(bVar);
        ez8 ez8Var = this.L;
        y8a.a aVarE = e(bVar);
        String str = localConfiguration.f;
        int i = this.M;
        int i2 = this.N;
        androidx.media3.common.a aVar = this.Q;
        long jMsToUs = x8h.msToUs(localConfiguration.j);
        qqf<wfd> qqfVar = this.X;
        return new cxc(uri, hg3VarCreateDataSource, xwcVarCreateProgressiveMediaExtractor, wj4Var, aVarB, ez8Var, aVarE, this, gnVar, str, i, i2, aVar, jMsToUs, qqfVar != null ? qqfVar.get() : null);
    }

    @Override // defpackage.q8a
    public synchronized h1a getMediaItem() {
        return this.j1;
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        this.i1 = zmgVar;
        this.H.setPlayer((Looper) r80.checkNotNull(Looper.myLooper()), i());
        this.H.prepare();
        notifySourceInfoRefreshed();
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // cxc.c
    public void onSourceInfoRefreshed(long j, lbe lbeVar, boolean z) {
        if (j == ij1.b) {
            j = this.Z;
        }
        boolean zIsSeekable = lbeVar.isSeekable();
        if (!this.Y && this.Z == j && this.g1 == zIsSeekable && this.h1 == z) {
            return;
        }
        this.Z = j;
        this.g1 = zIsSeekable;
        this.h1 = z;
        this.Y = false;
        notifySourceInfoRefreshed();
        c cVar = this.k1;
        if (cVar != null) {
            cVar.onSeekMap(this, lbeVar);
        }
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        ((cxc) o4aVar).release();
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
        this.H.release();
    }

    public void setListener(c cVar) {
        this.k1 = cVar;
    }

    @Override // defpackage.q8a
    public synchronized void updateMediaItem(h1a h1aVar) {
        this.j1 = h1aVar;
    }

    private dxc(h1a h1aVar, hg3.a aVar, xwc.a aVar2, wj4 wj4Var, ez8 ez8Var, int i, int i2, @l1b androidx.media3.common.a aVar3, @l1b qqf<wfd> qqfVar) {
        this.j1 = h1aVar;
        this.C = aVar;
        this.F = aVar2;
        this.H = wj4Var;
        this.L = ez8Var;
        this.M = i;
        this.Q = aVar3;
        this.N = i2;
        this.Y = true;
        this.Z = ij1.b;
        this.X = qqfVar;
    }
}
