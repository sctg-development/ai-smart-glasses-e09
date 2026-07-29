package androidx.media3.exoplayer;

import defpackage.f4h;
import defpackage.gcg;
import defpackage.gn;
import defpackage.ij1;
import defpackage.l1b;
import defpackage.l45;
import defpackage.mkh;
import defpackage.pgg;
import defpackage.q49;
import defpackage.q8a;
import defpackage.r80;
import defpackage.rk3;
import defpackage.u33;
import defpackage.uic;
import defpackage.vn1;
import defpackage.x8h;
import defpackage.xp7;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class e implements j {
    public static final int A = 144310272;
    public static final int B = 13107200;
    public static final int m = 50000;
    public static final int n = 50000;
    public static final int o = 1000;
    public static final int p = 2000;
    public static final int q = -1;
    public static final boolean r = false;
    public static final int s = 0;
    public static final boolean t = false;
    public static final int u = 131072000;
    public static final int v = 13107200;
    public static final int w = 131072;
    public static final int x = 131072;
    public static final int y = 131072;
    public static final int z = 26214400;
    public final rk3 b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;
    public final boolean h;
    public final long i;
    public final boolean j;
    public final HashMap<uic, c> k;
    public long l;

    public static final class b {

        @l1b
        public rk3 a;
        public int b = 50000;
        public int c = 50000;
        public int d = 1000;
        public int e = 2000;
        public int f = -1;
        public boolean g = false;
        public int h = 0;
        public boolean i = false;
        public boolean j;

        public e build() {
            r80.checkState(!this.j);
            this.j = true;
            if (this.a == null) {
                this.a = new rk3(true, 65536);
            }
            return new e(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        @vn1
        public b setAllocator(rk3 rk3Var) {
            r80.checkState(!this.j);
            this.a = rk3Var;
            return this;
        }

        @vn1
        public b setBackBuffer(int i, boolean z) {
            r80.checkState(!this.j);
            e.assertGreaterOrEqual(i, 0, "backBufferDurationMs", u33.l);
            this.h = i;
            this.i = z;
            return this;
        }

        @vn1
        public b setBufferDurationsMs(int i, int i2, int i3, int i4) {
            r80.checkState(!this.j);
            e.assertGreaterOrEqual(i3, 0, "bufferForPlaybackMs", u33.l);
            e.assertGreaterOrEqual(i4, 0, "bufferForPlaybackAfterRebufferMs", u33.l);
            e.assertGreaterOrEqual(i, i3, "minBufferMs", "bufferForPlaybackMs");
            e.assertGreaterOrEqual(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            e.assertGreaterOrEqual(i2, i, "maxBufferMs", "minBufferMs");
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            return this;
        }

        @vn1
        public b setPrioritizeTimeOverSizeThresholds(boolean z) {
            r80.checkState(!this.j);
            this.g = z;
            return this;
        }

        @vn1
        public b setTargetBufferBytes(int i) {
            r80.checkState(!this.j);
            this.f = i;
            return this;
        }
    }

    public static class c {
        public boolean a;
        public int b;

        private c() {
        }
    }

    public e() {
        this(new rk3(true, 65536), 50000, 50000, 1000, 2000, -1, false, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertGreaterOrEqual(int i, int i2, String str, String str2) {
        r80.checkArgument(i >= i2, str + " cannot be less than " + str2);
    }

    private static int getDefaultBufferSize(int i) {
        switch (i) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case 0:
                return A;
            case 1:
                return 13107200;
            case 2:
                return u;
            case 3:
                return 131072;
            case 4:
                return z;
            case 5:
            case 6:
                return 131072;
            default:
                throw new IllegalArgumentException();
        }
    }

    private void removePlayer(uic uicVar) {
        if (this.k.remove(uicVar) != null) {
            updateAllocator();
        }
    }

    private void resetPlayerLoadingState(uic uicVar) {
        c cVar = (c) r80.checkNotNull(this.k.get(uicVar));
        int i = this.g;
        if (i == -1) {
            i = 13107200;
        }
        cVar.b = i;
        cVar.a = false;
    }

    private void updateAllocator() {
        if (this.k.isEmpty()) {
            this.b.reset();
        } else {
            this.b.setTargetBufferSize(d());
        }
    }

    public int b(l45[] l45VarArr) {
        int defaultBufferSize = 0;
        for (l45 l45Var : l45VarArr) {
            if (l45Var != null) {
                defaultBufferSize += getDefaultBufferSize(l45Var.getTrackGroup().c);
            }
        }
        return Math.max(13107200, defaultBufferSize);
    }

    @Deprecated
    @xp7(replacement = "this.calculateTargetBufferBytes(trackSelectionArray)")
    public final int c(q[] qVarArr, l45[] l45VarArr) {
        return b(l45VarArr);
    }

    @mkh
    public int d() {
        Iterator<c> it = this.k.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().b;
        }
        return i;
    }

    @Override // androidx.media3.exoplayer.j
    public gn getAllocator() {
        return this.b;
    }

    @Override // androidx.media3.exoplayer.j
    public long getBackBufferDurationUs(uic uicVar) {
        return this.i;
    }

    @Override // androidx.media3.exoplayer.j
    public void onPrepared(uic uicVar) {
        long id = Thread.currentThread().getId();
        long j = this.l;
        r80.checkState(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.l = id;
        if (!this.k.containsKey(uicVar)) {
            this.k.put(uicVar, new c());
        }
        resetPlayerLoadingState(uicVar);
    }

    @Override // androidx.media3.exoplayer.j
    public void onReleased(uic uicVar) {
        removePlayer(uicVar);
        if (this.k.isEmpty()) {
            this.l = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.j
    public void onStopped(uic uicVar) {
        removePlayer(uicVar);
    }

    @Override // androidx.media3.exoplayer.j
    public void onTracksSelected(j.a aVar, pgg pggVar, l45[] l45VarArr) {
        c cVar = (c) r80.checkNotNull(this.k.get(aVar.a));
        int iB = this.g;
        if (iB == -1) {
            iB = b(l45VarArr);
        }
        cVar.b = iB;
        updateAllocator();
    }

    @Override // androidx.media3.exoplayer.j
    public boolean retainBackBufferFromKeyframe(uic uicVar) {
        return this.j;
    }

    @Override // androidx.media3.exoplayer.j
    public boolean shouldContinueLoading(j.a aVar) {
        c cVar = (c) r80.checkNotNull(this.k.get(aVar.a));
        boolean z2 = true;
        boolean z3 = this.b.getTotalBytesAllocated() >= d();
        long jMin = this.c;
        float f = aVar.f;
        if (f > 1.0f) {
            jMin = Math.min(x8h.getMediaDurationForPlayoutDuration(jMin, f), this.d);
        }
        long jMax = Math.max(jMin, i.N2);
        long j = aVar.e;
        if (j < jMax) {
            if (!this.h && z3) {
                z2 = false;
            }
            cVar.a = z2;
            if (!z2 && j < i.N2) {
                q49.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= this.d || z3) {
            cVar.a = false;
        }
        return cVar.a;
    }

    @Override // androidx.media3.exoplayer.j
    public boolean shouldContinuePreloading(gcg gcgVar, q8a.b bVar, long j) {
        Iterator<c> it = this.k.values().iterator();
        while (it.hasNext()) {
            if (it.next().a) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.j
    public boolean shouldStartPlayback(j.a aVar) {
        long playoutDurationForMediaDuration = x8h.getPlayoutDurationForMediaDuration(aVar.e, aVar.f);
        long jMin = aVar.h ? this.f : this.e;
        long j = aVar.i;
        if (j != ij1.b) {
            jMin = Math.min(j / 2, jMin);
        }
        return jMin <= 0 || playoutDurationForMediaDuration >= jMin || (!this.h && this.b.getTotalBytesAllocated() >= d());
    }

    public e(rk3 rk3Var, int i, int i2, int i3, int i4, int i5, boolean z2, int i6, boolean z3) {
        assertGreaterOrEqual(i3, 0, "bufferForPlaybackMs", u33.l);
        assertGreaterOrEqual(i4, 0, "bufferForPlaybackAfterRebufferMs", u33.l);
        assertGreaterOrEqual(i, i3, "minBufferMs", "bufferForPlaybackMs");
        assertGreaterOrEqual(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        assertGreaterOrEqual(i2, i, "maxBufferMs", "minBufferMs");
        assertGreaterOrEqual(i6, 0, "backBufferDurationMs", u33.l);
        this.b = rk3Var;
        this.c = x8h.msToUs(i);
        this.d = x8h.msToUs(i2);
        this.e = x8h.msToUs(i3);
        this.f = x8h.msToUs(i4);
        this.g = i5;
        this.h = z2;
        this.i = x8h.msToUs(i6);
        this.j = z3;
        this.k = new HashMap<>();
        this.l = -1L;
    }
}
