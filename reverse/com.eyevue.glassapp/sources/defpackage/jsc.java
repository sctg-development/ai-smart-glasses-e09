package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.k;
import androidx.media3.exoplayer.s;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jsc extends tyh {
    public static final String q1 = "PreloadMediaSource";
    public static final long r1 = 100;
    public final d N;
    public final dhg Q;
    public final xn0 X;
    public final s[] Y;
    public final gn Z;
    public final Handler g1;
    public final Handler h1;
    public boolean i1;
    public boolean j1;
    public long k1;

    @l1b
    public gcg l1;

    @l1b
    public Pair<dsc, c> m1;

    @l1b
    public Pair<dsc, q8a.b> n1;
    public boolean o1;
    public boolean p1;

    public static final class b implements q8a.a {
        public final q8a.a c;
        public final Looper d;
        public final gn e;
        public final dhg f;
        public final xn0 g;
        public final s[] h;
        public final d i;

        public b(q8a.a aVar, d dVar, dhg dhgVar, xn0 xn0Var, s[] sVarArr, gn gnVar, Looper looper) {
            this.c = aVar;
            this.i = dVar;
            this.f = dhgVar;
            this.g = xn0Var;
            this.h = (s[]) Arrays.copyOf(sVarArr, sVarArr.length);
            this.e = gnVar;
            this.d = looper;
        }

        @Override // q8a.a
        public int[] getSupportedTypes() {
            return this.c.getSupportedTypes();
        }

        @Override // q8a.a
        public jsc createMediaSource(h1a h1aVar) {
            return new jsc(this.c.createMediaSource(h1aVar), this.i, this.f, this.g, this.h, this.e, this.d);
        }

        @Override // q8a.a
        public b setCmcdConfigurationFactory(u32.c cVar) {
            this.c.setCmcdConfigurationFactory(cVar);
            return this;
        }

        @Override // q8a.a
        public b setDrmSessionManagerProvider(yj4 yj4Var) {
            this.c.setDrmSessionManagerProvider(yj4Var);
            return this;
        }

        @Override // q8a.a
        public b setLoadErrorHandlingPolicy(ez8 ez8Var) {
            this.c.setLoadErrorHandlingPolicy(ez8Var);
            return this;
        }

        public jsc createMediaSource(q8a q8aVar) {
            return new jsc(q8aVar, this.i, this.f, this.g, this.h, this.e, this.d);
        }
    }

    public static class c {
        public final q8a.b a;
        public final Long b;

        public c(q8a.b bVar, long j) {
            this.a = bVar;
            this.b = Long.valueOf(j);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return jsc.mediaPeriodIdEqualsWithoutWindowSequenceNumber(this.a, cVar.a) && this.b.equals(cVar.b);
        }

        public int hashCode() {
            int iHashCode = (527 + this.a.a.hashCode()) * 31;
            q8a.b bVar = this.a;
            return ((((((iHashCode + bVar.b) * 31) + bVar.c) * 31) + bVar.e) * 31) + this.b.intValue();
        }
    }

    public interface d {
        boolean onContinueLoadingRequested(jsc jscVar, long j);

        default void onLoadedToTheEndOfSource(jsc jscVar) {
        }

        void onPreloadError(bsc bscVar, jsc jscVar);

        boolean onSourcePrepared(jsc jscVar);

        boolean onTracksSelected(jsc jscVar);

        void onUsedByPlayer(jsc jscVar);
    }

    public class e implements o4a.a {
        public final long a;
        public boolean b;

        public e(long j) {
            this.a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onContinueLoadingRequested$1(o4a o4aVar) {
            if (jsc.this.isUsedByPlayer()) {
                return;
            }
            dsc dscVar = (dsc) o4aVar;
            if (this.b) {
                long bufferedPositionUs = o4aVar.getBufferedPositionUs();
                if (bufferedPositionUs == Long.MIN_VALUE) {
                    jsc.this.N.onLoadedToTheEndOfSource(jsc.this);
                    jsc.this.stopPreloading();
                    return;
                } else if (!jsc.this.N.onContinueLoadingRequested(jsc.this, bufferedPositionUs - this.a)) {
                    jsc.this.stopPreloading();
                    return;
                }
            }
            dscVar.continueLoading(new k.b().setPlaybackPositionUs(this.a).build());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepared$0(o4a o4aVar) {
            ehg ehgVarSelectTracks;
            if (jsc.this.isUsedByPlayer()) {
                return;
            }
            dsc dscVar = (dsc) o4aVar;
            try {
                ehgVarSelectTracks = jsc.this.Q.selectTracks(jsc.this.Y, dscVar.getTrackGroups(), ((c) ((Pair) r80.checkNotNull(jsc.this.m1)).second).a, (gcg) r80.checkNotNull(jsc.this.l1));
            } catch (p15 e) {
                q49.e(jsc.q1, "Failed to select tracks", e);
                ehgVarSelectTracks = null;
            }
            if (ehgVarSelectTracks == null) {
                jsc.this.stopPreloading();
                return;
            }
            dscVar.selectTracksForPreloading(ehgVarSelectTracks.c, this.a);
            if (jsc.this.N.onTracksSelected(jsc.this)) {
                dscVar.continueLoading(new k.b().setPlaybackPositionUs(this.a).build());
            } else {
                jsc.this.stopPreloading();
            }
        }

        @Override // o4a.a
        public void onPrepared(final o4a o4aVar) {
            this.b = true;
            jsc.this.g1.post(new Runnable() { // from class: ksc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPrepared$0(o4aVar);
                }
            });
        }

        @Override // bge.a
        public void onContinueLoadingRequested(final o4a o4aVar) {
            jsc.this.g1.post(new Runnable() { // from class: lsc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onContinueLoadingRequested$1(o4aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForPreloadError() {
        try {
            maybeThrowSourceInfoRefreshError();
            Pair<dsc, c> pair = this.m1;
            if (pair != null) {
                dsc dscVar = (dsc) pair.first;
                if (dscVar.b) {
                    dscVar.maybeThrowStreamError();
                } else {
                    dscVar.maybeThrowPrepareError();
                }
            }
            this.g1.postDelayed(new Runnable() { // from class: gsc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.checkForPreloadError();
                }
            }, 100L);
        } catch (IOException e2) {
            this.N.onPreloadError(new bsc(getMediaItem(), null, e2), this);
            stopPreloading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUsedByPlayer() {
        return k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clear$1() {
        Pair<dsc, c> pair = this.m1;
        if (pair != null) {
            this.L.releasePeriod(((dsc) pair.first).a);
            this.m1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChildSourceInfoRefreshed$2(gcg gcgVar) {
        if (isUsedByPlayer() || this.o1) {
            return;
        }
        this.o1 = true;
        if (!this.N.onSourcePrepared(this)) {
            stopPreloading();
        } else {
            Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(new gcg.d(), new gcg.b(), 0, this.k1);
            createPeriod(new q8a.b(periodPositionUs.first), this.Z, ((Long) periodPositionUs.second).longValue()).preload(new e(((Long) periodPositionUs.second).longValue()), ((Long) periodPositionUs.second).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preload$0(long j) {
        this.i1 = true;
        this.k1 = j;
        this.o1 = false;
        if (isUsedByPlayer()) {
            onUsedByPlayer();
            return;
        }
        n(uic.d);
        l(this.X.getTransferListener());
        checkForPreloadError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releasePreloadMediaSource$3() {
        this.i1 = false;
        this.k1 = ij1.b;
        this.o1 = false;
        Pair<dsc, c> pair = this.m1;
        if (pair != null) {
            this.L.releasePeriod(((dsc) pair.first).a);
            this.m1 = null;
        }
        releaseSourceInternal();
        this.g1.removeCallbacksAndMessages(null);
        this.h1.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean mediaPeriodIdEqualsWithoutWindowSequenceNumber(q8a.b bVar, q8a.b bVar2) {
        return bVar.a.equals(bVar2.a) && bVar.b == bVar2.b && bVar.c == bVar2.c && bVar.e == bVar2.e;
    }

    private void onUsedByPlayer() {
        this.N.onUsedByPlayer(this);
        stopPreloading();
        this.p1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPreloading() {
        this.g1.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.tyh
    public void F(final gcg gcgVar) {
        this.l1 = gcgVar;
        m(gcgVar);
        this.g1.post(new Runnable() { // from class: isc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onChildSourceInfoRefreshed$2(gcgVar);
            }
        });
    }

    public void clear() {
        x8h.postOrRun(this.g1, new Runnable() { // from class: fsc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$clear$1();
            }
        });
    }

    public void preload(final long j) {
        this.g1.post(new Runnable() { // from class: hsc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$preload$0(j);
            }
        });
    }

    @Override // defpackage.tyh
    public void prepareSourceInternal() {
        r80.checkState(Looper.myLooper() == this.g1.getLooper());
        if (isUsedByPlayer() && !this.p1) {
            onUsedByPlayer();
        }
        gcg gcgVar = this.l1;
        if (gcgVar != null) {
            F(gcgVar);
        } else {
            if (this.j1) {
                return;
            }
            this.j1 = true;
            H();
        }
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        dsc dscVar = (dsc) o4aVar;
        Pair<dsc, c> pair = this.m1;
        if (pair == null || dscVar != ((Pair) r80.checkNotNull(pair)).first) {
            Pair<dsc, q8a.b> pair2 = this.n1;
            if (pair2 != null && dscVar == ((Pair) r80.checkNotNull(pair2)).first) {
                this.n1 = null;
            }
        } else {
            this.m1 = null;
        }
        this.L.releasePeriod(dscVar.a);
    }

    public void releasePreloadMediaSource() {
        this.h1.post(new Runnable() { // from class: esc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releasePreloadMediaSource$3();
            }
        });
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        if (isUsedByPlayer()) {
            return;
        }
        this.p1 = false;
        if (this.i1) {
            return;
        }
        this.l1 = null;
        this.j1 = false;
        super.releaseSourceInternal();
    }

    @Override // defpackage.tyh
    public q8a.b z(q8a.b bVar) {
        Pair<dsc, q8a.b> pair = this.n1;
        return (pair == null || !mediaPeriodIdEqualsWithoutWindowSequenceNumber(bVar, (q8a.b) ((Pair) r80.checkNotNull(pair)).second)) ? bVar : (q8a.b) ((Pair) r80.checkNotNull(this.n1)).second;
    }

    private jsc(q8a q8aVar, d dVar, dhg dhgVar, xn0 xn0Var, s[] sVarArr, gn gnVar, Looper looper) {
        super(q8aVar);
        this.N = dVar;
        this.Q = dhgVar;
        this.X = xn0Var;
        this.Y = sVarArr;
        this.Z = gnVar;
        this.g1 = x8h.createHandler(looper, null);
        this.h1 = x8h.createHandler(looper, null);
        this.k1 = ij1.b;
    }

    @Override // defpackage.tyh, defpackage.q8a
    public dsc createPeriod(q8a.b bVar, gn gnVar, long j) {
        c cVar = new c(bVar, j);
        Pair<dsc, c> pair = this.m1;
        if (pair != null && cVar.equals(pair.second)) {
            dsc dscVar = (dsc) ((Pair) r80.checkNotNull(this.m1)).first;
            if (isUsedByPlayer()) {
                this.m1 = null;
                this.n1 = new Pair<>(dscVar, bVar);
            }
            return dscVar;
        }
        Pair<dsc, c> pair2 = this.m1;
        if (pair2 != null) {
            this.L.releasePeriod(((dsc) ((Pair) r80.checkNotNull(pair2)).first).a);
            this.m1 = null;
        }
        dsc dscVar2 = new dsc(this.L.createPeriod(bVar, gnVar, j));
        if (!isUsedByPlayer()) {
            this.m1 = new Pair<>(dscVar2, cVar);
        }
        return dscVar2;
    }
}
