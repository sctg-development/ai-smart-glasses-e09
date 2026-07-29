package defpackage;

import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class tke extends dq0 implements q8a.c, y8a, vj4 {
    public final q8a C;

    @l1b
    public final a M;

    @k07("this")
    @l1b
    public Handler N;

    @l1b
    public e Q;
    public final lw8<Pair<Long, Object>, e> F = n60.create();
    public uk7<Object, mf> X = uk7.of();
    public final y8a.a H = e(null);
    public final vj4.a L = b(null);

    public interface a {
        boolean onAdPlaybackStateUpdateRequested(gcg gcgVar);
    }

    public static final class b implements o4a {
        public boolean C;
        public final e a;
        public final q8a.b b;
        public final y8a.a c;
        public final vj4.a d;
        public o4a.a e;
        public long f;
        public boolean[] m = new boolean[0];

        public b(e eVar, q8a.b bVar, y8a.a aVar, vj4.a aVar2) {
            this.a = eVar;
            this.b = bVar;
            this.c = aVar;
            this.d = aVar2;
        }

        @Override // defpackage.o4a, defpackage.bge
        public boolean continueLoading(k kVar) {
            return this.a.continueLoading(this, kVar);
        }

        @Override // defpackage.o4a
        public void discardBuffer(long j, boolean z) {
            this.a.discardBuffer(this, j, z);
        }

        @Override // defpackage.o4a
        public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
            return this.a.getAdjustedSeekPositionUs(this, j, mbeVar);
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getBufferedPositionUs() {
            return this.a.getBufferedPositionUs(this);
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getNextLoadPositionUs() {
            return this.a.getNextLoadPositionUs(this);
        }

        @Override // defpackage.o4a
        public List<StreamKey> getStreamKeys(List<l45> list) {
            return this.a.getStreamKeys(list);
        }

        @Override // defpackage.o4a
        public pgg getTrackGroups() {
            return this.a.getTrackGroups();
        }

        @Override // defpackage.o4a, defpackage.bge
        public boolean isLoading() {
            return this.a.isLoading(this);
        }

        @Override // defpackage.o4a
        public void maybeThrowPrepareError() throws IOException {
            this.a.maybeThrowPrepareError();
        }

        public void onPrepared() {
            o4a.a aVar = this.e;
            if (aVar != null) {
                aVar.onPrepared(this);
            }
            this.C = true;
        }

        @Override // defpackage.o4a
        public void prepare(o4a.a aVar, long j) {
            this.e = aVar;
            this.a.prepare(this, j);
        }

        @Override // defpackage.o4a
        public long readDiscontinuity() {
            return this.a.readDiscontinuity(this);
        }

        @Override // defpackage.o4a, defpackage.bge
        public void reevaluateBuffer(long j) {
            this.a.reevaluateBuffer(this, j);
        }

        @Override // defpackage.o4a
        public long seekToUs(long j) {
            return this.a.seekToUs(this, j);
        }

        @Override // defpackage.o4a
        public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
            if (this.m.length == 0) {
                this.m = new boolean[y2eVarArr.length];
            }
            return this.a.selectTracks(this, l45VarArr, zArr, y2eVarArr, zArr2, j);
        }
    }

    public static final class c implements y2e {
        public final b a;
        public final int b;

        public c(b bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return this.a.a.isReady(this.b);
        }

        @Override // defpackage.y2e
        public void maybeThrowError() throws IOException {
            this.a.a.maybeThrowError(this.b);
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            b bVar = this.a;
            return bVar.a.readData(bVar, this.b, te6Var, ak3Var, i);
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            b bVar = this.a;
            return bVar.a.skipData(bVar, this.b, j);
        }
    }

    public static final class d extends zh6 {
        public final uk7<Object, mf> f;

        public d(gcg gcgVar, uk7<Object, mf> uk7Var) {
            super(gcgVar);
            r80.checkState(gcgVar.getWindowCount() == 1);
            gcg.b bVar = new gcg.b();
            for (int i = 0; i < gcgVar.getPeriodCount(); i++) {
                gcgVar.getPeriod(i, bVar, true);
                r80.checkState(uk7Var.containsKey(r80.checkNotNull(bVar.b)));
            }
            this.f = uk7Var;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            super.getPeriod(i, bVar, true);
            mf mfVar = (mf) r80.checkNotNull(this.f.get(bVar.b));
            long j = bVar.d;
            long mediaPeriodPositionUsForContent = j == ij1.b ? mfVar.d : uke.getMediaPeriodPositionUsForContent(j, -1, mfVar);
            gcg.b bVar2 = new gcg.b();
            long mediaPeriodPositionUsForContent2 = 0;
            for (int i2 = 0; i2 < i + 1; i2++) {
                this.e.getPeriod(i2, bVar2, true);
                mf mfVar2 = (mf) r80.checkNotNull(this.f.get(bVar2.b));
                if (i2 == 0) {
                    mediaPeriodPositionUsForContent2 = -uke.getMediaPeriodPositionUsForContent(-bVar2.getPositionInWindowUs(), -1, mfVar2);
                }
                if (i2 != i) {
                    mediaPeriodPositionUsForContent2 += uke.getMediaPeriodPositionUsForContent(bVar2.d, -1, mfVar2);
                }
            }
            bVar.set(bVar.a, bVar.b, bVar.c, mediaPeriodPositionUsForContent, mediaPeriodPositionUsForContent2, mfVar, bVar.f);
            return bVar;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            super.getWindow(i, dVar, j);
            gcg.b bVar = new gcg.b();
            mf mfVar = (mf) r80.checkNotNull(this.f.get(r80.checkNotNull(getPeriod(dVar.n, bVar, true).b)));
            long mediaPeriodPositionUsForContent = uke.getMediaPeriodPositionUsForContent(dVar.p, -1, mfVar);
            if (dVar.m == ij1.b) {
                long j2 = mfVar.d;
                if (j2 != ij1.b) {
                    dVar.m = j2 - mediaPeriodPositionUsForContent;
                }
            } else {
                gcg.b period = super.getPeriod(dVar.o, bVar, true);
                long j3 = period.e;
                mf mfVar2 = (mf) r80.checkNotNull(this.f.get(period.b));
                gcg.b period2 = getPeriod(dVar.o, bVar);
                dVar.m = period2.e + uke.getMediaPeriodPositionUsForContent(dVar.m - j3, -1, mfVar2);
            }
            dVar.p = mediaPeriodPositionUsForContent;
            return dVar;
        }
    }

    public static final class e implements o4a.a {
        public boolean C;
        public final o4a a;
        public final Object d;
        public mf e;

        @l1b
        public b f;
        public boolean m;
        public final List<b> b = new ArrayList();
        public final Map<Long, Pair<fz8, p1a>> c = new HashMap();
        public l45[] F = new l45[0];
        public y2e[] H = new y2e[0];
        public p1a[] L = new p1a[0];

        public e(o4a o4aVar, Object obj, mf mfVar) {
            this.a = o4aVar;
            this.d = obj;
            this.e = mfVar;
        }

        private int findMatchingStreamIndex(p1a p1aVar) {
            String str;
            if (p1aVar.c == null) {
                return -1;
            }
            int i = 0;
            while (true) {
                l45[] l45VarArr = this.F;
                if (i >= l45VarArr.length) {
                    return -1;
                }
                l45 l45Var = l45VarArr[i];
                if (l45Var != null) {
                    lgg trackGroup = l45Var.getTrackGroup();
                    boolean z = p1aVar.b == 0 && trackGroup.equals(getTrackGroups().get(0));
                    for (int i2 = 0; i2 < trackGroup.a; i2++) {
                        androidx.media3.common.a format = trackGroup.getFormat(i2);
                        if (format.equals(p1aVar.c) || (z && (str = format.a) != null && str.equals(p1aVar.c.a))) {
                            return i;
                        }
                    }
                }
                i++;
            }
        }

        private long getMediaPeriodPositionUsWithEndOfSourceHandling(b bVar, long j) {
            if (j == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long mediaPeriodPositionUs = uke.getMediaPeriodPositionUs(j, bVar.b, this.e);
            if (mediaPeriodPositionUs >= tke.getMediaPeriodEndPositionUs(bVar, this.e)) {
                return Long.MIN_VALUE;
            }
            return mediaPeriodPositionUs;
        }

        private long getStreamPositionUsWithNotYetStartedHandling(b bVar, long j) {
            long j2 = bVar.f;
            return j < j2 ? uke.getStreamPositionUs(j2, bVar.b, this.e) - (bVar.f - j) : uke.getStreamPositionUs(j, bVar.b, this.e);
        }

        private void maybeNotifyDownstreamFormatChanged(b bVar, int i) {
            p1a p1aVar;
            boolean[] zArr = bVar.m;
            if (zArr[i] || (p1aVar = this.L[i]) == null) {
                return;
            }
            zArr[i] = true;
            bVar.c.downstreamFormatChanged(tke.correctMediaLoadData(bVar, p1aVar, this.e));
        }

        public void add(b bVar) {
            this.b.add(bVar);
        }

        public boolean canReuseMediaPeriod(q8a.b bVar, long j) {
            b bVar2 = (b) e48.getLast(this.b);
            return uke.getStreamPositionUs(j, bVar, this.e) == uke.getStreamPositionUs(tke.getMediaPeriodEndPositionUs(bVar2, this.e), bVar2.b, this.e);
        }

        public boolean continueLoading(b bVar, k kVar) {
            b bVar2 = this.f;
            if (bVar2 != null && !bVar.equals(bVar2)) {
                for (Pair<fz8, p1a> pair : this.c.values()) {
                    bVar2.c.loadCompleted((fz8) pair.first, tke.correctMediaLoadData(bVar2, (p1a) pair.second, this.e));
                    bVar.c.loadStarted((fz8) pair.first, tke.correctMediaLoadData(bVar, (p1a) pair.second, this.e), 0);
                }
            }
            this.f = bVar;
            return this.a.continueLoading(kVar.buildUpon().setPlaybackPositionUs(getStreamPositionUsWithNotYetStartedHandling(bVar, kVar.a)).build());
        }

        public void discardBuffer(b bVar, long j, boolean z) {
            this.a.discardBuffer(uke.getStreamPositionUs(j, bVar.b, this.e), z);
        }

        public long getAdjustedSeekPositionUs(b bVar, long j, mbe mbeVar) {
            return uke.getMediaPeriodPositionUs(this.a.getAdjustedSeekPositionUs(uke.getStreamPositionUs(j, bVar.b, this.e), mbeVar), bVar.b, this.e);
        }

        public long getBufferedPositionUs(b bVar) {
            return getMediaPeriodPositionUsWithEndOfSourceHandling(bVar, this.a.getBufferedPositionUs());
        }

        @l1b
        public b getMediaPeriodForEvent(@l1b p1a p1aVar) {
            if (p1aVar == null || p1aVar.f == ij1.b) {
                return null;
            }
            for (int i = 0; i < this.b.size(); i++) {
                b bVar = this.b.get(i);
                if (bVar.C) {
                    long mediaPeriodPositionUs = uke.getMediaPeriodPositionUs(x8h.msToUs(p1aVar.f), bVar.b, this.e);
                    long mediaPeriodEndPositionUs = tke.getMediaPeriodEndPositionUs(bVar, this.e);
                    if (mediaPeriodPositionUs >= 0 && mediaPeriodPositionUs < mediaPeriodEndPositionUs) {
                        return bVar;
                    }
                }
            }
            return null;
        }

        public long getNextLoadPositionUs(b bVar) {
            return getMediaPeriodPositionUsWithEndOfSourceHandling(bVar, this.a.getNextLoadPositionUs());
        }

        public List<StreamKey> getStreamKeys(List<l45> list) {
            return this.a.getStreamKeys(list);
        }

        public pgg getTrackGroups() {
            return this.a.getTrackGroups();
        }

        public boolean isLoading(b bVar) {
            return bVar.equals(this.f) && this.a.isLoading();
        }

        public boolean isReady(int i) {
            return ((y2e) x8h.castNonNull(this.H[i])).isReady();
        }

        public boolean isUnused() {
            return this.b.isEmpty();
        }

        public void maybeThrowError(int i) throws IOException {
            ((y2e) x8h.castNonNull(this.H[i])).maybeThrowError();
        }

        public void maybeThrowPrepareError() throws IOException {
            this.a.maybeThrowPrepareError();
        }

        public void onDownstreamFormatChanged(b bVar, p1a p1aVar) {
            int iFindMatchingStreamIndex = findMatchingStreamIndex(p1aVar);
            if (iFindMatchingStreamIndex != -1) {
                this.L[iFindMatchingStreamIndex] = p1aVar;
                bVar.m[iFindMatchingStreamIndex] = true;
            }
        }

        public void onLoadFinished(fz8 fz8Var) {
            this.c.remove(Long.valueOf(fz8Var.a));
        }

        public void onLoadStarted(fz8 fz8Var, p1a p1aVar) {
            this.c.put(Long.valueOf(fz8Var.a), Pair.create(fz8Var, p1aVar));
        }

        @Override // o4a.a
        public void onPrepared(o4a o4aVar) {
            this.C = true;
            for (int i = 0; i < this.b.size(); i++) {
                this.b.get(i).onPrepared();
            }
        }

        public void prepare(b bVar, long j) {
            bVar.f = j;
            if (this.m) {
                if (this.C) {
                    bVar.onPrepared();
                }
            } else {
                this.m = true;
                this.a.prepare(this, uke.getStreamPositionUs(j, bVar.b, this.e));
            }
        }

        public int readData(b bVar, int i, te6 te6Var, ak3 ak3Var, int i2) {
            long bufferedPositionUs = getBufferedPositionUs(bVar);
            int data = ((y2e) x8h.castNonNull(this.H[i])).readData(te6Var, ak3Var, i2 | 5);
            long mediaPeriodPositionUsWithEndOfSourceHandling = getMediaPeriodPositionUsWithEndOfSourceHandling(bVar, ak3Var.f);
            if ((data == -4 && mediaPeriodPositionUsWithEndOfSourceHandling == Long.MIN_VALUE) || (data == -3 && bufferedPositionUs == Long.MIN_VALUE && !ak3Var.e)) {
                maybeNotifyDownstreamFormatChanged(bVar, i);
                ak3Var.clear();
                ak3Var.addFlag(4);
                return -4;
            }
            if (data == -4) {
                maybeNotifyDownstreamFormatChanged(bVar, i);
                ((y2e) x8h.castNonNull(this.H[i])).readData(te6Var, ak3Var, i2);
                ak3Var.f = mediaPeriodPositionUsWithEndOfSourceHandling;
            }
            return data;
        }

        public long readDiscontinuity(b bVar) {
            if (!bVar.equals(this.b.get(0))) {
                return ij1.b;
            }
            long discontinuity = this.a.readDiscontinuity();
            return discontinuity == ij1.b ? ij1.b : uke.getMediaPeriodPositionUs(discontinuity, bVar.b, this.e);
        }

        public void reevaluateBuffer(b bVar, long j) {
            this.a.reevaluateBuffer(getStreamPositionUsWithNotYetStartedHandling(bVar, j));
        }

        public void release(q8a q8aVar) {
            q8aVar.releasePeriod(this.a);
        }

        public void remove(b bVar) {
            if (bVar.equals(this.f)) {
                this.f = null;
                this.c.clear();
            }
            this.b.remove(bVar);
        }

        public long seekToUs(b bVar, long j) {
            return uke.getMediaPeriodPositionUs(this.a.seekToUs(uke.getStreamPositionUs(j, bVar.b, this.e)), bVar.b, this.e);
        }

        public long selectTracks(b bVar, l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
            bVar.f = j;
            if (!bVar.equals(this.b.get(0))) {
                for (int i = 0; i < l45VarArr.length; i++) {
                    l45 l45Var = l45VarArr[i];
                    boolean z = true;
                    if (l45Var != null) {
                        if (zArr[i] && y2eVarArr[i] != null) {
                            z = false;
                        }
                        zArr2[i] = z;
                        if (z) {
                            y2eVarArr[i] = Objects.equals(this.F[i], l45Var) ? new c(bVar, i) : new js4();
                        }
                    } else {
                        y2eVarArr[i] = null;
                        zArr2[i] = true;
                    }
                }
                return j;
            }
            this.F = (l45[]) Arrays.copyOf(l45VarArr, l45VarArr.length);
            long streamPositionUs = uke.getStreamPositionUs(j, bVar.b, this.e);
            y2e[] y2eVarArr2 = this.H;
            y2e[] y2eVarArr3 = y2eVarArr2.length == 0 ? new y2e[l45VarArr.length] : (y2e[]) Arrays.copyOf(y2eVarArr2, y2eVarArr2.length);
            long jSelectTracks = this.a.selectTracks(l45VarArr, zArr, y2eVarArr3, zArr2, streamPositionUs);
            this.H = (y2e[]) Arrays.copyOf(y2eVarArr3, y2eVarArr3.length);
            this.L = (p1a[]) Arrays.copyOf(this.L, y2eVarArr3.length);
            for (int i2 = 0; i2 < y2eVarArr3.length; i2++) {
                if (y2eVarArr3[i2] == null) {
                    y2eVarArr[i2] = null;
                    this.L[i2] = null;
                } else if (y2eVarArr[i2] == null || zArr2[i2]) {
                    y2eVarArr[i2] = new c(bVar, i2);
                    this.L[i2] = null;
                }
            }
            return uke.getMediaPeriodPositionUs(jSelectTracks, bVar.b, this.e);
        }

        public int skipData(b bVar, int i, long j) {
            return ((y2e) x8h.castNonNull(this.H[i])).skipData(uke.getStreamPositionUs(j, bVar.b, this.e));
        }

        public void updateAdPlaybackState(mf mfVar) {
            this.e = mfVar;
        }

        @Override // bge.a
        public void onContinueLoadingRequested(o4a o4aVar) {
            b bVar = this.f;
            if (bVar == null) {
                return;
            }
            ((o4a.a) r80.checkNotNull(bVar.e)).onContinueLoadingRequested(this.f);
        }
    }

    public tke(q8a q8aVar, @l1b a aVar) {
        this.C = q8aVar;
        this.M = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p1a correctMediaLoadData(b bVar, p1a p1aVar, mf mfVar) {
        return new p1a(p1aVar.a, p1aVar.b, p1aVar.c, p1aVar.d, p1aVar.e, correctMediaLoadDataPositionMs(p1aVar.f, bVar, mfVar), correctMediaLoadDataPositionMs(p1aVar.g, bVar, mfVar));
    }

    private static long correctMediaLoadDataPositionMs(long j, b bVar, mf mfVar) {
        if (j == ij1.b) {
            return ij1.b;
        }
        long jMsToUs = x8h.msToUs(j);
        q8a.b bVar2 = bVar.b;
        return x8h.usToMs(bVar2.isAd() ? uke.getMediaPeriodPositionUsForAd(jMsToUs, bVar2.b, bVar2.c, mfVar) : uke.getMediaPeriodPositionUsForContent(jMsToUs, -1, mfVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getMediaPeriodEndPositionUs(b bVar, mf mfVar) {
        q8a.b bVar2 = bVar.b;
        if (bVar2.isAd()) {
            mf.b adGroup = mfVar.getAdGroup(bVar2.b);
            if (adGroup.b == -1) {
                return 0L;
            }
            return adGroup.g[bVar2.c];
        }
        int i = bVar2.e;
        if (i == -1) {
            return Long.MAX_VALUE;
        }
        long j = mfVar.getAdGroup(i).a;
        if (j == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    @l1b
    private b getMediaPeriodForEvent(@l1b q8a.b bVar, @l1b p1a p1aVar, boolean z) {
        if (bVar == null) {
            return null;
        }
        List<e> list = this.F.get(new Pair<>(Long.valueOf(bVar.d), bVar.a));
        if (list.isEmpty()) {
            return null;
        }
        if (z) {
            e eVar = (e) e48.getLast(list);
            return eVar.f != null ? eVar.f : (b) e48.getLast(eVar.b);
        }
        for (int i = 0; i < list.size(); i++) {
            b mediaPeriodForEvent = list.get(i).getMediaPeriodForEvent(p1aVar);
            if (mediaPeriodForEvent != null) {
                return mediaPeriodForEvent;
            }
        }
        return (b) list.get(0).b.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAdPlaybackStates$0(uk7 uk7Var, gcg gcgVar) {
        mf mfVar;
        for (e eVar : this.F.values()) {
            mf mfVar2 = (mf) uk7Var.get(eVar.d);
            if (mfVar2 != null) {
                eVar.updateAdPlaybackState(mfVar2);
            }
        }
        e eVar2 = this.Q;
        if (eVar2 != null && (mfVar = (mf) uk7Var.get(eVar2.d)) != null) {
            this.Q.updateAdPlaybackState(mfVar);
        }
        this.X = uk7Var;
        m(new d(gcgVar, uk7Var));
    }

    private void releaseLastUsedMediaPeriod() {
        e eVar = this.Q;
        if (eVar != null) {
            eVar.release(this.C);
            this.Q = null;
        }
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return this.C.canUpdateMediaItem(h1aVar);
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        e eVar;
        Pair<Long, Object> pair = new Pair<>(Long.valueOf(bVar.d), bVar.a);
        e eVar2 = this.Q;
        boolean z = false;
        if (eVar2 != null) {
            if (eVar2.d.equals(bVar.a)) {
                eVar = this.Q;
                this.F.put(pair, eVar);
                z = true;
            } else {
                this.Q.release(this.C);
                eVar = null;
            }
            this.Q = null;
        } else {
            eVar = null;
        }
        if (eVar == null && ((eVar = (e) e48.getLast(this.F.get(pair), null)) == null || !eVar.canReuseMediaPeriod(bVar, j))) {
            mf mfVar = (mf) r80.checkNotNull(this.X.get(bVar.a));
            e eVar3 = new e(this.C.createPeriod(new q8a.b(bVar.a, bVar.d), gnVar, uke.getStreamPositionUs(j, bVar, mfVar)), bVar.a, mfVar);
            this.F.put(pair, eVar3);
            eVar = eVar3;
        }
        b bVar2 = new b(eVar, bVar, e(bVar), b(bVar));
        eVar.add(bVar2);
        if (z && eVar.F.length > 0) {
            bVar2.seekToUs(j);
        }
        return bVar2;
    }

    @Override // defpackage.dq0
    public void g() {
        releaseLastUsedMediaPeriod();
        this.C.disable(this);
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        return this.C.getMediaItem();
    }

    @Override // defpackage.dq0
    public void h() {
        this.C.enable(this);
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        Handler handlerCreateHandlerForCurrentLooper = x8h.createHandlerForCurrentLooper();
        synchronized (this) {
            this.N = handlerCreateHandlerForCurrentLooper;
        }
        this.C.addEventListener(handlerCreateHandlerForCurrentLooper, this);
        this.C.addDrmEventListener(handlerCreateHandlerForCurrentLooper, this);
        this.C.prepareSource(this, zmgVar, i());
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.C.maybeThrowSourceInfoRefreshError();
    }

    @Override // defpackage.y8a
    public void onDownstreamFormatChanged(int i, @l1b q8a.b bVar, p1a p1aVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, false);
        if (mediaPeriodForEvent == null) {
            this.H.downstreamFormatChanged(p1aVar);
        } else {
            mediaPeriodForEvent.a.onDownstreamFormatChanged(mediaPeriodForEvent, p1aVar);
            mediaPeriodForEvent.c.downstreamFormatChanged(correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))));
        }
    }

    @Override // defpackage.vj4
    public void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, false);
        if (mediaPeriodForEvent == null) {
            this.L.drmKeysLoaded();
        } else {
            mediaPeriodForEvent.d.drmKeysLoaded();
        }
    }

    @Override // defpackage.vj4
    public void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, false);
        if (mediaPeriodForEvent == null) {
            this.L.drmKeysRemoved();
        } else {
            mediaPeriodForEvent.d.drmKeysRemoved();
        }
    }

    @Override // defpackage.vj4
    public void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, false);
        if (mediaPeriodForEvent == null) {
            this.L.drmKeysRestored();
        } else {
            mediaPeriodForEvent.d.drmKeysRestored();
        }
    }

    @Override // defpackage.vj4
    public void onDrmSessionAcquired(int i, @l1b q8a.b bVar, int i2) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, true);
        if (mediaPeriodForEvent == null) {
            this.L.drmSessionAcquired(i2);
        } else {
            mediaPeriodForEvent.d.drmSessionAcquired(i2);
        }
    }

    @Override // defpackage.vj4
    public void onDrmSessionManagerError(int i, @l1b q8a.b bVar, Exception exc) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, false);
        if (mediaPeriodForEvent == null) {
            this.L.drmSessionManagerError(exc);
        } else {
            mediaPeriodForEvent.d.drmSessionManagerError(exc);
        }
    }

    @Override // defpackage.vj4
    public void onDrmSessionReleased(int i, @l1b q8a.b bVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, null, false);
        if (mediaPeriodForEvent == null) {
            this.L.drmSessionReleased();
        } else {
            mediaPeriodForEvent.d.drmSessionReleased();
        }
    }

    @Override // defpackage.y8a
    public void onLoadCanceled(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, true);
        if (mediaPeriodForEvent == null) {
            this.H.loadCanceled(fz8Var, p1aVar);
        } else {
            mediaPeriodForEvent.a.onLoadFinished(fz8Var);
            mediaPeriodForEvent.c.loadCanceled(fz8Var, correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))));
        }
    }

    @Override // defpackage.y8a
    public void onLoadCompleted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, true);
        if (mediaPeriodForEvent == null) {
            this.H.loadCompleted(fz8Var, p1aVar);
        } else {
            mediaPeriodForEvent.a.onLoadFinished(fz8Var);
            mediaPeriodForEvent.c.loadCompleted(fz8Var, correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))));
        }
    }

    @Override // defpackage.y8a
    public void onLoadError(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, true);
        if (mediaPeriodForEvent == null) {
            this.H.loadError(fz8Var, p1aVar, iOException, z);
            return;
        }
        if (z) {
            mediaPeriodForEvent.a.onLoadFinished(fz8Var);
        }
        mediaPeriodForEvent.c.loadError(fz8Var, correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))), iOException, z);
    }

    @Override // defpackage.y8a
    public void onLoadStarted(int i, @l1b q8a.b bVar, fz8 fz8Var, p1a p1aVar, int i2) {
        if (i2 == 0) {
            b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, true);
            if (mediaPeriodForEvent == null) {
                this.H.loadStarted(fz8Var, p1aVar, 0);
            } else {
                mediaPeriodForEvent.a.onLoadStarted(fz8Var, p1aVar);
                mediaPeriodForEvent.c.loadStarted(fz8Var, correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))), 0);
            }
        }
    }

    @Override // q8a.c
    public void onSourceInfoRefreshed(q8a q8aVar, gcg gcgVar) {
        a aVar = this.M;
        if ((aVar == null || !aVar.onAdPlaybackStateUpdateRequested(gcgVar)) && !this.X.isEmpty()) {
            m(new d(gcgVar, this.X));
        }
    }

    @Override // defpackage.y8a
    public void onUpstreamDiscarded(int i, q8a.b bVar, p1a p1aVar) {
        b mediaPeriodForEvent = getMediaPeriodForEvent(bVar, p1aVar, false);
        if (mediaPeriodForEvent == null) {
            this.H.upstreamDiscarded(p1aVar);
        } else {
            mediaPeriodForEvent.c.upstreamDiscarded(correctMediaLoadData(mediaPeriodForEvent, p1aVar, (mf) r80.checkNotNull(this.X.get(mediaPeriodForEvent.b.a))));
        }
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        b bVar = (b) o4aVar;
        bVar.a.remove(bVar);
        if (bVar.a.isUnused()) {
            this.F.remove(new Pair(Long.valueOf(bVar.b.d), bVar.b.a), bVar.a);
            if (this.F.isEmpty()) {
                this.Q = bVar.a;
            } else {
                bVar.a.release(this.C);
            }
        }
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
        releaseLastUsedMediaPeriod();
        synchronized (this) {
            this.N = null;
        }
        this.C.releaseSource(this);
        this.C.removeEventListener(this);
        this.C.removeDrmEventListener(this);
    }

    public void setAdPlaybackStates(final uk7<Object, mf> uk7Var, final gcg gcgVar) {
        r80.checkArgument(!uk7Var.isEmpty());
        Object objCheckNotNull = r80.checkNotNull(uk7Var.values().asList().get(0).a);
        i3h<Map.Entry<Object, mf>> it = uk7Var.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, mf> next = it.next();
            Object key = next.getKey();
            mf value = next.getValue();
            r80.checkArgument(Objects.equals(objCheckNotNull, value.a));
            mf mfVar = this.X.get(key);
            if (mfVar != null) {
                for (int i = value.e; i < value.b; i++) {
                    mf.b adGroup = value.getAdGroup(i);
                    r80.checkArgument(adGroup.j);
                    if (i < mfVar.b && uke.getAdCountInGroup(value, i) < uke.getAdCountInGroup(mfVar, i)) {
                        mf.b adGroup2 = value.getAdGroup(i + 1);
                        r80.checkArgument(adGroup.i + adGroup2.i == mfVar.getAdGroup(i).i);
                        r80.checkArgument(adGroup.a + adGroup.i == adGroup2.a);
                    }
                    if (adGroup.a == Long.MIN_VALUE) {
                        r80.checkArgument(uke.getAdCountInGroup(value, i) == 0);
                    }
                }
            }
        }
        synchronized (this) {
            try {
                Handler handler = this.N;
                if (handler == null) {
                    this.X = uk7Var;
                } else {
                    handler.post(new Runnable() { // from class: ske
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$setAdPlaybackStates$0(uk7Var, gcgVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q8a
    public void updateMediaItem(h1a h1aVar) {
        this.C.updateMediaItem(h1aVar);
    }
}
