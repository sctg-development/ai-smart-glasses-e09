package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vh extends dn2<q8a.b> {
    public static final q8a.b o1 = new q8a.b(new Object());
    public final hi9 L;

    @l1b
    public final h1a.f M;
    public final q8a.a N;
    public final qh Q;
    public final eh X;
    public final qg3 Y;
    public final Object Z;
    public final Handler g1;
    public final gcg.b h1;
    public final boolean i1;

    @l1b
    public d j1;

    @l1b
    public gcg k1;

    @l1b
    public mf l1;
    public b[][] m1;

    @l1b
    public Handler n1;

    public static final class a extends IOException {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public static final int e = 3;
        public final int a;

        /* JADX INFO: renamed from: vh$a$a, reason: collision with other inner class name */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0737a {
        }

        private a(int i, Exception exc) {
            super(exc);
            this.a = i;
        }

        public static a createForAd(Exception exc) {
            return new a(0, exc);
        }

        public static a createForAdGroup(Exception exc, int i) {
            return new a(1, new IOException("Failed to load ad group " + i, exc));
        }

        public static a createForAllAds(Exception exc) {
            return new a(2, exc);
        }

        public static a createForUnexpected(RuntimeException runtimeException) {
            return new a(3, runtimeException);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            r80.checkState(this.a == 3);
            return (RuntimeException) r80.checkNotNull(getCause());
        }
    }

    public final class b {
        public final q8a.b a;
        public final List<gi9> b = new ArrayList();
        public h1a c;
        public q8a d;
        public gcg e;

        public b(q8a.b bVar) {
            this.a = bVar;
        }

        public o4a createMediaPeriod(q8a.b bVar, gn gnVar, long j) {
            gi9 gi9Var = new gi9(bVar, gnVar, j);
            this.b.add(gi9Var);
            q8a q8aVar = this.d;
            if (q8aVar != null) {
                gi9Var.setMediaSource(q8aVar);
                gi9Var.setPrepareListener(vh.this.new c((h1a) r80.checkNotNull(this.c)));
            }
            gcg gcgVar = this.e;
            if (gcgVar != null) {
                gi9Var.createPeriod(new q8a.b(gcgVar.getUidOfPeriod(0), bVar.d));
            }
            return gi9Var;
        }

        public long getDurationUs() {
            gcg gcgVar = this.e;
            return gcgVar == null ? ij1.b : gcgVar.getPeriod(0, vh.this.h1).getDurationUs();
        }

        public void handleSourceInfoRefresh(gcg gcgVar) {
            r80.checkArgument(gcgVar.getPeriodCount() == 1);
            if (this.e == null) {
                Object uidOfPeriod = gcgVar.getUidOfPeriod(0);
                for (int i = 0; i < this.b.size(); i++) {
                    gi9 gi9Var = this.b.get(i);
                    gi9Var.createPeriod(new q8a.b(uidOfPeriod, gi9Var.a.d));
                }
            }
            this.e = gcgVar;
        }

        public boolean hasMediaSource() {
            return this.d != null;
        }

        public void initializeWithMediaSource(q8a q8aVar, h1a h1aVar) {
            this.d = q8aVar;
            this.c = h1aVar;
            for (int i = 0; i < this.b.size(); i++) {
                gi9 gi9Var = this.b.get(i);
                gi9Var.setMediaSource(q8aVar);
                gi9Var.setPrepareListener(vh.this.new c(h1aVar));
            }
            vh.this.v(this.a, q8aVar);
        }

        public boolean isInactive() {
            return this.b.isEmpty();
        }

        public void release() {
            if (hasMediaSource()) {
                vh.this.w(this.a);
            }
        }

        public void releaseMediaPeriod(gi9 gi9Var) {
            this.b.remove(gi9Var);
            gi9Var.releasePeriod();
        }
    }

    public final class c implements gi9.a {
        public final h1a a;

        public c(h1a h1aVar) {
            this.a = h1aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepareComplete$0(q8a.b bVar) {
            vh.this.Q.handlePrepareComplete(vh.this, bVar.b, bVar.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepareError$1(q8a.b bVar, IOException iOException) {
            vh.this.Q.handlePrepareError(vh.this, bVar.b, bVar.c, iOException);
        }

        @Override // gi9.a
        public void onPrepareComplete(final q8a.b bVar) {
            vh.this.g1.post(new Runnable() { // from class: xh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPrepareComplete$0(bVar);
                }
            });
        }

        @Override // gi9.a
        public void onPrepareError(final q8a.b bVar, final IOException iOException) {
            vh.this.e(bVar).loadError(new fz8(fz8.getNewId(), new qg3(((h1a.h) r80.checkNotNull(this.a.b)).a), SystemClock.elapsedRealtime()), 6, (IOException) a.createForAd(iOException), true);
            vh.this.g1.post(new Runnable() { // from class: wh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPrepareError$1(bVar, iOException);
                }
            });
        }
    }

    public final class d implements qh.a {
        public final Handler a;
        public volatile boolean b;

        public d(Handler handler) {
            this.a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdPlaybackState$0(mf mfVar) {
            if (this.b) {
                return;
            }
            vh.this.onAdPlaybackState(mfVar);
        }

        @Override // qh.a
        public void onAdLoadError(a aVar, qg3 qg3Var) {
            if (this.b) {
                return;
            }
            vh.this.e(null).loadError(new fz8(fz8.getNewId(), qg3Var, SystemClock.elapsedRealtime()), 6, (IOException) aVar, true);
        }

        @Override // qh.a
        public void onAdPlaybackState(final mf mfVar) {
            if (this.b) {
                return;
            }
            this.a.post(new Runnable() { // from class: yh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAdPlaybackState$0(mfVar);
                }
            });
        }

        public void stop() {
            this.b = true;
            this.a.removeCallbacksAndMessages(null);
        }
    }

    public vh(q8a q8aVar, qg3 qg3Var, Object obj, q8a.a aVar, qh qhVar, eh ehVar) {
        this(q8aVar, qg3Var, obj, aVar, qhVar, ehVar, true);
    }

    private static int checkValidAdPlaybackStateUpdate(mf mfVar, mf mfVar2) {
        r80.checkState(mfVar.endsWithLivePostrollPlaceHolder() == mfVar2.endsWithLivePostrollPlaceHolder());
        int i = mfVar2.b - mfVar.b;
        r80.checkState(i >= 0);
        int i2 = mfVar2.e;
        while (i2 < mfVar.b) {
            mf.b adGroup = mfVar.getAdGroup(i2);
            if (adGroup.isLivePostrollPlaceholder()) {
                r80.checkState(i2 == mfVar.b - 1);
                break;
            }
            mf.b adGroup2 = mfVar2.getAdGroup(i2);
            r80.checkState(adGroup.b <= adGroup2.b);
            r80.checkState(adGroup.a == adGroup2.a);
            for (int i3 = 0; i3 < adGroup.b; i3++) {
                h1a h1aVar = adGroup.e[i3];
                if (h1aVar != null) {
                    r80.checkState(h1aVar.equals(adGroup2.e[i3]));
                }
            }
            i2++;
        }
        return i;
    }

    @wmd({"adPlaybackState"})
    private long[][] getAdDurationsUs() {
        boolean zEndsWithLivePostrollPlaceHolder = ((mf) r80.checkNotNull(this.l1)).endsWithLivePostrollPlaceHolder();
        int length = this.m1.length + (zEndsWithLivePostrollPlaceHolder ? 1 : 0);
        long[][] jArr = new long[length][];
        int i = 0;
        while (true) {
            b[][] bVarArr = this.m1;
            if (i >= bVarArr.length) {
                break;
            }
            jArr[i] = new long[bVarArr[i].length];
            int i2 = 0;
            while (true) {
                b[] bVarArr2 = this.m1[i];
                if (i2 < bVarArr2.length) {
                    b bVar = bVarArr2[i2];
                    jArr[i][i2] = bVar == null ? ij1.b : bVar.getDurationUs();
                    i2++;
                }
            }
            i++;
        }
        if (zEndsWithLivePostrollPlaceHolder) {
            jArr[length - 1] = new long[0];
        }
        return jArr;
    }

    @l1b
    private static h1a.b getAdsConfiguration(h1a h1aVar) {
        h1a.h hVar = h1aVar.b;
        if (hVar == null) {
            return null;
        }
        return hVar.d;
    }

    private static b[][] growAdMediaSourceHolderGrid(b[][] bVarArr, int i) {
        int length = bVarArr.length + i;
        b[][] bVarArr2 = new b[length][];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr.length);
        for (int length2 = bVarArr.length; length2 < length; length2++) {
            bVarArr2[length2] = new b[0];
        }
        return bVarArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChildSourceInfoRefreshed$2(gcg gcgVar) {
        boolean zHandleContentTimelineChanged = this.Q.handleContentTimelineChanged(this, gcgVar);
        r80.checkState((zHandleContentTimelineChanged && this.i1) ? false : true);
        if (zHandleContentTimelineChanged || this.i1) {
            return;
        }
        ((Handler) r80.checkNotNull(this.n1)).post(new Runnable() { // from class: sh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.maybeUpdateSourceInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareSourceInternal$0(d dVar) {
        this.Q.start(this, this.Y, this.Z, this.X, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseSourceInternal$1(d dVar) {
        this.Q.stop(this, dVar);
    }

    private void maybeUpdateAdMediaSources() {
        h1a h1aVarBuild;
        mf mfVar = this.l1;
        if (mfVar == null) {
            return;
        }
        for (int i = 0; i < this.m1.length; i++) {
            int i2 = 0;
            while (true) {
                b[] bVarArr = this.m1[i];
                if (i2 < bVarArr.length) {
                    b bVar = bVarArr[i2];
                    mf.b adGroup = mfVar.getAdGroup(i);
                    if (bVar != null && !bVar.hasMediaSource()) {
                        h1a[] h1aVarArr = adGroup.e;
                        if (i2 < h1aVarArr.length && (h1aVarBuild = h1aVarArr[i2]) != null) {
                            if (this.M != null) {
                                h1aVarBuild = h1aVarBuild.buildUpon().setDrmConfiguration(this.M).build();
                            }
                            bVar.initializeWithMediaSource(this.N.createMediaSource(h1aVarBuild), h1aVarBuild);
                        }
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeUpdateSourceInfo() {
        gcg gcgVar = this.k1;
        mf mfVar = this.l1;
        if (mfVar == null || gcgVar == null) {
            return;
        }
        if (mfVar.b == 0) {
            m(gcgVar);
        } else {
            this.l1 = mfVar.withAdDurationsUs(getAdDurationsUs());
            m(new u1f(gcgVar, this.l1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdPlaybackState(mf mfVar) {
        mf mfVar2 = this.l1;
        if (mfVar2 == null) {
            b[][] bVarArr = new b[mfVar.b - (mfVar.endsWithLivePostrollPlaceHolder() ? 1 : 0)][];
            this.m1 = bVarArr;
            Arrays.fill(bVarArr, new b[0]);
        } else {
            int iCheckValidAdPlaybackStateUpdate = checkValidAdPlaybackStateUpdate(mfVar2, mfVar);
            if (iCheckValidAdPlaybackStateUpdate > 0) {
                this.m1 = growAdMediaSourceHolderGrid(this.m1, iCheckValidAdPlaybackStateUpdate);
            }
        }
        this.l1 = mfVar;
        maybeUpdateAdMediaSources();
        maybeUpdateSourceInfo();
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public q8a.b r(q8a.b bVar, q8a.b bVar2) {
        return bVar.isAd() ? bVar : bVar2;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void lambda$prepareChildSource$0(q8a.b bVar, q8a q8aVar, final gcg gcgVar) {
        if (bVar.isAd()) {
            ((b) r80.checkNotNull(this.m1[bVar.b][bVar.c])).handleSourceInfoRefresh(gcgVar);
            maybeUpdateSourceInfo();
        } else {
            r80.checkArgument(gcgVar.getPeriodCount() == 1);
            this.k1 = gcgVar;
            this.g1.post(new Runnable() { // from class: th
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onChildSourceInfoRefreshed$2(gcgVar);
                }
            });
            if (this.i1) {
                maybeUpdateSourceInfo();
            }
        }
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return Objects.equals(getAdsConfiguration(getMediaItem()), getAdsConfiguration(h1aVar)) && this.L.canUpdateMediaItem(h1aVar);
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        if (((mf) r80.checkNotNull(this.l1)).b <= 0 || !bVar.isAd()) {
            gi9 gi9Var = new gi9(bVar, gnVar, j);
            gi9Var.setMediaSource(this.L);
            gi9Var.createPeriod(bVar);
            return gi9Var;
        }
        int i = bVar.b;
        int i2 = bVar.c;
        b[][] bVarArr = this.m1;
        b[] bVarArr2 = bVarArr[i];
        if (bVarArr2.length <= i2) {
            bVarArr[i] = (b[]) Arrays.copyOf(bVarArr2, i2 + 1);
        }
        b bVar2 = this.m1[i][i2];
        if (bVar2 == null) {
            bVar2 = new b(bVar);
            this.m1[i][i2] = bVar2;
            maybeUpdateAdMediaSources();
        }
        return bVar2.createMediaPeriod(bVar, gnVar, j);
    }

    public Object getAdsId() {
        return this.Z;
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        return this.L.getMediaItem();
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        super.l(zmgVar);
        Handler handlerCreateHandlerForCurrentLooper = x8h.createHandlerForCurrentLooper();
        this.n1 = handlerCreateHandlerForCurrentLooper;
        final d dVar = new d(handlerCreateHandlerForCurrentLooper);
        this.j1 = dVar;
        this.k1 = this.L.getTimeline();
        v(o1, this.L);
        this.g1.post(new Runnable() { // from class: rh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$prepareSourceInternal$0(dVar);
            }
        });
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        gi9 gi9Var = (gi9) o4aVar;
        q8a.b bVar = gi9Var.a;
        if (!bVar.isAd()) {
            gi9Var.releasePeriod();
            return;
        }
        b bVar2 = (b) r80.checkNotNull(this.m1[bVar.b][bVar.c]);
        bVar2.releaseMediaPeriod(gi9Var);
        if (bVar2.isInactive()) {
            bVar2.release();
            this.m1[bVar.b][bVar.c] = null;
        }
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        final d dVar = (d) r80.checkNotNull(this.j1);
        this.j1 = null;
        this.n1 = null;
        dVar.stop();
        this.k1 = null;
        this.l1 = null;
        this.m1 = new b[0][];
        this.g1.post(new Runnable() { // from class: uh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releaseSourceInternal$1(dVar);
            }
        });
    }

    @Override // defpackage.q8a
    public void updateMediaItem(h1a h1aVar) {
        this.L.updateMediaItem(h1aVar);
    }

    public vh(q8a q8aVar, qg3 qg3Var, Object obj, q8a.a aVar, qh qhVar, eh ehVar, boolean z) {
        this.i1 = z;
        this.L = new hi9(q8aVar, z);
        this.M = ((h1a.h) r80.checkNotNull(q8aVar.getMediaItem().b)).c;
        this.N = aVar;
        this.Q = qhVar;
        this.X = ehVar;
        this.Y = qg3Var;
        this.Z = obj;
        this.g1 = new Handler(Looper.getMainLooper());
        this.h1 = new gcg.b();
        this.m1 = new b[0][];
        qhVar.setSupportedContentTypes(aVar.getSupportedTypes());
    }
}
