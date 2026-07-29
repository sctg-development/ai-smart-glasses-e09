package defpackage;

import android.os.Looper;
import androidx.media3.common.DrmInitData;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class x2e implements rgg {

    @mkh
    public static final int K = 1000;
    public static final String L = "SampleQueue";
    public boolean C;

    @l1b
    public androidx.media3.common.a D;

    @l1b
    public androidx.media3.common.a E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final v2e d;

    @l1b
    public final wj4 g;

    @l1b
    public final vj4.a h;

    @l1b
    public d i;

    @l1b
    public androidx.media3.common.a j;

    @l1b
    public oj4 k;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean z;
    public final b e = new b();
    public int l = 1000;
    public long[] m = new long[1000];
    public long[] n = new long[1000];
    public long[] q = new long[1000];
    public int[] p = new int[1000];
    public int[] o = new int[1000];
    public rgg.a[] r = new rgg.a[1000];
    public final oaf<c> f = new oaf<>(new qu2() { // from class: w2e
        @Override // defpackage.qu2
        public final void accept(Object obj) {
            x2e.lambda$new$0((x2e.c) obj);
        }
    });
    public long w = Long.MIN_VALUE;
    public long x = Long.MIN_VALUE;
    public long y = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;

    public static final class b {
        public int a;
        public long b;

        @l1b
        public rgg.a c;
    }

    public static final class c {
        public final androidx.media3.common.a a;
        public final wj4.b b;

        private c(androidx.media3.common.a aVar, wj4.b bVar) {
            this.a = aVar;
            this.b = bVar;
        }
    }

    public interface d {
        void onUpstreamFormatChanged(androidx.media3.common.a aVar);
    }

    public x2e(gn gnVar, @l1b wj4 wj4Var, @l1b vj4.a aVar) {
        this.g = wj4Var;
        this.h = aVar;
        this.d = new v2e(gnVar);
    }

    private synchronized boolean attemptSplice(long j) {
        if (this.s == 0) {
            return j > this.x;
        }
        if (getLargestReadTimestampUs() >= j) {
            return false;
        }
        discardUpstreamSampleMetadata(this.t + countUnreadSamplesBefore(j));
        return true;
    }

    private synchronized void commitSample(long j, int i, long j2, int i2, @l1b rgg.a aVar) {
        try {
            int i3 = this.s;
            if (i3 > 0) {
                int relativeIndex = getRelativeIndex(i3 - 1);
                r80.checkArgument(this.n[relativeIndex] + ((long) this.o[relativeIndex]) <= j2);
            }
            this.z = (536870912 & i) != 0;
            this.y = Math.max(this.y, j);
            int relativeIndex2 = getRelativeIndex(this.s);
            this.q[relativeIndex2] = j;
            this.n[relativeIndex2] = j2;
            this.o[relativeIndex2] = i2;
            this.p[relativeIndex2] = i;
            this.r[relativeIndex2] = aVar;
            this.m[relativeIndex2] = this.F;
            if (this.f.isEmpty() || !this.f.getEndValue().a.equals(this.E)) {
                androidx.media3.common.a aVar2 = (androidx.media3.common.a) r80.checkNotNull(this.E);
                wj4 wj4Var = this.g;
                this.f.appendSpan(getWriteIndex(), new c(aVar2, wj4Var != null ? wj4Var.preacquireSession(this.h, aVar2) : wj4.b.a));
            }
            int i4 = this.s + 1;
            this.s = i4;
            int i5 = this.l;
            if (i4 == i5) {
                int i6 = i5 + 1000;
                long[] jArr = new long[i6];
                long[] jArr2 = new long[i6];
                long[] jArr3 = new long[i6];
                int[] iArr = new int[i6];
                int[] iArr2 = new int[i6];
                rgg.a[] aVarArr = new rgg.a[i6];
                int i7 = this.u;
                int i8 = i5 - i7;
                System.arraycopy(this.n, i7, jArr2, 0, i8);
                System.arraycopy(this.q, this.u, jArr3, 0, i8);
                System.arraycopy(this.p, this.u, iArr, 0, i8);
                System.arraycopy(this.o, this.u, iArr2, 0, i8);
                System.arraycopy(this.r, this.u, aVarArr, 0, i8);
                System.arraycopy(this.m, this.u, jArr, 0, i8);
                int i9 = this.u;
                System.arraycopy(this.n, 0, jArr2, i8, i9);
                System.arraycopy(this.q, 0, jArr3, i8, i9);
                System.arraycopy(this.p, 0, iArr, i8, i9);
                System.arraycopy(this.o, 0, iArr2, i8, i9);
                System.arraycopy(this.r, 0, aVarArr, i8, i9);
                System.arraycopy(this.m, 0, jArr, i8, i9);
                this.n = jArr2;
                this.q = jArr3;
                this.p = iArr;
                this.o = iArr2;
                this.r = aVarArr;
                this.m = jArr;
                this.u = 0;
                this.l = i6;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int countUnreadSamplesBefore(long j) {
        int i = this.s;
        int relativeIndex = getRelativeIndex(i - 1);
        while (i > this.v && this.q[relativeIndex] >= j) {
            i--;
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.l - 1;
            }
        }
        return i;
    }

    public static x2e createWithDrm(gn gnVar, wj4 wj4Var, vj4.a aVar) {
        return new x2e(gnVar, (wj4) r80.checkNotNull(wj4Var), (vj4.a) r80.checkNotNull(aVar));
    }

    public static x2e createWithoutDrm(gn gnVar) {
        return new x2e(gnVar, null, null);
    }

    private synchronized long discardSampleMetadataTo(long j, boolean z, boolean z2) {
        int i;
        try {
            int i2 = this.s;
            if (i2 != 0) {
                long[] jArr = this.q;
                int i3 = this.u;
                if (j >= jArr[i3]) {
                    if (z2 && (i = this.v) != i2) {
                        i2 = i + 1;
                    }
                    int iFindSampleBefore = findSampleBefore(i3, i2, j, z);
                    if (iFindSampleBefore == -1) {
                        return -1L;
                    }
                    return discardSamples(iFindSampleBefore);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized long discardSampleMetadataToEnd() {
        int i = this.s;
        if (i == 0) {
            return -1L;
        }
        return discardSamples(i);
    }

    @k07("this")
    private long discardSamples(int i) {
        this.x = Math.max(this.x, getLargestTimestamp(i));
        this.s -= i;
        int i2 = this.t + i;
        this.t = i2;
        int i3 = this.u + i;
        this.u = i3;
        int i4 = this.l;
        if (i3 >= i4) {
            this.u = i3 - i4;
        }
        int i5 = this.v - i;
        this.v = i5;
        if (i5 < 0) {
            this.v = 0;
        }
        this.f.discardTo(i2);
        if (this.s != 0) {
            return this.n[this.u];
        }
        int i6 = this.u;
        if (i6 == 0) {
            i6 = this.l;
        }
        int i7 = i6 - 1;
        return this.n[i7] + ((long) this.o[i7]);
    }

    private long discardUpstreamSampleMetadata(int i) {
        int writeIndex = getWriteIndex() - i;
        boolean z = false;
        r80.checkArgument(writeIndex >= 0 && writeIndex <= this.s - this.v);
        int i2 = this.s - writeIndex;
        this.s = i2;
        this.y = Math.max(this.x, getLargestTimestamp(i2));
        if (writeIndex == 0 && this.z) {
            z = true;
        }
        this.z = z;
        this.f.discardFrom(i);
        int i3 = this.s;
        if (i3 == 0) {
            return 0L;
        }
        int relativeIndex = getRelativeIndex(i3 - 1);
        return this.n[relativeIndex] + ((long) this.o[relativeIndex]);
    }

    private int findSampleAfter(int i, int i2, long j, boolean z) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.q[i] >= j) {
                return i3;
            }
            i++;
            if (i == this.l) {
                i = 0;
            }
        }
        if (z) {
            return i2;
        }
        return -1;
    }

    private int findSampleBefore(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.q[i];
            if (j2 > j) {
                return i3;
            }
            if (!z || (this.p[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.l) {
                i = 0;
            }
        }
        return i3;
    }

    private long getLargestTimestamp(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int relativeIndex = getRelativeIndex(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.q[relativeIndex]);
            if ((this.p[relativeIndex] & 1) != 0) {
                break;
            }
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.l - 1;
            }
        }
        return jMax;
    }

    private int getRelativeIndex(int i) {
        int i2 = this.u + i;
        int i3 = this.l;
        return i2 < i3 ? i2 : i2 - i3;
    }

    private boolean hasNextSample() {
        return this.v != this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(c cVar) {
        cVar.b.release();
    }

    private boolean mayReadSample(int i) {
        oj4 oj4Var = this.k;
        return oj4Var == null || oj4Var.getState() == 4 || ((this.p[i] & 1073741824) == 0 && this.k.playClearSamplesWithoutKeys());
    }

    private void onFormatResult(androidx.media3.common.a aVar, te6 te6Var) {
        androidx.media3.common.a aVar2 = this.j;
        boolean z = aVar2 == null;
        DrmInitData drmInitData = aVar2 == null ? null : aVar2.s;
        this.j = aVar;
        DrmInitData drmInitData2 = aVar.s;
        wj4 wj4Var = this.g;
        te6Var.b = wj4Var != null ? aVar.copyWithCryptoType(wj4Var.getCryptoType(aVar)) : aVar;
        te6Var.a = this.k;
        if (this.g == null) {
            return;
        }
        if (z || !Objects.equals(drmInitData, drmInitData2)) {
            oj4 oj4Var = this.k;
            oj4 oj4VarAcquireSession = this.g.acquireSession(this.h, aVar);
            this.k = oj4VarAcquireSession;
            te6Var.a = oj4VarAcquireSession;
            if (oj4Var != null) {
                oj4Var.release(this.h);
            }
        }
    }

    private synchronized int peekSampleMetadata(te6 te6Var, ak3 ak3Var, boolean z, boolean z2, b bVar) {
        try {
            ak3Var.e = false;
            if (!hasNextSample()) {
                if (!z2 && !this.z) {
                    androidx.media3.common.a aVar = this.E;
                    if (aVar == null || (!z && aVar == this.j)) {
                        return -3;
                    }
                    onFormatResult((androidx.media3.common.a) r80.checkNotNull(aVar), te6Var);
                    return -5;
                }
                ak3Var.setFlags(4);
                ak3Var.f = Long.MIN_VALUE;
                return -4;
            }
            androidx.media3.common.a aVar2 = this.f.get(getReadIndex()).a;
            if (!z && aVar2 == this.j) {
                int relativeIndex = getRelativeIndex(this.v);
                if (!mayReadSample(relativeIndex)) {
                    ak3Var.e = true;
                    return -3;
                }
                ak3Var.setFlags(this.p[relativeIndex]);
                if (this.v == this.s - 1 && (z2 || this.z)) {
                    ak3Var.addFlag(536870912);
                }
                ak3Var.f = this.q[relativeIndex];
                bVar.a = this.o[relativeIndex];
                bVar.b = this.n[relativeIndex];
                bVar.c = this.r[relativeIndex];
                return -4;
            }
            onFormatResult(aVar2, te6Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void releaseDrmSessionReferences() {
        oj4 oj4Var = this.k;
        if (oj4Var != null) {
            oj4Var.release(this.h);
            this.k = null;
            this.j = null;
        }
    }

    private synchronized void rewind() {
        this.v = 0;
        this.d.rewind();
    }

    private synchronized boolean setUpstreamFormat(androidx.media3.common.a aVar) {
        try {
            this.B = false;
            if (Objects.equals(aVar, this.E)) {
                return false;
            }
            if (this.f.isEmpty() || !this.f.getEndValue().a.equals(aVar)) {
                this.E = aVar;
            } else {
                this.E = this.f.getEndValue().a;
            }
            boolean z = this.G;
            androidx.media3.common.a aVar2 = this.E;
            this.G = z & hfa.allSamplesAreSyncSamples(aVar2.o, aVar2.k);
            this.H = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        this.C = true;
    }

    public synchronized long discardSampleMetadataToRead() {
        int i = this.v;
        if (i == 0) {
            return -1L;
        }
        return discardSamples(i);
    }

    public final void discardTo(long j, boolean z, boolean z2) {
        this.d.discardDownstreamTo(discardSampleMetadataTo(j, z, z2));
    }

    public final void discardToEnd() {
        this.d.discardDownstreamTo(discardSampleMetadataToEnd());
    }

    public final void discardToRead() {
        this.d.discardDownstreamTo(discardSampleMetadataToRead());
    }

    public final void discardUpstreamFrom(long j) {
        if (this.s == 0) {
            return;
        }
        r80.checkArgument(j > getLargestReadTimestampUs());
        discardUpstreamSamples(this.t + countUnreadSamplesBefore(j));
    }

    public final void discardUpstreamSamples(int i) {
        this.d.discardUpstreamSampleBytes(discardUpstreamSampleMetadata(i));
    }

    @Override // defpackage.rgg
    public final void format(androidx.media3.common.a aVar) {
        androidx.media3.common.a adjustedUpstreamFormat = getAdjustedUpstreamFormat(aVar);
        this.C = false;
        this.D = aVar;
        boolean upstreamFormat = setUpstreamFormat(adjustedUpstreamFormat);
        d dVar = this.i;
        if (dVar == null || !upstreamFormat) {
            return;
        }
        dVar.onUpstreamFormatChanged(adjustedUpstreamFormat);
    }

    @em1
    public androidx.media3.common.a getAdjustedUpstreamFormat(androidx.media3.common.a aVar) {
        return (this.I == 0 || aVar.t == Long.MAX_VALUE) ? aVar : aVar.buildUpon().setSubsampleOffsetUs(aVar.t + this.I).build();
    }

    public final int getFirstIndex() {
        return this.t;
    }

    public final synchronized long getFirstTimestampUs() {
        return this.s == 0 ? Long.MIN_VALUE : this.q[this.u];
    }

    public final synchronized long getLargestQueuedTimestampUs() {
        return this.y;
    }

    public final synchronized long getLargestReadTimestampUs() {
        return Math.max(this.x, getLargestTimestamp(this.v));
    }

    public final int getReadIndex() {
        return this.t + this.v;
    }

    public final synchronized int getSkipCount(long j, boolean z) {
        int relativeIndex = getRelativeIndex(this.v);
        if (hasNextSample() && j >= this.q[relativeIndex]) {
            if (j > this.y && z) {
                return this.s - this.v;
            }
            int iFindSampleBefore = findSampleBefore(relativeIndex, this.s - this.v, j, true);
            if (iFindSampleBefore == -1) {
                return 0;
            }
            return iFindSampleBefore;
        }
        return 0;
    }

    @l1b
    public final synchronized androidx.media3.common.a getUpstreamFormat() {
        return this.B ? null : this.E;
    }

    public final int getWriteIndex() {
        return this.t + this.s;
    }

    public final synchronized boolean isLastSampleQueued() {
        return this.z;
    }

    @em1
    public synchronized boolean isReady(boolean z) {
        androidx.media3.common.a aVar;
        boolean z2 = true;
        if (hasNextSample()) {
            if (this.f.get(getReadIndex()).a != this.j) {
                return true;
            }
            return mayReadSample(getRelativeIndex(this.v));
        }
        if (!z && !this.z && ((aVar = this.E) == null || aVar == this.j)) {
            z2 = false;
        }
        return z2;
    }

    @em1
    public void maybeThrowError() throws IOException {
        oj4 oj4Var = this.k;
        if (oj4Var != null && oj4Var.getState() == 1) {
            throw ((oj4.a) r80.checkNotNull(this.k.getError()));
        }
    }

    public final synchronized long peekSourceId() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return hasNextSample() ? this.m[getRelativeIndex(this.v)] : this.F;
    }

    @em1
    public void preRelease() {
        discardToEnd();
        releaseDrmSessionReferences();
    }

    @em1
    public int read(te6 te6Var, ak3 ak3Var, int i, boolean z) {
        int iPeekSampleMetadata = peekSampleMetadata(te6Var, ak3Var, (i & 2) != 0, z, this.e);
        if (iPeekSampleMetadata == -4 && !ak3Var.isEndOfStream()) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z2) {
                    this.d.peekToBuffer(ak3Var, this.e);
                } else {
                    this.d.readToBuffer(ak3Var, this.e);
                }
            }
            if (!z2) {
                this.v++;
            }
        }
        return iPeekSampleMetadata;
    }

    @em1
    public void release() {
        reset(true);
        releaseDrmSessionReferences();
    }

    public final void reset() {
        reset(false);
    }

    @Override // defpackage.rgg
    public final int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
        return this.d.sampleData(eg3Var, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // defpackage.rgg
    public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
        int i4;
        if (this.C) {
            format((androidx.media3.common.a) r80.checkStateNotNull(this.D));
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.A) {
            if (!z) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = this.I + j;
        if (!this.G) {
            i4 = i;
        } else {
            if (j2 < this.w) {
                return;
            }
            if (i5 == 0) {
                if (!this.H) {
                    q49.w(L, "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.J) {
            if (!z || !attemptSplice(j2)) {
                return;
            } else {
                this.J = false;
            }
        }
        commitSample(j2, i4, (this.d.getTotalBytesWritten() - ((long) i2)) - ((long) i3), i2, aVar);
    }

    public final synchronized boolean seekTo(int i) {
        rewind();
        int i2 = this.t;
        if (i >= i2 && i <= this.s + i2) {
            this.w = Long.MIN_VALUE;
            this.v = i - i2;
            return true;
        }
        return false;
    }

    public final void setSampleOffsetUs(long j) {
        if (this.I != j) {
            this.I = j;
            b();
        }
    }

    public final void setStartTimeUs(long j) {
        this.w = j;
    }

    public final void setUpstreamFormatChangeListener(@l1b d dVar) {
        this.i = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void skip(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.v + i <= this.s) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        r80.checkArgument(z);
        this.v += i;
    }

    public final void sourceId(long j) {
        this.F = j;
    }

    public final void splice() {
        this.J = true;
    }

    @em1
    public void reset(boolean z) {
        this.d.reset();
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.A = true;
        this.w = Long.MIN_VALUE;
        this.x = Long.MIN_VALUE;
        this.y = Long.MIN_VALUE;
        this.z = false;
        this.f.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    @Override // defpackage.rgg
    public final void sampleData(o0c o0cVar, int i, int i2) {
        this.d.sampleData(o0cVar, i);
    }

    @Deprecated
    public static x2e createWithDrm(gn gnVar, Looper looper, wj4 wj4Var, vj4.a aVar) {
        wj4Var.setPlayer(looper, uic.d);
        return new x2e(gnVar, (wj4) r80.checkNotNull(wj4Var), (vj4.a) r80.checkNotNull(aVar));
    }

    public final synchronized boolean seekTo(long j, boolean z) {
        int iFindSampleBefore;
        try {
            rewind();
            int relativeIndex = getRelativeIndex(this.v);
            if (hasNextSample() && j >= this.q[relativeIndex] && (j <= this.y || z)) {
                if (this.G) {
                    iFindSampleBefore = findSampleAfter(relativeIndex, this.s - this.v, j, z);
                } else {
                    iFindSampleBefore = findSampleBefore(relativeIndex, this.s - this.v, j, true);
                }
                if (iFindSampleBefore == -1) {
                    return false;
                }
                this.w = j;
                this.v += iFindSampleBefore;
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
