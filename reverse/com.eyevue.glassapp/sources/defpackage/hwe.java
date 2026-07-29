package defpackage;

import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class hwe extends cr0 {
    public static final long k1 = 1000;
    public final yx8<yhc.g> d1;
    public final Looper e1;
    public final h27 f1;
    public final HashSet<lx8<?>> g1;
    public final gcg.b h1;
    public h i1;
    public boolean j1;

    public static final class b implements g {
        public final g b;
        public long c = ij1.b;

        public b(g gVar) {
            this.b = gVar;
        }

        public void disconnect(long j) {
            this.c = j;
        }

        @Override // hwe.g
        public long get() {
            long j = this.c;
            return j != ij1.b ? j : this.b.get();
        }
    }

    public static final class c {
        public final Object a;
        public final ihg b;
        public final h1a c;

        @l1b
        public final q1a d;

        @l1b
        public final Object e;

        @l1b
        public final h1a.g f;
        public final long g;
        public final long h;
        public final long i;
        public final boolean j;
        public final boolean k;
        public final long l;
        public final long m;
        public final long n;
        public final boolean o;
        public final qk7<d> p;
        public final long[] q;

        public static final class a {
            public Object a;
            public ihg b;
            public h1a c;

            @l1b
            public q1a d;

            @l1b
            public Object e;

            @l1b
            public h1a.g f;
            public long g;
            public long h;
            public long i;
            public boolean j;
            public boolean k;
            public long l;
            public long m;
            public long n;
            public boolean o;
            public qk7<d> p;

            public c build() {
                return new c(this);
            }

            @vn1
            public a setDefaultPositionUs(long j) {
                r80.checkArgument(j >= 0);
                this.l = j;
                return this;
            }

            @vn1
            public a setDurationUs(long j) {
                r80.checkArgument(j == ij1.b || j >= 0);
                this.m = j;
                return this;
            }

            @vn1
            public a setElapsedRealtimeEpochOffsetMs(long j) {
                this.i = j;
                return this;
            }

            @vn1
            public a setIsDynamic(boolean z) {
                this.k = z;
                return this;
            }

            @vn1
            public a setIsPlaceholder(boolean z) {
                this.o = z;
                return this;
            }

            @vn1
            public a setIsSeekable(boolean z) {
                this.j = z;
                return this;
            }

            @vn1
            public a setLiveConfiguration(@l1b h1a.g gVar) {
                this.f = gVar;
                return this;
            }

            @vn1
            public a setManifest(@l1b Object obj) {
                this.e = obj;
                return this;
            }

            @vn1
            public a setMediaItem(h1a h1aVar) {
                this.c = h1aVar;
                return this;
            }

            @vn1
            public a setMediaMetadata(@l1b q1a q1aVar) {
                this.d = q1aVar;
                return this;
            }

            @vn1
            public a setPeriods(List<d> list) {
                int size = list.size();
                int i = 0;
                while (i < size - 1) {
                    r80.checkArgument(list.get(i).b != ij1.b, "Periods other than last need a duration");
                    int i2 = i + 1;
                    for (int i3 = i2; i3 < size; i3++) {
                        r80.checkArgument(!list.get(i).a.equals(list.get(i3).a), "Duplicate PeriodData UIDs in period list");
                    }
                    i = i2;
                }
                this.p = qk7.copyOf((Collection) list);
                return this;
            }

            @vn1
            public a setPositionInFirstPeriodUs(long j) {
                r80.checkArgument(j >= 0);
                this.n = j;
                return this;
            }

            @vn1
            public a setPresentationStartTimeMs(long j) {
                this.g = j;
                return this;
            }

            @vn1
            public a setTracks(ihg ihgVar) {
                this.b = ihgVar;
                return this;
            }

            @vn1
            public a setUid(Object obj) {
                this.a = obj;
                return this;
            }

            @vn1
            public a setWindowStartTimeMs(long j) {
                this.h = j;
                return this;
            }

            public a(Object obj) {
                this.a = obj;
                this.b = ihg.b;
                this.c = h1a.j;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = ij1.b;
                this.h = ij1.b;
                this.i = ij1.b;
                this.j = false;
                this.k = false;
                this.l = 0L;
                this.m = ij1.b;
                this.n = 0L;
                this.o = false;
                this.p = qk7.of();
            }

            private a(c cVar) {
                this.a = cVar.a;
                this.b = cVar.b;
                this.c = cVar.c;
                this.d = cVar.d;
                this.e = cVar.e;
                this.f = cVar.f;
                this.g = cVar.g;
                this.h = cVar.h;
                this.i = cVar.i;
                this.j = cVar.j;
                this.k = cVar.k;
                this.l = cVar.l;
                this.m = cVar.m;
                this.n = cVar.n;
                this.o = cVar.o;
                this.p = cVar.p;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c buildFromState(h hVar, int i, gcg.b bVar, gcg.d dVar) {
            boolean z = hwe.getCurrentMediaItemIndexInternal(hVar) == i;
            hVar.y.getWindow(i, dVar);
            qk7.a aVarBuilder = qk7.builder();
            for (int i2 = dVar.n; i2 <= dVar.o; i2++) {
                hVar.y.getPeriod(i2, bVar, true);
                aVarBuilder.add(new d.a(r80.checkNotNull(bVar.b)).setAdPlaybackState(bVar.g).setDurationUs(bVar.d).setIsPlaceholder(bVar.f).build());
            }
            return new a(dVar.a).setDefaultPositionUs(dVar.l).setDurationUs(dVar.m).setElapsedRealtimeEpochOffsetMs(dVar.g).setIsDynamic(dVar.i).setIsPlaceholder(dVar.k).setIsSeekable(dVar.h).setLiveConfiguration(dVar.j).setManifest(dVar.d).setMediaItem(dVar.c).setMediaMetadata(z ? hVar.A : null).setPeriods(aVarBuilder.build()).setPositionInFirstPeriodUs(dVar.p).setPresentationStartTimeMs(dVar.e).setTracks(z ? hVar.z : ihg.b).setWindowStartTimeMs(dVar.f).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public gcg.b getPeriod(int i, int i2, gcg.b bVar) {
            if (this.p.isEmpty()) {
                Object obj = this.a;
                long j = this.n;
                bVar.set(obj, obj, i, j + this.m, -j, mf.l, this.o);
            } else {
                d dVar = this.p.get(i2);
                Object obj2 = dVar.a;
                bVar.set(obj2, Pair.create(this.a, obj2), i, dVar.b, this.q[i2], dVar.c, dVar.d);
            }
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object getPeriodUid(int i) {
            if (this.p.isEmpty()) {
                return this.a;
            }
            return Pair.create(this.a, this.p.get(i).a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public gcg.d getWindow(int i, gcg.d dVar) {
            dVar.set(this.a, this.c, this.e, this.g, this.h, this.i, this.j, this.k, this.f, this.l, this.m, i, (i + (this.p.isEmpty() ? 1 : this.p.size())) - 1, this.n);
            dVar.k = this.o;
            return dVar;
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a.equals(cVar.a) && this.b.equals(cVar.b) && this.c.equals(cVar.c) && Objects.equals(this.d, cVar.d) && Objects.equals(this.e, cVar.e) && Objects.equals(this.f, cVar.f) && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && this.o == cVar.o && this.p.equals(cVar.p);
        }

        public int hashCode() {
            int iHashCode = (((((217 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
            q1a q1aVar = this.d;
            int iHashCode2 = (iHashCode + (q1aVar == null ? 0 : q1aVar.hashCode())) * 31;
            Object obj = this.e;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            h1a.g gVar = this.f;
            int iHashCode4 = (iHashCode3 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j = this.g;
            int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.h;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.i;
            int i3 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
            long j4 = this.l;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.m;
            int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.n;
            return ((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.o ? 1 : 0)) * 31) + this.p.hashCode();
        }

        private c(a aVar) {
            int i = 0;
            if (aVar.f == null) {
                r80.checkArgument(aVar.g == ij1.b, "presentationStartTimeMs can only be set if liveConfiguration != null");
                r80.checkArgument(aVar.h == ij1.b, "windowStartTimeMs can only be set if liveConfiguration != null");
                r80.checkArgument(aVar.i == ij1.b, "elapsedRealtimeEpochOffsetMs can only be set if liveConfiguration != null");
            } else if (aVar.g != ij1.b && aVar.h != ij1.b) {
                r80.checkArgument(aVar.h >= aVar.g, "windowStartTimeMs can't be less than presentationStartTimeMs");
            }
            int size = aVar.p.size();
            if (aVar.m != ij1.b) {
                r80.checkArgument(aVar.l <= aVar.m, "defaultPositionUs can't be greater than durationUs");
            }
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
            this.m = aVar.m;
            long j = aVar.n;
            this.n = j;
            this.o = aVar.o;
            qk7<d> qk7Var = aVar.p;
            this.p = qk7Var;
            long[] jArr = new long[qk7Var.size()];
            this.q = jArr;
            if (qk7Var.isEmpty()) {
                return;
            }
            jArr[0] = -j;
            while (i < size - 1) {
                long[] jArr2 = this.q;
                int i2 = i + 1;
                jArr2[i2] = jArr2[i] + this.p.get(i).b;
                i = i2;
            }
        }
    }

    public static final class d {
        public final Object a;
        public final long b;
        public final mf c;
        public final boolean d;

        public static final class a {
            public Object a;
            public long b;
            public mf c;
            public boolean d;

            public d build() {
                return new d(this);
            }

            @vn1
            public a setAdPlaybackState(mf mfVar) {
                this.c = mfVar;
                return this;
            }

            @vn1
            public a setDurationUs(long j) {
                r80.checkArgument(j == ij1.b || j >= 0);
                this.b = j;
                return this;
            }

            @vn1
            public a setIsPlaceholder(boolean z) {
                this.d = z;
                return this;
            }

            @vn1
            public a setUid(Object obj) {
                this.a = obj;
                return this;
            }

            public a(Object obj) {
                this.a = obj;
                this.b = 0L;
                this.c = mf.l;
                this.d = false;
            }

            private a(d dVar) {
                this.a = dVar.a;
                this.b = dVar.b;
                this.c = dVar.c;
                this.d = dVar.d;
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a.equals(dVar.a) && this.b == dVar.b && this.c.equals(dVar.c) && this.d == dVar.d;
        }

        public int hashCode() {
            int iHashCode = (217 + this.a.hashCode()) * 31;
            long j = this.b;
            return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c.hashCode()) * 31) + (this.d ? 1 : 0);
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
        }
    }

    public static final class e {
        private e() {
        }
    }

    public static final class f extends gcg {
        public final qk7<c> e;
        public final int[] f;
        public final int[] g;
        public final HashMap<Object, Integer> h;

        public f(List<c> list) {
            int size = list.size();
            this.e = qk7.copyOf((Collection) list);
            this.f = new int[size];
            int periodCountInMediaItem = 0;
            for (int i = 0; i < size; i++) {
                c cVar = list.get(i);
                this.f[i] = periodCountInMediaItem;
                periodCountInMediaItem += getPeriodCountInMediaItem(cVar);
            }
            this.g = new int[periodCountInMediaItem];
            this.h = new HashMap<>();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                c cVar2 = list.get(i3);
                for (int i4 = 0; i4 < getPeriodCountInMediaItem(cVar2); i4++) {
                    this.h.put(cVar2.getPeriodUid(i4), Integer.valueOf(i2));
                    this.g[i2] = i3;
                    i2++;
                }
            }
        }

        private static int getPeriodCountInMediaItem(c cVar) {
            if (cVar.p.isEmpty()) {
                return 1;
            }
            return cVar.p.size();
        }

        @Override // defpackage.gcg
        public int getFirstWindowIndex(boolean z) {
            return super.getFirstWindowIndex(z);
        }

        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            Integer num = this.h.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // defpackage.gcg
        public int getLastWindowIndex(boolean z) {
            return super.getLastWindowIndex(z);
        }

        @Override // defpackage.gcg
        public int getNextWindowIndex(int i, int i2, boolean z) {
            return super.getNextWindowIndex(i, i2, z);
        }

        @Override // defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            int i2 = this.g[i];
            return this.e.get(i2).getPeriod(i2, i - this.f[i2], bVar);
        }

        @Override // defpackage.gcg
        public gcg.b getPeriodByUid(Object obj, gcg.b bVar) {
            return getPeriod(((Integer) r80.checkNotNull(this.h.get(obj))).intValue(), bVar, true);
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.g.length;
        }

        @Override // defpackage.gcg
        public int getPreviousWindowIndex(int i, int i2, boolean z) {
            return super.getPreviousWindowIndex(i, i2, z);
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            int i2 = this.g[i];
            return this.e.get(i2).getPeriodUid(i - this.f[i2]);
        }

        @Override // defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            return this.e.get(i).getWindow(this.f[i], dVar);
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return this.e.size();
        }
    }

    public interface g {
        public static final g a = getConstant(0);

        static g getConstant(final long j) {
            return new g() { // from class: jwe
                @Override // hwe.g
                public final long get() {
                    return hwe.g.lambda$getConstant$0(j);
                }
            };
        }

        static g getExtrapolating(final long j, final float f) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            return new g() { // from class: iwe
                @Override // hwe.g
                public final long get() {
                    return hwe.g.lambda$getExtrapolating$1(j, jElapsedRealtime, f);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ long lambda$getConstant$0(long j) {
            return j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ long lambda$getExtrapolating$1(long j, long j2, float f) {
            return j + ((long) ((SystemClock.elapsedRealtime() - j2) * f));
        }

        long get();
    }

    public static final class h {
        public final q1a A;
        public final q1a B;
        public final int C;
        public final int D;
        public final int E;
        public final g F;
        public final g G;
        public final g H;
        public final g I;
        public final g J;
        public final boolean K;
        public final int L;
        public final long M;
        public final boolean N;
        public final yhc.c a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;

        @l1b
        public final hhc f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final long j;
        public final long k;
        public final long l;
        public final khc m;
        public final zgg n;
        public final dc0 o;

        @it5(from = 0.0d, to = 1.0d)
        public final float p;
        public final ifh q;
        public final k93 r;
        public final n14 s;

        @nu7(from = 0)
        public final int t;
        public final boolean u;
        public final w3f v;
        public final boolean w;
        public final ada x;
        public final gcg y;
        public final ihg z;

        public static final class a {

            @l1b
            public ihg A;

            @l1b
            public q1a B;
            public q1a C;
            public int D;
            public int E;
            public int F;

            @l1b
            public Long G;
            public g H;

            @l1b
            public Long I;
            public g J;
            public g K;
            public g L;
            public g M;
            public boolean N;
            public int O;
            public long P;
            public yhc.c a;
            public boolean b;
            public int c;
            public int d;
            public int e;

            @l1b
            public hhc f;
            public int g;
            public boolean h;
            public boolean i;
            public long j;
            public long k;
            public long l;
            public khc m;
            public zgg n;
            public dc0 o;
            public float p;
            public ifh q;
            public k93 r;
            public n14 s;
            public int t;
            public boolean u;
            public w3f v;
            public boolean w;
            public ada x;

            @l1b
            public qk7<c> y;
            public gcg z;

            public h build() {
                return new h(this);
            }

            @vn1
            public a clearPositionDiscontinuity() {
                this.N = false;
                return this;
            }

            @vn1
            public a setAdBufferedPositionMs(g gVar) {
                this.L = gVar;
                return this;
            }

            @vn1
            public a setAdPositionMs(long j) {
                this.I = Long.valueOf(j);
                return this;
            }

            @vn1
            public a setAudioAttributes(dc0 dc0Var) {
                this.o = dc0Var;
                return this;
            }

            @vn1
            public a setAvailableCommands(yhc.c cVar) {
                this.a = cVar;
                return this;
            }

            @vn1
            public a setContentBufferedPositionMs(g gVar) {
                this.K = gVar;
                return this;
            }

            @vn1
            public a setContentPositionMs(long j) {
                this.G = Long.valueOf(j);
                return this;
            }

            @vn1
            public a setCurrentAd(int i, int i2) {
                r80.checkArgument((i == -1) == (i2 == -1));
                this.E = i;
                this.F = i2;
                return this;
            }

            @vn1
            public a setCurrentCues(k93 k93Var) {
                this.r = k93Var;
                return this;
            }

            @vn1
            public a setCurrentMediaItemIndex(int i) {
                this.D = i;
                return this;
            }

            @vn1
            public a setDeviceInfo(n14 n14Var) {
                this.s = n14Var;
                return this;
            }

            @vn1
            public a setDeviceVolume(@nu7(from = 0) int i) {
                r80.checkArgument(i >= 0);
                this.t = i;
                return this;
            }

            @vn1
            public a setIsDeviceMuted(boolean z) {
                this.u = z;
                return this;
            }

            @vn1
            public a setIsLoading(boolean z) {
                this.i = z;
                return this;
            }

            @vn1
            public a setMaxSeekToPreviousPositionMs(long j) {
                this.l = j;
                return this;
            }

            @vn1
            public a setNewlyRenderedFirstFrame(boolean z) {
                this.w = z;
                return this;
            }

            @vn1
            public a setPlayWhenReady(boolean z, int i) {
                this.b = z;
                this.c = i;
                return this;
            }

            @vn1
            public a setPlaybackParameters(khc khcVar) {
                this.m = khcVar;
                return this;
            }

            @vn1
            public a setPlaybackState(int i) {
                this.d = i;
                return this;
            }

            @vn1
            public a setPlaybackSuppressionReason(int i) {
                this.e = i;
                return this;
            }

            @vn1
            public a setPlayerError(@l1b hhc hhcVar) {
                this.f = hhcVar;
                return this;
            }

            @vn1
            public a setPlaylist(List<c> list) {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    r80.checkArgument(hashSet.add(list.get(i).a), "Duplicate MediaItemData UID in playlist");
                }
                this.y = qk7.copyOf((Collection) list);
                this.z = new f(this.y);
                this.A = null;
                this.B = null;
                return this;
            }

            @vn1
            public a setPlaylistMetadata(q1a q1aVar) {
                this.C = q1aVar;
                return this;
            }

            @vn1
            public a setPositionDiscontinuity(int i, long j) {
                this.N = true;
                this.O = i;
                this.P = j;
                return this;
            }

            @vn1
            public a setRepeatMode(int i) {
                this.g = i;
                return this;
            }

            @vn1
            public a setSeekBackIncrementMs(long j) {
                this.j = j;
                return this;
            }

            @vn1
            public a setSeekForwardIncrementMs(long j) {
                this.k = j;
                return this;
            }

            @vn1
            public a setShuffleModeEnabled(boolean z) {
                this.h = z;
                return this;
            }

            @vn1
            public a setSurfaceSize(w3f w3fVar) {
                this.v = w3fVar;
                return this;
            }

            @vn1
            public a setTimedMetadata(ada adaVar) {
                this.x = adaVar;
                return this;
            }

            @vn1
            public a setTotalBufferedDurationMs(g gVar) {
                this.M = gVar;
                return this;
            }

            @vn1
            public a setTrackSelectionParameters(zgg zggVar) {
                this.n = zggVar;
                return this;
            }

            @vn1
            public a setVideoSize(ifh ifhVar) {
                this.q = ifhVar;
                return this;
            }

            @vn1
            public a setVolume(@it5(from = 0.0d, to = 1.0d) float f) {
                r80.checkArgument(f >= 0.0f && f <= 1.0f);
                this.p = f;
                return this;
            }

            public a() {
                this.a = yhc.c.b;
                this.b = false;
                this.c = 1;
                this.d = 1;
                this.e = 0;
                this.f = null;
                this.g = 0;
                this.h = false;
                this.i = false;
                this.j = 5000L;
                this.k = 15000L;
                this.l = 3000L;
                this.m = khc.d;
                this.n = zgg.F;
                this.o = dc0.h;
                this.p = 1.0f;
                this.q = ifh.h;
                this.r = k93.d;
                this.s = n14.g;
                this.t = 0;
                this.u = false;
                this.v = w3f.c;
                this.w = false;
                this.x = new ada(ij1.b, new ada.a[0]);
                this.y = qk7.of();
                this.z = gcg.a;
                this.A = null;
                this.B = null;
                this.C = q1a.X0;
                this.D = -1;
                this.E = -1;
                this.F = -1;
                this.G = null;
                this.H = g.getConstant(ij1.b);
                this.I = null;
                g gVar = g.a;
                this.J = gVar;
                this.K = g.getConstant(ij1.b);
                this.L = gVar;
                this.M = gVar;
                this.N = false;
                this.O = 5;
                this.P = 0L;
            }

            @vn1
            public a setAdPositionMs(g gVar) {
                this.I = null;
                this.J = gVar;
                return this;
            }

            @vn1
            public a setContentPositionMs(g gVar) {
                this.G = null;
                this.H = gVar;
                return this;
            }

            @vn1
            public a setPlaylist(gcg gcgVar, ihg ihgVar, @l1b q1a q1aVar) {
                this.y = null;
                this.z = gcgVar;
                this.A = ihgVar;
                this.B = q1aVar;
                return this;
            }

            private a(h hVar) {
                this.a = hVar.a;
                this.b = hVar.b;
                this.c = hVar.c;
                this.d = hVar.d;
                this.e = hVar.e;
                this.f = hVar.f;
                this.g = hVar.g;
                this.h = hVar.h;
                this.i = hVar.i;
                this.j = hVar.j;
                this.k = hVar.k;
                this.l = hVar.l;
                this.m = hVar.m;
                this.n = hVar.n;
                this.o = hVar.o;
                this.p = hVar.p;
                this.q = hVar.q;
                this.r = hVar.r;
                this.s = hVar.s;
                this.t = hVar.t;
                this.u = hVar.u;
                this.v = hVar.v;
                this.w = hVar.w;
                this.x = hVar.x;
                gcg gcgVar = hVar.y;
                this.z = gcgVar;
                if (gcgVar instanceof f) {
                    this.y = ((f) gcgVar).e;
                } else {
                    this.A = hVar.z;
                    this.B = hVar.N ? null : hVar.A;
                }
                this.C = hVar.B;
                this.D = hVar.C;
                this.E = hVar.D;
                this.F = hVar.E;
                this.G = null;
                this.H = hVar.F;
                this.I = null;
                this.J = hVar.G;
                this.K = hVar.H;
                this.L = hVar.I;
                this.M = hVar.J;
                this.N = hVar.K;
                this.O = hVar.L;
                this.P = hVar.M;
            }
        }

        public a buildUpon() {
            return new a();
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.b == hVar.b && this.c == hVar.c && this.a.equals(hVar.a) && this.d == hVar.d && this.e == hVar.e && Objects.equals(this.f, hVar.f) && this.g == hVar.g && this.h == hVar.h && this.i == hVar.i && this.j == hVar.j && this.k == hVar.k && this.l == hVar.l && this.m.equals(hVar.m) && this.n.equals(hVar.n) && this.o.equals(hVar.o) && this.p == hVar.p && this.q.equals(hVar.q) && this.r.equals(hVar.r) && this.s.equals(hVar.s) && this.t == hVar.t && this.u == hVar.u && this.v.equals(hVar.v) && this.w == hVar.w && this.x.equals(hVar.x) && this.y.equals(hVar.y) && this.z.equals(hVar.z) && this.A.equals(hVar.A) && this.B.equals(hVar.B) && this.C == hVar.C && this.D == hVar.D && this.E == hVar.E && this.F.equals(hVar.F) && this.G.equals(hVar.G) && this.H.equals(hVar.H) && this.I.equals(hVar.I) && this.J.equals(hVar.J) && this.K == hVar.K && this.L == hVar.L && this.M == hVar.M;
        }

        public qk7<c> getPlaylist() {
            gcg gcgVar = this.y;
            if (gcgVar instanceof f) {
                return ((f) gcgVar).e;
            }
            gcg.d dVar = new gcg.d();
            gcg.b bVar = new gcg.b();
            qk7.a aVarBuilderWithExpectedSize = qk7.builderWithExpectedSize(this.y.getWindowCount());
            for (int i = 0; i < this.y.getWindowCount(); i++) {
                aVarBuilderWithExpectedSize.add(c.buildFromState(this, i, bVar, dVar));
            }
            return aVarBuilderWithExpectedSize.build();
        }

        public int hashCode() {
            int iHashCode = (((((((((217 + this.a.hashCode()) * 31) + (this.b ? 1 : 0)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
            hhc hhcVar = this.f;
            int iHashCode2 = (((((((iHashCode + (hhcVar == null ? 0 : hhcVar.hashCode())) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31;
            long j = this.j;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.k;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.l;
            int iHashCode3 = (((((((((((((((((((((((((((((((((((((((((((((((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + Float.floatToRawIntBits(this.p)) * 31) + this.q.hashCode()) * 31) + this.r.hashCode()) * 31) + this.s.hashCode()) * 31) + this.t) * 31) + (this.u ? 1 : 0)) * 31) + this.v.hashCode()) * 31) + (this.w ? 1 : 0)) * 31) + this.x.hashCode()) * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B.hashCode()) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F.hashCode()) * 31) + this.G.hashCode()) * 31) + this.H.hashCode()) * 31) + this.I.hashCode()) * 31) + this.J.hashCode()) * 31) + (this.K ? 1 : 0)) * 31) + this.L) * 31;
            long j4 = this.M;
            return iHashCode3 + ((int) (j4 ^ (j4 >>> 32)));
        }

        /* JADX WARN: Code duplicated, block: B:56:0x010c  */
        /* JADX WARN: Code duplicated, block: B:58:0x0112  */
        /* JADX WARN: Code duplicated, block: B:64:0x0124  */
        /* JADX WARN: Code duplicated, block: B:67:0x0139  */
        /* JADX WARN: Code duplicated, block: B:78:0x0175  */
        /* JADX WARN: Code duplicated, block: B:81:0x018b  */
        /* JADX WARN: Code duplicated, block: B:90:0x01b2  */
        /* JADX WARN: Multi-variable type inference failed */
        private h(a aVar) {
            boolean z;
            g constant;
            g constant2;
            ihg ihgVar = aVar.A;
            q1a combinedMediaMetadata = aVar.B;
            if (!aVar.z.isEmpty()) {
                int i = aVar.D;
                if (i == -1) {
                    i = 0;
                } else {
                    r80.checkArgument(aVar.D < aVar.z.getWindowCount(), "currentMediaItemIndex must be less than playlist.size()");
                }
                if (aVar.E != -1) {
                    gcg.b bVar = new gcg.b();
                    aVar.z.getPeriod(hwe.getPeriodIndexFromWindowPosition(aVar.z, i, aVar.G != null ? aVar.G.longValue() : aVar.H.get(), new gcg.d(), bVar), bVar);
                    r80.checkArgument(aVar.E < bVar.getAdGroupCount(), "PeriodData has less ad groups than adGroupIndex");
                    int adCountInAdGroup = bVar.getAdCountInAdGroup(aVar.E);
                    if (adCountInAdGroup != -1) {
                        r80.checkArgument(aVar.F < adCountInAdGroup, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
                if (aVar.y != null) {
                    c cVar = (c) aVar.y.get(i);
                    ihg ihgVar2 = cVar.b;
                    combinedMediaMetadata = cVar.d;
                    ihgVar = ihgVar2;
                }
                if (combinedMediaMetadata == null) {
                    combinedMediaMetadata = hwe.getCombinedMediaMetadata(aVar.z.getWindow(i, new gcg.d()).c, (ihg) r80.checkNotNull(ihgVar));
                    z = true;
                }
                if (aVar.f != null) {
                    r80.checkArgument(aVar.d == 1, "Player error only allowed in STATE_IDLE");
                }
                if (aVar.d != 1 || aVar.d == 4) {
                    r80.checkArgument(!aVar.i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
                }
                constant = aVar.H;
                if (aVar.G != null) {
                    if (aVar.E != -1 && aVar.b && aVar.d == 3 && aVar.e == 0 && aVar.G.longValue() != ij1.b) {
                        constant = g.getExtrapolating(aVar.G.longValue(), aVar.m.a);
                    } else {
                        constant = g.getConstant(aVar.G.longValue());
                    }
                }
                constant2 = aVar.J;
                if (aVar.I != null) {
                    if (aVar.E == -1 && aVar.b && aVar.d == 3 && aVar.e == 0) {
                        constant2 = g.getExtrapolating(aVar.I.longValue(), 1.0f);
                    } else {
                        constant2 = g.getConstant(aVar.I.longValue());
                    }
                }
                this.a = aVar.a;
                this.b = aVar.b;
                this.c = aVar.c;
                this.d = aVar.d;
                this.e = aVar.e;
                this.f = aVar.f;
                this.g = aVar.g;
                this.h = aVar.h;
                this.i = aVar.i;
                this.j = aVar.j;
                this.k = aVar.k;
                this.l = aVar.l;
                this.m = aVar.m;
                this.n = aVar.n;
                this.o = aVar.o;
                this.p = aVar.p;
                this.q = aVar.q;
                this.r = aVar.r;
                this.s = aVar.s;
                this.t = aVar.t;
                this.u = aVar.u;
                this.v = aVar.v;
                this.w = aVar.w;
                this.x = aVar.x;
                this.y = aVar.z;
                this.z = (ihg) r80.checkNotNull(ihgVar);
                this.A = combinedMediaMetadata;
                this.B = aVar.C;
                this.C = aVar.D;
                this.D = aVar.E;
                this.E = aVar.F;
                this.F = constant;
                this.G = constant2;
                this.H = aVar.K;
                this.I = aVar.L;
                this.J = aVar.M;
                this.K = aVar.N;
                this.L = aVar.O;
                this.M = aVar.P;
                this.N = z;
            }
            r80.checkArgument(aVar.d == 1 || aVar.d == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
            r80.checkArgument(aVar.E == -1 && aVar.F == -1, "Ads not allowed if playlist is empty");
            ihgVar = ihgVar == null ? ihg.b : ihgVar;
            if (combinedMediaMetadata == null) {
                combinedMediaMetadata = q1a.X0;
            }
            z = false;
            if (aVar.f != null) {
                r80.checkArgument(aVar.d == 1, "Player error only allowed in STATE_IDLE");
            }
            if (aVar.d != 1) {
                r80.checkArgument(!aVar.i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            } else {
                r80.checkArgument(!aVar.i, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            constant = aVar.H;
            if (aVar.G != null) {
                if (aVar.E != -1) {
                    constant = g.getConstant(aVar.G.longValue());
                } else {
                    constant = g.getConstant(aVar.G.longValue());
                }
            }
            constant2 = aVar.J;
            if (aVar.I != null) {
                if (aVar.E == -1) {
                    constant2 = g.getConstant(aVar.I.longValue());
                } else {
                    constant2 = g.getConstant(aVar.I.longValue());
                }
            }
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.l = aVar.l;
            this.m = aVar.m;
            this.n = aVar.n;
            this.o = aVar.o;
            this.p = aVar.p;
            this.q = aVar.q;
            this.r = aVar.r;
            this.s = aVar.s;
            this.t = aVar.t;
            this.u = aVar.u;
            this.v = aVar.v;
            this.w = aVar.w;
            this.x = aVar.x;
            this.y = aVar.z;
            this.z = (ihg) r80.checkNotNull(ihgVar);
            this.A = combinedMediaMetadata;
            this.B = aVar.C;
            this.C = aVar.D;
            this.D = aVar.E;
            this.E = aVar.F;
            this.F = constant;
            this.G = constant2;
            this.H = aVar.K;
            this.I = aVar.L;
            this.J = aVar.M;
            this.K = aVar.N;
            this.L = aVar.O;
            this.M = aVar.P;
            this.N = z;
        }
    }

    public hwe(Looper looper) {
        this(looper, v22.a);
    }

    private static List<c> buildMutablePlaylistFromState(h hVar, gcg.b bVar, gcg.d dVar) {
        if (hVar.y instanceof f) {
            return new ArrayList(((f) hVar.y).e);
        }
        ArrayList arrayList = new ArrayList(hVar.y.getWindowCount());
        for (int i = 0; i < hVar.y.getWindowCount(); i++) {
            arrayList.add(c.buildFromState(hVar, i, bVar, dVar));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static h buildStateForNewPosition(h.a aVar, h hVar, long j, gcg gcgVar, int i, long j2, boolean z, gcg.d dVar) {
        long defaultPositionMs;
        int i2 = i;
        long positionOrDefaultInMediaItem = getPositionOrDefaultInMediaItem(j, hVar, dVar);
        boolean z2 = false;
        if (gcgVar.isEmpty() || (i2 != -1 && i2 < gcgVar.getWindowCount())) {
            defaultPositionMs = j2;
        } else {
            defaultPositionMs = -9223372036854775807L;
            i2 = 0;
        }
        if (!gcgVar.isEmpty() && defaultPositionMs == ij1.b) {
            defaultPositionMs = gcgVar.getWindow(i2, dVar).getDefaultPositionMs();
        }
        boolean z3 = hVar.y.isEmpty() || gcgVar.isEmpty();
        boolean z4 = (z3 || hVar.y.getWindow(getCurrentMediaItemIndexInternal(hVar), dVar).a.equals(gcgVar.getWindow(i2, dVar).a)) ? false : true;
        if (gcgVar.isEmpty()) {
            aVar.setPlaylist(gcgVar, ihg.b, null);
        } else if (gcgVar instanceof f) {
            c cVar = (c) ((f) gcgVar).e.get(i2);
            aVar.setPlaylist(gcgVar, cVar.b, cVar.d);
        } else {
            if (!z3 && !z4) {
                z2 = true;
            }
            aVar.setPlaylist(gcgVar, z2 ? hVar.z : ihg.b, z2 ? hVar.A : null);
        }
        if (z3 || z4 || defaultPositionMs < positionOrDefaultInMediaItem) {
            aVar.setCurrentMediaItemIndex(i2).setCurrentAd(-1, -1).setContentPositionMs(defaultPositionMs).setContentBufferedPositionMs(g.getConstant(defaultPositionMs)).setTotalBufferedDurationMs(g.a);
        } else if (defaultPositionMs == positionOrDefaultInMediaItem) {
            aVar.setCurrentMediaItemIndex(i2);
            if (hVar.D == -1 || !z) {
                aVar.setCurrentAd(-1, -1).setTotalBufferedDurationMs(g.getConstant(getContentBufferedPositionMsInternal(hVar, dVar) - positionOrDefaultInMediaItem));
            } else {
                aVar.setTotalBufferedDurationMs(g.getConstant(hVar.I.get() - hVar.G.get()));
            }
        } else {
            aVar.setCurrentMediaItemIndex(i2).setCurrentAd(-1, -1).setContentPositionMs(defaultPositionMs).setContentBufferedPositionMs(g.getConstant(Math.max(getContentBufferedPositionMsInternal(hVar, dVar), defaultPositionMs))).setTotalBufferedDurationMs(g.getConstant(Math.max(0L, hVar.J.get() - (defaultPositionMs - positionOrDefaultInMediaItem))));
        }
        return aVar.build();
    }

    private void clearVideoOutput(@l1b Object obj) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(27)) {
            updateStateForPendingOperation(u0(obj), new qqf() { // from class: pve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$clearVideoOutput$21(hVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q1a getCombinedMediaMetadata(h1a h1aVar, ihg ihgVar) {
        q1a.b bVar = new q1a.b();
        int size = ihgVar.getGroups().size();
        for (int i = 0; i < size; i++) {
            ihg.a aVar = ihgVar.getGroups().get(i);
            for (int i2 = 0; i2 < aVar.a; i2++) {
                if (aVar.isTrackSelected(i2)) {
                    androidx.media3.common.a trackFormat = aVar.getTrackFormat(i2);
                    if (trackFormat.l != null) {
                        for (int i3 = 0; i3 < trackFormat.l.length(); i3++) {
                            trackFormat.l.get(i3).populateMediaMetadata(bVar);
                        }
                    }
                }
            }
        }
        return bVar.populate(h1aVar.e).build();
    }

    private static long getContentBufferedPositionMsInternal(h hVar, gcg.d dVar) {
        return getPositionOrDefaultInMediaItem(hVar.H.get(), hVar, dVar);
    }

    private static long getContentPositionMsInternal(h hVar, gcg.d dVar) {
        return getPositionOrDefaultInMediaItem(hVar.F.get(), hVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getCurrentMediaItemIndexInternal(h hVar) {
        int i = hVar.C;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    private static int getCurrentPeriodIndexInternal(h hVar, gcg.d dVar, gcg.b bVar) {
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(hVar);
        return hVar.y.isEmpty() ? currentMediaItemIndexInternal : getPeriodIndexFromWindowPosition(hVar.y, currentMediaItemIndexInternal, getContentPositionMsInternal(hVar, dVar), dVar, bVar);
    }

    private static long getCurrentPeriodOrAdPositionMs(h hVar, Object obj, gcg.b bVar, gcg.d dVar) {
        return hVar.D != -1 ? hVar.G.get() : getContentPositionMsInternal(hVar, dVar) - hVar.y.getPeriodByUid(obj, bVar).getPositionInWindowMs();
    }

    private static int getMediaItemIndexInNewPlaylist(gcg gcgVar, gcg gcgVar2, int i, gcg.b bVar, gcg.d dVar) {
        if (gcgVar.isEmpty()) {
            if (i < gcgVar2.getWindowCount()) {
                return i;
            }
            return -1;
        }
        Object objCheckNotNull = r80.checkNotNull(gcgVar.getPeriod(gcgVar.getWindow(i, dVar).n, bVar, true).b);
        if (gcgVar2.getIndexOfPeriod(objCheckNotNull) == -1) {
            return -1;
        }
        return gcgVar2.getPeriodByUid(objCheckNotNull, bVar).c;
    }

    private static int getMediaItemTransitionReason(h hVar, h hVar2, int i, boolean z, gcg.d dVar) {
        gcg gcgVar = hVar.y;
        gcg gcgVar2 = hVar2.y;
        if (gcgVar2.isEmpty() && gcgVar.isEmpty()) {
            return -1;
        }
        if (gcgVar2.isEmpty() != gcgVar.isEmpty()) {
            return 3;
        }
        Object obj = hVar.y.getWindow(getCurrentMediaItemIndexInternal(hVar), dVar).a;
        Object obj2 = hVar2.y.getWindow(getCurrentMediaItemIndexInternal(hVar2), dVar).a;
        if ((obj instanceof e) && !(obj2 instanceof e)) {
            return -1;
        }
        if (!obj.equals(obj2)) {
            if (i == 0) {
                return 1;
            }
            return i == 1 ? 2 : 3;
        }
        if (i != 0 || getContentPositionMsInternal(hVar, dVar) <= getContentPositionMsInternal(hVar2, dVar)) {
            return (i == 1 && z) ? 2 : -1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getPeriodIndexFromWindowPosition(gcg gcgVar, int i, long j, gcg.d dVar, gcg.b bVar) {
        return gcgVar.getIndexOfPeriod(gcgVar.getPeriodPositionUs(dVar, bVar, i, x8h.msToUs(j)).first);
    }

    private static long getPeriodOrAdDurationMs(h hVar, Object obj, gcg.b bVar) {
        hVar.y.getPeriodByUid(obj, bVar);
        int i = hVar.D;
        return x8h.usToMs(i == -1 ? bVar.d : bVar.getAdDurationUs(i, hVar.E));
    }

    private static int getPositionDiscontinuityReason(h hVar, h hVar2, boolean z, gcg.d dVar, gcg.b bVar) {
        if (hVar2.K) {
            return hVar2.L;
        }
        if (z) {
            return 1;
        }
        if (hVar.y.isEmpty()) {
            return -1;
        }
        if (hVar2.y.isEmpty()) {
            return 4;
        }
        Object uidOfPeriod = hVar.y.getUidOfPeriod(getCurrentPeriodIndexInternal(hVar, dVar, bVar));
        Object uidOfPeriod2 = hVar2.y.getUidOfPeriod(getCurrentPeriodIndexInternal(hVar2, dVar, bVar));
        if ((uidOfPeriod instanceof e) && !(uidOfPeriod2 instanceof e)) {
            return -1;
        }
        if (uidOfPeriod2.equals(uidOfPeriod) && hVar.D == hVar2.D && hVar.E == hVar2.E) {
            long currentPeriodOrAdPositionMs = getCurrentPeriodOrAdPositionMs(hVar, uidOfPeriod, bVar, dVar);
            if (Math.abs(currentPeriodOrAdPositionMs - getCurrentPeriodOrAdPositionMs(hVar2, uidOfPeriod2, bVar, dVar)) < 1000) {
                return -1;
            }
            long periodOrAdDurationMs = getPeriodOrAdDurationMs(hVar, uidOfPeriod, bVar);
            return (periodOrAdDurationMs == ij1.b || currentPeriodOrAdPositionMs < periodOrAdDurationMs) ? 5 : 0;
        }
        if (hVar2.y.getIndexOfPeriod(uidOfPeriod) == -1) {
            return 4;
        }
        long currentPeriodOrAdPositionMs2 = getCurrentPeriodOrAdPositionMs(hVar, uidOfPeriod, bVar, dVar);
        long periodOrAdDurationMs2 = getPeriodOrAdDurationMs(hVar, uidOfPeriod, bVar);
        return (periodOrAdDurationMs2 == ij1.b || currentPeriodOrAdPositionMs2 < periodOrAdDurationMs2) ? 3 : 0;
    }

    private static yhc.k getPositionInfo(h hVar, boolean z, gcg.d dVar, gcg.b bVar) {
        Object obj;
        Object obj2;
        h1a h1aVar;
        int i;
        long j;
        long contentPositionMsInternal;
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(hVar);
        if (hVar.y.isEmpty()) {
            obj = null;
            obj2 = null;
            h1aVar = null;
            i = -1;
        } else {
            int currentPeriodIndexInternal = getCurrentPeriodIndexInternal(hVar, dVar, bVar);
            Object obj3 = hVar.y.getPeriod(currentPeriodIndexInternal, bVar, true).b;
            Object obj4 = hVar.y.getWindow(currentMediaItemIndexInternal, dVar).a;
            h1aVar = dVar.c;
            obj2 = obj3;
            obj = obj4;
            i = currentPeriodIndexInternal;
        }
        if (z) {
            j = hVar.M;
            contentPositionMsInternal = hVar.D == -1 ? j : getContentPositionMsInternal(hVar, dVar);
        } else {
            long contentPositionMsInternal2 = getContentPositionMsInternal(hVar, dVar);
            j = hVar.D != -1 ? hVar.G.get() : contentPositionMsInternal2;
            contentPositionMsInternal = contentPositionMsInternal2;
        }
        return new yhc.k(obj, currentMediaItemIndexInternal, h1aVar, obj2, i, j, contentPositionMsInternal, hVar.D, hVar.E);
    }

    private static long getPositionOrDefaultInMediaItem(long j, h hVar, gcg.d dVar) {
        if (j != ij1.b) {
            return j;
        }
        if (hVar.y.isEmpty()) {
            return 0L;
        }
        return hVar.y.getWindow(getCurrentMediaItemIndexInternal(hVar), dVar).getDefaultPositionMs();
    }

    private static h getStateWithNewPlaylist(h hVar, List<c> list, gcg.b bVar, gcg.d dVar) {
        h.a aVarBuildUpon = hVar.buildUpon();
        f fVar = new f(list);
        gcg gcgVar = hVar.y;
        long j = hVar.F.get();
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(hVar);
        int mediaItemIndexInNewPlaylist = getMediaItemIndexInNewPlaylist(gcgVar, fVar, currentMediaItemIndexInternal, bVar, dVar);
        long j2 = mediaItemIndexInNewPlaylist == -1 ? ij1.b : j;
        for (int i = currentMediaItemIndexInternal + 1; mediaItemIndexInNewPlaylist == -1 && i < gcgVar.getWindowCount(); i++) {
            mediaItemIndexInNewPlaylist = getMediaItemIndexInNewPlaylist(gcgVar, fVar, i, bVar, dVar);
        }
        if (hVar.d != 1 && mediaItemIndexInNewPlaylist == -1) {
            aVarBuildUpon.setPlaybackState(4).setIsLoading(false);
        }
        return buildStateForNewPosition(aVarBuildUpon, hVar, j, fVar, mediaItemIndexInNewPlaylist, j2, true, dVar);
    }

    private static h getStateWithNewPlaylistAndPosition(h hVar, @l1b List<c> list, int i, long j, gcg.d dVar) {
        h.a aVarBuildUpon = hVar.buildUpon();
        gcg fVar = list == null ? hVar.y : new f(list);
        if (hVar.d != 1) {
            if (fVar.isEmpty() || (i != -1 && i >= fVar.getWindowCount())) {
                aVarBuildUpon.setPlaybackState(4).setIsLoading(false);
            } else {
                aVarBuildUpon.setPlaybackState(2);
            }
        }
        return buildStateForNewPosition(aVarBuildUpon, hVar, hVar.F.get(), fVar, i, j, false, dVar);
    }

    private static w3f getSurfaceHolderSize(SurfaceHolder surfaceHolder) {
        if (!surfaceHolder.getSurface().isValid()) {
            return w3f.d;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        return new w3f(surfaceFrame.width(), surfaceFrame.height());
    }

    private static int getTimelineChangeReason(gcg gcgVar, gcg gcgVar2, gcg.d dVar) {
        if (gcgVar.getWindowCount() != gcgVar2.getWindowCount()) {
            return 0;
        }
        int i = 0;
        while (true) {
            if (i >= gcgVar.getWindowCount()) {
                return 1;
            }
            Object obj = gcgVar.getWindow(i, dVar).a;
            Object obj2 = gcgVar2.getWindow(i, dVar).a;
            boolean z = (obj instanceof e) && !(obj2 instanceof e);
            if (!obj.equals(obj2) && !z) {
                return 0;
            }
            i++;
        }
    }

    private static boolean isPlaying(h hVar) {
        return hVar.b && hVar.d == 3 && hVar.e == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$addMediaItems$3(h hVar, List list, int i) {
        List<c> listBuildMutablePlaylistFromState = buildMutablePlaylistFromState(hVar, this.h1, this.c1);
        for (int i2 = 0; i2 < list.size(); i2++) {
            listBuildMutablePlaylistFromState.add(i2 + i, q0((h1a) list.get(i2)));
        }
        return !hVar.y.isEmpty() ? getStateWithNewPlaylist(hVar, listBuildMutablePlaylistFromState, this.h1, this.c1) : getStateWithNewPlaylistAndPosition(hVar, listBuildMutablePlaylistFromState, hVar.C, hVar.F.get(), this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$clearVideoOutput$21(h hVar) {
        return hVar.buildUpon().setSurfaceSize(w3f.d).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$decreaseDeviceVolume$26(h hVar) {
        return hVar.buildUpon().setDeviceVolume(Math.max(0, hVar.t - 1)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$decreaseDeviceVolume$27(h hVar) {
        return hVar.buildUpon().setDeviceVolume(Math.max(0, hVar.t - 1)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lx8 lambda$handleReplaceMediaItems$31(lx8 lx8Var, Object obj) throws Exception {
        return lx8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$increaseDeviceVolume$24(h hVar) {
        return hVar.buildUpon().setDeviceVolume(hVar.t + 1).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$increaseDeviceVolume$25(h hVar) {
        return hVar.buildUpon().setDeviceVolume(hVar.t + 1).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$moveMediaItems$4(h hVar, int i, int i2, int i3) {
        List<c> listBuildMutablePlaylistFromState = buildMutablePlaylistFromState(hVar, this.h1, this.c1);
        x8h.moveItems(listBuildMutablePlaylistFromState, i, i2, i3);
        return getStateWithNewPlaylist(hVar, listBuildMutablePlaylistFromState, this.h1, this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(yhc.g gVar, sr5 sr5Var) {
        gVar.onEvents(this, new yhc.f(sr5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$prepare$7(h hVar) {
        return hVar.buildUpon().setPlayerError(null).setPlaybackState(hVar.y.isEmpty() ? 4 : 2).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$release$13(h hVar) {
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$removeMediaItems$6(h hVar, int i, int i2) {
        List<c> listBuildMutablePlaylistFromState = buildMutablePlaylistFromState(hVar, this.h1, this.c1);
        x8h.removeRange(listBuildMutablePlaylistFromState, i, i2);
        return getStateWithNewPlaylist(hVar, listBuildMutablePlaylistFromState, this.h1, this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$replaceMediaItems$5(h hVar, List list, int i, int i2) {
        List<c> listBuildMutablePlaylistFromState = buildMutablePlaylistFromState(hVar, this.h1, this.c1);
        for (int i3 = 0; i3 < list.size(); i3++) {
            listBuildMutablePlaylistFromState.add(i3 + i, q0((h1a) list.get(i3)));
        }
        h stateWithNewPlaylist = !hVar.y.isEmpty() ? getStateWithNewPlaylist(hVar, listBuildMutablePlaylistFromState, this.h1, this.c1) : getStateWithNewPlaylistAndPosition(hVar, listBuildMutablePlaylistFromState, hVar.C, hVar.F.get(), this.c1);
        if (i2 >= i) {
            return stateWithNewPlaylist;
        }
        x8h.removeRange(listBuildMutablePlaylistFromState, i2, i);
        return getStateWithNewPlaylist(stateWithNewPlaylist, listBuildMutablePlaylistFromState, this.h1, this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$seekTo$10(boolean z, h hVar, int i, long j) {
        return z ? hVar : getStateWithNewPlaylistAndPosition(hVar, null, i, j, this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setAudioAttributes$30(h hVar, dc0 dc0Var) {
        return hVar.buildUpon().setAudioAttributes(dc0Var).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setDeviceMuted$28(h hVar, boolean z) {
        return hVar.buildUpon().setIsDeviceMuted(z).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setDeviceMuted$29(h hVar, boolean z) {
        return hVar.buildUpon().setIsDeviceMuted(z).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setDeviceVolume$22(h hVar, int i) {
        return hVar.buildUpon().setDeviceVolume(i).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setDeviceVolume$23(h hVar, int i) {
        return hVar.buildUpon().setDeviceVolume(i).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$setMediaItemsInternal$2(List list, h hVar, int i, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(q0((h1a) list.get(i2)));
        }
        return getStateWithNewPlaylistAndPosition(hVar, arrayList, i, j, this.c1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setPlayWhenReady$1(h hVar, boolean z) {
        return hVar.buildUpon().setPlayWhenReady(z, 1).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setPlaybackParameters$11(h hVar, khc khcVar) {
        return hVar.buildUpon().setPlaybackParameters(khcVar).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setPlaylistMetadata$15(h hVar, q1a q1aVar) {
        return hVar.buildUpon().setPlaylistMetadata(q1aVar).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setRepeatMode$8(h hVar, int i) {
        return hVar.buildUpon().setRepeatMode(i).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setShuffleModeEnabled$9(h hVar, boolean z) {
        return hVar.buildUpon().setShuffleModeEnabled(z).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setTrackSelectionParameters$14(h hVar, zgg zggVar) {
        return hVar.buildUpon().setTrackSelectionParameters(zggVar).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setVideoSurface$17(h hVar) {
        return hVar.buildUpon().setSurfaceSize(w3f.c).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setVideoSurfaceHolder$18(h hVar, SurfaceHolder surfaceHolder) {
        return hVar.buildUpon().setSurfaceSize(getSurfaceHolderSize(surfaceHolder)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setVideoSurfaceView$19(h hVar, SurfaceView surfaceView) {
        return hVar.buildUpon().setSurfaceSize(getSurfaceHolderSize(surfaceView.getHolder())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setVideoTextureView$20(h hVar, w3f w3fVar) {
        return hVar.buildUpon().setSurfaceSize(w3fVar).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h lambda$setVolume$16(h hVar, float f2) {
        return hVar.buildUpon().setVolume(f2).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ h lambda$stop$12(h hVar) {
        return hVar.buildUpon().setPlaybackState(1).setTotalBufferedDurationMs(g.a).setContentBufferedPositionMs(g.getConstant(getContentPositionMsInternal(hVar, this.c1))).setAdBufferedPositionMs(hVar.G).setIsLoading(false).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$32(h hVar, int i, yhc.g gVar) {
        gVar.onTimelineChanged(hVar.y, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$33(int i, yhc.k kVar, yhc.k kVar2, yhc.g gVar) {
        gVar.onPositionDiscontinuity(i);
        gVar.onPositionDiscontinuity(kVar, kVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$35(h hVar, yhc.g gVar) {
        gVar.onPlayerErrorChanged(hVar.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$36(h hVar, yhc.g gVar) {
        gVar.onPlayerError((hhc) x8h.castNonNull(hVar.f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$37(h hVar, yhc.g gVar) {
        gVar.onTrackSelectionParametersChanged(hVar.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$38(h hVar, yhc.g gVar) {
        gVar.onTracksChanged(hVar.z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$39(h hVar, yhc.g gVar) {
        gVar.onMediaMetadataChanged(hVar.A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$40(h hVar, yhc.g gVar) {
        gVar.onLoadingChanged(hVar.i);
        gVar.onIsLoadingChanged(hVar.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$41(h hVar, yhc.g gVar) {
        gVar.onPlayerStateChanged(hVar.b, hVar.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$42(h hVar, yhc.g gVar) {
        gVar.onPlaybackStateChanged(hVar.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$43(h hVar, yhc.g gVar) {
        gVar.onPlayWhenReadyChanged(hVar.b, hVar.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$44(h hVar, yhc.g gVar) {
        gVar.onPlaybackSuppressionReasonChanged(hVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$45(h hVar, yhc.g gVar) {
        gVar.onIsPlayingChanged(isPlaying(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$46(h hVar, yhc.g gVar) {
        gVar.onPlaybackParametersChanged(hVar.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$47(h hVar, yhc.g gVar) {
        gVar.onRepeatModeChanged(hVar.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$48(h hVar, yhc.g gVar) {
        gVar.onShuffleModeEnabledChanged(hVar.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$49(h hVar, yhc.g gVar) {
        gVar.onSeekBackIncrementChanged(hVar.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$50(h hVar, yhc.g gVar) {
        gVar.onSeekForwardIncrementChanged(hVar.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$51(h hVar, yhc.g gVar) {
        gVar.onMaxSeekToPreviousPositionChanged(hVar.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$52(h hVar, yhc.g gVar) {
        gVar.onAudioAttributesChanged(hVar.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$53(h hVar, yhc.g gVar) {
        gVar.onVideoSizeChanged(hVar.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$54(h hVar, yhc.g gVar) {
        gVar.onDeviceInfoChanged(hVar.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$55(h hVar, yhc.g gVar) {
        gVar.onPlaylistMetadataChanged(hVar.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$56(h hVar, yhc.g gVar) {
        gVar.onSurfaceSizeChanged(hVar.v.getWidth(), hVar.v.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$57(h hVar, yhc.g gVar) {
        gVar.onVolumeChanged(hVar.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$58(h hVar, yhc.g gVar) {
        gVar.onDeviceVolumeChanged(hVar.t, hVar.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$59(h hVar, yhc.g gVar) {
        gVar.onCues(hVar.r.a);
        gVar.onCues(hVar.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$60(h hVar, yhc.g gVar) {
        gVar.onMetadata(hVar.x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateStateAndInformListeners$61(h hVar, yhc.g gVar) {
        gVar.onAvailableCommandsChanged(hVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateStateForPendingOperation$62(lx8 lx8Var) {
        x8h.castNonNull(this.i1);
        this.g1.remove(lx8Var);
        if (!this.g1.isEmpty() || this.j1) {
            return;
        }
        updateStateAndInformListeners(s0(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postOrRunOnApplicationHandler(Runnable runnable) {
        if (this.f1.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f1.post(runnable);
        }
    }

    @wmd({androidx.media3.exoplayer.offline.a.n})
    private void setMediaItemsInternal(final List<h1a> list, final int i, final long j) {
        r80.checkArgument(i == -1 || i >= 0);
        final h hVar = this.i1;
        if (shouldHandleCommand(20) || (list.size() == 1 && shouldHandleCommand(31))) {
            updateStateForPendingOperation(G0(list, i, j), new qqf() { // from class: wue
                @Override // defpackage.qqf
                public final Object get() {
                    return this.a.lambda$setMediaItemsInternal$2(list, hVar, i, j);
                }
            });
        }
    }

    @wmd({androidx.media3.exoplayer.offline.a.n})
    private boolean shouldHandleCommand(int i) {
        return !this.j1 && this.i1.a.contains(i);
    }

    @wmd({androidx.media3.exoplayer.offline.a.n})
    private void updateStateAndInformListeners(final h hVar, boolean z, boolean z2) {
        h hVar2 = this.i1;
        this.i1 = hVar;
        if (hVar.K || hVar.w) {
            this.i1 = hVar.buildUpon().clearPositionDiscontinuity().setNewlyRenderedFirstFrame(false).build();
        }
        boolean z3 = hVar2.b != hVar.b;
        boolean z4 = hVar2.d != hVar.d;
        final int positionDiscontinuityReason = getPositionDiscontinuityReason(hVar2, hVar, z, this.c1, this.h1);
        boolean zEquals = hVar2.y.equals(hVar.y);
        final int mediaItemTransitionReason = getMediaItemTransitionReason(hVar2, hVar, positionDiscontinuityReason, z2, this.c1);
        if (!zEquals) {
            final int timelineChangeReason = getTimelineChangeReason(hVar2.y, hVar.y, this.c1);
            this.d1.queueEvent(0, new yx8.a() { // from class: bve
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$32(hVar, timelineChangeReason, (yhc.g) obj);
                }
            });
        }
        if (positionDiscontinuityReason != -1) {
            final yhc.k positionInfo = getPositionInfo(hVar2, false, this.c1, this.h1);
            final yhc.k positionInfo2 = getPositionInfo(hVar, hVar.K, this.c1, this.h1);
            this.d1.queueEvent(11, new yx8.a() { // from class: zte
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$33(positionDiscontinuityReason, positionInfo, positionInfo2, (yhc.g) obj);
                }
            });
        }
        if (mediaItemTransitionReason != -1) {
            final h1a h1aVar = hVar.y.isEmpty() ? null : hVar.y.getWindow(getCurrentMediaItemIndexInternal(hVar), this.c1).c;
            this.d1.queueEvent(1, new yx8.a() { // from class: lue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onMediaItemTransition(h1aVar, mediaItemTransitionReason);
                }
            });
        }
        if (!Objects.equals(hVar2.f, hVar.f)) {
            this.d1.queueEvent(10, new yx8.a() { // from class: nue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$35(hVar, (yhc.g) obj);
                }
            });
            if (hVar.f != null) {
                this.d1.queueEvent(10, new yx8.a() { // from class: oue
                    @Override // yx8.a
                    public final void invoke(Object obj) {
                        hwe.lambda$updateStateAndInformListeners$36(hVar, (yhc.g) obj);
                    }
                });
            }
        }
        if (!hVar2.n.equals(hVar.n)) {
            this.d1.queueEvent(19, new yx8.a() { // from class: pue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$37(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.z.equals(hVar.z)) {
            this.d1.queueEvent(2, new yx8.a() { // from class: rue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$38(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.A.equals(hVar.A)) {
            this.d1.queueEvent(14, new yx8.a() { // from class: sue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$39(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.i != hVar.i) {
            this.d1.queueEvent(3, new yx8.a() { // from class: tue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$40(hVar, (yhc.g) obj);
                }
            });
        }
        if (z3 || z4) {
            this.d1.queueEvent(-1, new yx8.a() { // from class: uue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$41(hVar, (yhc.g) obj);
                }
            });
        }
        if (z4) {
            this.d1.queueEvent(4, new yx8.a() { // from class: mve
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$42(hVar, (yhc.g) obj);
                }
            });
        }
        if (z3 || hVar2.c != hVar.c) {
            this.d1.queueEvent(5, new yx8.a() { // from class: xve
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$43(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.e != hVar.e) {
            this.d1.queueEvent(6, new yx8.a() { // from class: dwe
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$44(hVar, (yhc.g) obj);
                }
            });
        }
        if (isPlaying(hVar2) != isPlaying(hVar)) {
            this.d1.queueEvent(7, new yx8.a() { // from class: ewe
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$45(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.m.equals(hVar.m)) {
            this.d1.queueEvent(12, new yx8.a() { // from class: fwe
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$46(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.g != hVar.g) {
            this.d1.queueEvent(8, new yx8.a() { // from class: gwe
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$47(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.h != hVar.h) {
            this.d1.queueEvent(9, new yx8.a() { // from class: vte
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$48(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.j != hVar.j) {
            this.d1.queueEvent(16, new yx8.a() { // from class: wte
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$49(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.k != hVar.k) {
            this.d1.queueEvent(17, new yx8.a() { // from class: xte
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$50(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.l != hVar.l) {
            this.d1.queueEvent(18, new yx8.a() { // from class: yte
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$51(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.o.equals(hVar.o)) {
            this.d1.queueEvent(20, new yx8.a() { // from class: aue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$52(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.q.equals(hVar.q)) {
            this.d1.queueEvent(25, new yx8.a() { // from class: bue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$53(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.s.equals(hVar.s)) {
            this.d1.queueEvent(29, new yx8.a() { // from class: cue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$54(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.B.equals(hVar.B)) {
            this.d1.queueEvent(15, new yx8.a() { // from class: due
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$55(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar.w) {
            this.d1.queueEvent(26, new eue());
        }
        if (!hVar2.v.equals(hVar.v)) {
            this.d1.queueEvent(24, new yx8.a() { // from class: gue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$56(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.p != hVar.p) {
            this.d1.queueEvent(22, new yx8.a() { // from class: hue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$57(hVar, (yhc.g) obj);
                }
            });
        }
        if (hVar2.t != hVar.t || hVar2.u != hVar.u) {
            this.d1.queueEvent(30, new yx8.a() { // from class: iue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$58(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.r.equals(hVar.r)) {
            this.d1.queueEvent(27, new yx8.a() { // from class: jue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$59(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.x.equals(hVar.x) && hVar.x.b != ij1.b) {
            this.d1.queueEvent(28, new yx8.a() { // from class: kue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$60(hVar, (yhc.g) obj);
                }
            });
        }
        if (!hVar2.a.equals(hVar.a)) {
            this.d1.queueEvent(13, new yx8.a() { // from class: mue
                @Override // yx8.a
                public final void invoke(Object obj) {
                    hwe.lambda$updateStateAndInformListeners$61(hVar, (yhc.g) obj);
                }
            });
        }
        this.d1.flushEvents();
    }

    @wmd({androidx.media3.exoplayer.offline.a.n})
    private void updateStateForPendingOperation(lx8<?> lx8Var, qqf<h> qqfVar) {
        updateStateForPendingOperation(lx8Var, qqfVar, false, false);
    }

    @su4({androidx.media3.exoplayer.offline.a.n})
    private void verifyApplicationThreadAndInitState() {
        verifyApplicationThread();
        if (this.i1 == null) {
            this.i1 = s0();
        }
    }

    @de6
    public lx8<?> A0(int i, int i2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @de6
    public lx8<?> B0(int i, int i2, List<h1a> list) {
        lx8<?> lx8VarT0 = t0(i2, list);
        if (i == i2) {
            return lx8VarT0;
        }
        final lx8<?> lx8VarA0 = A0(i, i2);
        return x8h.transformFutureAsync(lx8VarT0, new q90() { // from class: vve
            @Override // defpackage.q90
            public final lx8 apply(Object obj) {
                return hwe.lambda$handleReplaceMediaItems$31(lx8VarA0, obj);
            }
        });
    }

    @de6
    public lx8<?> C0(int i, long j, int i2) {
        throw new IllegalStateException("Missing implementation to handle one of the COMMAND_SEEK_*");
    }

    @de6
    public lx8<?> D0(dc0 dc0Var, boolean z) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_AUDIO_ATTRIBUTES");
    }

    @de6
    public lx8<?> E0(boolean z, int i) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    @de6
    public lx8<?> F0(@nu7(from = 0) int i, int i2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_DEVICE_VOLUME or COMMAND_SET_DEVICE_VOLUME_WITH_FLAGS");
    }

    @de6
    public lx8<?> G0(List<h1a> list, int i, long j) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_MEDIA_ITEM(S)");
    }

    @de6
    public lx8<?> H0(boolean z) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PLAY_PAUSE");
    }

    @de6
    public lx8<?> I0(khc khcVar) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SPEED_AND_PITCH");
    }

    @de6
    public lx8<?> J0(q1a q1aVar) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_PLAYLIST_METADATA");
    }

    @de6
    public lx8<?> K0(int i) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_REPEAT_MODE");
    }

    @de6
    public lx8<?> L0(boolean z) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_SHUFFLE_MODE");
    }

    @de6
    public lx8<?> M0(zgg zggVar) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_TRACK_SELECTION_PARAMETERS");
    }

    @de6
    public lx8<?> N0(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @de6
    public lx8<?> O0(@it5(from = 0.0d, to = 1.0d) float f2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VOLUME");
    }

    @de6
    public lx8<?> P0() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_STOP");
    }

    public final void Q0() {
        verifyApplicationThreadAndInitState();
        if (!this.g1.isEmpty() || this.j1) {
            return;
        }
        updateStateAndInformListeners(s0(), false, false);
    }

    @Override // defpackage.cr0
    public final void a(final int i, final long j, int i2, boolean z) {
        verifyApplicationThreadAndInitState();
        r80.checkArgument(i == -1 || i >= 0);
        final h hVar = this.i1;
        if (shouldHandleCommand(i2)) {
            boolean z2 = i == -1 || isPlayingAd() || (!hVar.y.isEmpty() && i >= hVar.y.getWindowCount());
            final boolean z3 = z2;
            updateStateForPendingOperation(C0(i, j, i2), new qqf() { // from class: tve
                @Override // defpackage.qqf
                public final Object get() {
                    return this.a.lambda$seekTo$10(z3, hVar, i, j);
                }
            }, !z2, z);
        }
    }

    @Override // defpackage.yhc
    public final void addListener(yhc.g gVar) {
        this.d1.add((yhc.g) r80.checkNotNull(gVar));
    }

    @Override // defpackage.yhc
    public final void addMediaItems(int i, final List<h1a> list) {
        verifyApplicationThreadAndInitState();
        r80.checkArgument(i >= 0);
        final h hVar = this.i1;
        int windowCount = hVar.y.getWindowCount();
        if (!shouldHandleCommand(20) || list.isEmpty()) {
            return;
        }
        final int iMin = Math.min(i, windowCount);
        updateStateForPendingOperation(t0(iMin, list), new qqf() { // from class: cve
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$addMediaItems$3(hVar, list, iMin);
            }
        });
    }

    @Override // defpackage.yhc
    public final void clearVideoSurface() {
        clearVideoOutput(null);
    }

    @Override // defpackage.yhc
    public final void clearVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        clearVideoOutput(surfaceHolder);
    }

    @Override // defpackage.yhc
    public final void clearVideoSurfaceView(@l1b SurfaceView surfaceView) {
        clearVideoOutput(surfaceView);
    }

    @Override // defpackage.yhc
    public final void clearVideoTextureView(@l1b TextureView textureView) {
        clearVideoOutput(textureView);
    }

    @Override // defpackage.yhc
    @Deprecated
    public final void decreaseDeviceVolume() {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(26)) {
            updateStateForPendingOperation(v0(1), new qqf() { // from class: fve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$decreaseDeviceVolume$26(hVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final Looper getApplicationLooper() {
        return this.e1;
    }

    @Override // defpackage.yhc
    public final dc0 getAudioAttributes() {
        verifyApplicationThreadAndInitState();
        return this.i1.o;
    }

    @Override // defpackage.yhc
    public final yhc.c getAvailableCommands() {
        verifyApplicationThreadAndInitState();
        return this.i1.a;
    }

    @Override // defpackage.yhc
    public final long getBufferedPosition() {
        verifyApplicationThreadAndInitState();
        return isPlayingAd() ? Math.max(this.i1.I.get(), this.i1.G.get()) : getContentBufferedPosition();
    }

    @Override // defpackage.yhc
    public final long getContentBufferedPosition() {
        verifyApplicationThreadAndInitState();
        return Math.max(getContentBufferedPositionMsInternal(this.i1, this.c1), getContentPositionMsInternal(this.i1, this.c1));
    }

    @Override // defpackage.yhc
    public final long getContentPosition() {
        verifyApplicationThreadAndInitState();
        return getContentPositionMsInternal(this.i1, this.c1);
    }

    @Override // defpackage.yhc
    public final int getCurrentAdGroupIndex() {
        verifyApplicationThreadAndInitState();
        return this.i1.D;
    }

    @Override // defpackage.yhc
    public final int getCurrentAdIndexInAdGroup() {
        verifyApplicationThreadAndInitState();
        return this.i1.E;
    }

    @Override // defpackage.yhc
    public final k93 getCurrentCues() {
        verifyApplicationThreadAndInitState();
        return this.i1.r;
    }

    @Override // defpackage.yhc
    public final int getCurrentMediaItemIndex() {
        verifyApplicationThreadAndInitState();
        return getCurrentMediaItemIndexInternal(this.i1);
    }

    @Override // defpackage.yhc
    public final int getCurrentPeriodIndex() {
        verifyApplicationThreadAndInitState();
        return getCurrentPeriodIndexInternal(this.i1, this.c1, this.h1);
    }

    @Override // defpackage.yhc
    public final long getCurrentPosition() {
        verifyApplicationThreadAndInitState();
        return isPlayingAd() ? this.i1.G.get() : getContentPosition();
    }

    @Override // defpackage.yhc
    public final gcg getCurrentTimeline() {
        verifyApplicationThreadAndInitState();
        return this.i1.y;
    }

    @Override // defpackage.yhc
    public final ihg getCurrentTracks() {
        verifyApplicationThreadAndInitState();
        return this.i1.z;
    }

    @Override // defpackage.yhc
    public final n14 getDeviceInfo() {
        verifyApplicationThreadAndInitState();
        return this.i1.s;
    }

    @Override // defpackage.yhc
    public final int getDeviceVolume() {
        verifyApplicationThreadAndInitState();
        return this.i1.t;
    }

    @Override // defpackage.yhc
    public final long getDuration() {
        verifyApplicationThreadAndInitState();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        this.i1.y.getPeriod(getCurrentPeriodIndex(), this.h1);
        gcg.b bVar = this.h1;
        h hVar = this.i1;
        return x8h.usToMs(bVar.getAdDurationUs(hVar.D, hVar.E));
    }

    @Override // defpackage.yhc
    public final long getMaxSeekToPreviousPosition() {
        verifyApplicationThreadAndInitState();
        return this.i1.l;
    }

    @Override // defpackage.yhc
    public final q1a getMediaMetadata() {
        verifyApplicationThreadAndInitState();
        return this.i1.A;
    }

    @Override // defpackage.yhc
    public final boolean getPlayWhenReady() {
        verifyApplicationThreadAndInitState();
        return this.i1.b;
    }

    @Override // defpackage.yhc
    public final khc getPlaybackParameters() {
        verifyApplicationThreadAndInitState();
        return this.i1.m;
    }

    @Override // defpackage.yhc
    public final int getPlaybackState() {
        verifyApplicationThreadAndInitState();
        return this.i1.d;
    }

    @Override // defpackage.yhc
    public final int getPlaybackSuppressionReason() {
        verifyApplicationThreadAndInitState();
        return this.i1.e;
    }

    @Override // defpackage.yhc
    @l1b
    public final hhc getPlayerError() {
        verifyApplicationThreadAndInitState();
        return this.i1.f;
    }

    @Override // defpackage.yhc
    public final q1a getPlaylistMetadata() {
        verifyApplicationThreadAndInitState();
        return this.i1.B;
    }

    @Override // defpackage.yhc
    public final int getRepeatMode() {
        verifyApplicationThreadAndInitState();
        return this.i1.g;
    }

    @Override // defpackage.yhc
    public final long getSeekBackIncrement() {
        verifyApplicationThreadAndInitState();
        return this.i1.j;
    }

    @Override // defpackage.yhc
    public final long getSeekForwardIncrement() {
        verifyApplicationThreadAndInitState();
        return this.i1.k;
    }

    @Override // defpackage.yhc
    public final boolean getShuffleModeEnabled() {
        verifyApplicationThreadAndInitState();
        return this.i1.h;
    }

    @Override // defpackage.yhc
    public final w3f getSurfaceSize() {
        verifyApplicationThreadAndInitState();
        return this.i1.v;
    }

    @Override // defpackage.yhc
    public final long getTotalBufferedDuration() {
        verifyApplicationThreadAndInitState();
        return this.i1.J.get();
    }

    @Override // defpackage.yhc
    public final zgg getTrackSelectionParameters() {
        verifyApplicationThreadAndInitState();
        return this.i1.n;
    }

    @Override // defpackage.yhc
    public final ifh getVideoSize() {
        verifyApplicationThreadAndInitState();
        return this.i1.q;
    }

    @Override // defpackage.yhc
    public final float getVolume() {
        verifyApplicationThreadAndInitState();
        return this.i1.p;
    }

    @Override // defpackage.yhc
    @Deprecated
    public final void increaseDeviceVolume() {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(26)) {
            updateStateForPendingOperation(w0(1), new qqf() { // from class: rve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$increaseDeviceVolume$24(hVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final boolean isDeviceMuted() {
        verifyApplicationThreadAndInitState();
        return this.i1.u;
    }

    @Override // defpackage.yhc
    public final boolean isLoading() {
        verifyApplicationThreadAndInitState();
        return this.i1.i;
    }

    @Override // defpackage.yhc
    public final boolean isPlayingAd() {
        verifyApplicationThreadAndInitState();
        return this.i1.D != -1;
    }

    @Override // defpackage.yhc
    public final void moveMediaItems(final int i, int i2, int i3) {
        verifyApplicationThreadAndInitState();
        r80.checkArgument(i >= 0 && i2 >= i && i3 >= 0);
        final h hVar = this.i1;
        int windowCount = hVar.y.getWindowCount();
        if (!shouldHandleCommand(20) || windowCount == 0 || i >= windowCount) {
            return;
        }
        final int iMin = Math.min(i2, windowCount);
        final int iMin2 = Math.min(i3, windowCount - (iMin - i));
        if (i == iMin || iMin2 == i) {
            return;
        }
        updateStateForPendingOperation(x0(i, iMin, iMin2), new qqf() { // from class: qve
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$moveMediaItems$4(hVar, i, iMin, iMin2);
            }
        });
    }

    @Override // defpackage.yhc
    public final void prepare() {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(2)) {
            updateStateForPendingOperation(y0(), new qqf() { // from class: yve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$prepare$7(hVar);
                }
            });
        }
    }

    @de6
    public c q0(h1a h1aVar) {
        return new c.a(new e()).setMediaItem(h1aVar).setIsDynamic(true).setIsPlaceholder(true).build();
    }

    @de6
    public h r0(h hVar) {
        return hVar;
    }

    @Override // defpackage.yhc
    public final void release() {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(32)) {
            updateStateForPendingOperation(z0(), new qqf() { // from class: lve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$release$13(hVar);
                }
            });
            this.j1 = true;
            this.d1.release();
            this.i1 = this.i1.buildUpon().setPlaybackState(1).setTotalBufferedDurationMs(g.a).setContentBufferedPositionMs(g.getConstant(getContentPositionMsInternal(hVar, this.c1))).setAdBufferedPositionMs(hVar.G).setIsLoading(false).build();
        }
    }

    @Override // defpackage.yhc
    public final void removeListener(yhc.g gVar) {
        verifyApplicationThreadAndInitState();
        this.d1.remove(gVar);
    }

    @Override // defpackage.yhc
    public final void removeMediaItems(final int i, int i2) {
        final int iMin;
        verifyApplicationThreadAndInitState();
        r80.checkArgument(i >= 0 && i2 >= i);
        final h hVar = this.i1;
        int windowCount = hVar.y.getWindowCount();
        if (!shouldHandleCommand(20) || windowCount == 0 || i >= windowCount || i == (iMin = Math.min(i2, windowCount))) {
            return;
        }
        updateStateForPendingOperation(A0(i, iMin), new qqf() { // from class: uve
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$removeMediaItems$6(hVar, i, iMin);
            }
        });
    }

    @Override // defpackage.yhc
    public final void replaceMediaItems(final int i, int i2, final List<h1a> list) {
        verifyApplicationThreadAndInitState();
        r80.checkArgument(i >= 0 && i <= i2);
        final h hVar = this.i1;
        int windowCount = hVar.y.getWindowCount();
        if (!shouldHandleCommand(20) || i > windowCount) {
            return;
        }
        final int iMin = Math.min(i2, windowCount);
        updateStateForPendingOperation(B0(i, iMin, list), new qqf() { // from class: vue
            @Override // defpackage.qqf
            public final Object get() {
                return this.a.lambda$replaceMediaItems$5(hVar, list, iMin, i);
            }
        });
    }

    @de6
    public abstract h s0();

    @Override // defpackage.yhc
    public final void setAudioAttributes(final dc0 dc0Var, boolean z) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(35)) {
            updateStateForPendingOperation(D0(dc0Var, z), new qqf() { // from class: sve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setAudioAttributes$30(hVar, dc0Var);
                }
            });
        }
    }

    @Override // defpackage.yhc
    @Deprecated
    public final void setDeviceMuted(final boolean z) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(26)) {
            updateStateForPendingOperation(E0(z, 1), new qqf() { // from class: ove
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setDeviceMuted$28(hVar, z);
                }
            });
        }
    }

    @Override // defpackage.yhc
    @Deprecated
    public final void setDeviceVolume(final int i) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(25)) {
            updateStateForPendingOperation(F0(i, 1), new qqf() { // from class: fue
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setDeviceVolume$22(hVar, i);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setMediaItems(List<h1a> list, boolean z) {
        verifyApplicationThreadAndInitState();
        setMediaItemsInternal(list, z ? -1 : this.i1.C, z ? ij1.b : this.i1.F.get());
    }

    @Override // defpackage.yhc
    public final void setPlayWhenReady(final boolean z) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(1)) {
            updateStateForPendingOperation(H0(z), new qqf() { // from class: ute
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setPlayWhenReady$1(hVar, z);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setPlaybackParameters(final khc khcVar) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(13)) {
            updateStateForPendingOperation(I0(khcVar), new qqf() { // from class: awe
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setPlaybackParameters$11(hVar, khcVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setPlaylistMetadata(final q1a q1aVar) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(19)) {
            updateStateForPendingOperation(J0(q1aVar), new qqf() { // from class: hve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setPlaylistMetadata$15(hVar, q1aVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setRepeatMode(final int i) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(15)) {
            updateStateForPendingOperation(K0(i), new qqf() { // from class: ive
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setRepeatMode$8(hVar, i);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setShuffleModeEnabled(final boolean z) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(14)) {
            updateStateForPendingOperation(L0(z), new qqf() { // from class: dve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setShuffleModeEnabled$9(hVar, z);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setTrackSelectionParameters(final zgg zggVar) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(29)) {
            updateStateForPendingOperation(M0(zggVar), new qqf() { // from class: cwe
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setTrackSelectionParameters$14(hVar, zggVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setVideoSurface(@l1b Surface surface) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(27)) {
            if (surface == null) {
                clearVideoSurface();
            } else {
                updateStateForPendingOperation(N0(surface), new qqf() { // from class: xue
                    @Override // defpackage.qqf
                    public final Object get() {
                        return hwe.lambda$setVideoSurface$17(hVar);
                    }
                });
            }
        }
    }

    @Override // defpackage.yhc
    public final void setVideoSurfaceHolder(@l1b final SurfaceHolder surfaceHolder) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(27)) {
            if (surfaceHolder == null) {
                clearVideoSurface();
            } else {
                updateStateForPendingOperation(N0(surfaceHolder), new qqf() { // from class: kve
                    @Override // defpackage.qqf
                    public final Object get() {
                        return hwe.lambda$setVideoSurfaceHolder$18(hVar, surfaceHolder);
                    }
                });
            }
        }
    }

    @Override // defpackage.yhc
    public final void setVideoSurfaceView(@l1b final SurfaceView surfaceView) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(27)) {
            if (surfaceView == null) {
                clearVideoSurface();
            } else {
                updateStateForPendingOperation(N0(surfaceView), new qqf() { // from class: nve
                    @Override // defpackage.qqf
                    public final Object get() {
                        return hwe.lambda$setVideoSurfaceView$19(hVar, surfaceView);
                    }
                });
            }
        }
    }

    @Override // defpackage.yhc
    public final void setVideoTextureView(@l1b TextureView textureView) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(27)) {
            if (textureView == null) {
                clearVideoSurface();
            } else {
                final w3f w3fVar = textureView.isAvailable() ? new w3f(textureView.getWidth(), textureView.getHeight()) : w3f.d;
                updateStateForPendingOperation(N0(textureView), new qqf() { // from class: que
                    @Override // defpackage.qqf
                    public final Object get() {
                        return hwe.lambda$setVideoTextureView$20(hVar, w3fVar);
                    }
                });
            }
        }
    }

    @Override // defpackage.yhc
    public final void setVolume(final float f2) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(24)) {
            updateStateForPendingOperation(O0(f2), new qqf() { // from class: jve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setVolume$16(hVar, f2);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void stop() {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(3)) {
            updateStateForPendingOperation(P0(), new qqf() { // from class: wve
                @Override // defpackage.qqf
                public final Object get() {
                    return this.a.lambda$stop$12(hVar);
                }
            });
        }
    }

    @de6
    public lx8<?> t0(int i, List<h1a> list) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @de6
    public lx8<?> u0(@l1b Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @de6
    public lx8<?> v0(int i) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    public final void verifyApplicationThread() {
        if (Thread.currentThread() != this.e1.getThread()) {
            throw new IllegalStateException(x8h.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\n", Thread.currentThread().getName(), this.e1.getThread().getName()));
        }
    }

    @de6
    public lx8<?> w0(int i) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_ADJUST_DEVICE_VOLUME or COMMAND_ADJUST_DEVICE_VOLUME_WITH_FLAGS");
    }

    @de6
    public lx8<?> x0(int i, int i2, int i3) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @de6
    public lx8<?> y0() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PREPARE");
    }

    @de6
    public lx8<?> z0() {
        throw new IllegalStateException("Missing implementation to handle COMMAND_RELEASE");
    }

    public hwe(Looper looper, v22 v22Var) {
        this.e1 = looper;
        this.f1 = v22Var.createHandler(looper, null);
        this.g1 = new HashSet<>();
        this.h1 = new gcg.b();
        this.d1 = new yx8<>(looper, v22Var, new yx8.b() { // from class: gve
            @Override // yx8.b
            public final void invoke(Object obj, sr5 sr5Var) {
                this.a.lambda$new$0((yhc.g) obj, sr5Var);
            }
        });
    }

    @wmd({androidx.media3.exoplayer.offline.a.n})
    private void updateStateForPendingOperation(final lx8<?> lx8Var, qqf<h> qqfVar, boolean z, boolean z2) {
        if (lx8Var.isDone() && this.g1.isEmpty()) {
            updateStateAndInformListeners(s0(), z, z2);
            return;
        }
        this.g1.add(lx8Var);
        updateStateAndInformListeners(r0(qqfVar.get()), z, z2);
        lx8Var.addListener(new Runnable() { // from class: yue
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$updateStateForPendingOperation$62(lx8Var);
            }
        }, new Executor() { // from class: zue
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.postOrRunOnApplicationHandler(runnable);
            }
        });
    }

    @Override // defpackage.yhc
    public final void clearVideoSurface(@l1b Surface surface) {
        clearVideoOutput(surface);
    }

    @Override // defpackage.yhc
    public final void setMediaItems(List<h1a> list, int i, long j) {
        verifyApplicationThreadAndInitState();
        if (i == -1) {
            h hVar = this.i1;
            int i2 = hVar.C;
            long j2 = hVar.F.get();
            i = i2;
            j = j2;
        }
        setMediaItemsInternal(list, i, j);
    }

    @Override // defpackage.yhc
    public final void decreaseDeviceVolume(int i) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(34)) {
            updateStateForPendingOperation(v0(i), new qqf() { // from class: zve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$decreaseDeviceVolume$27(hVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void increaseDeviceVolume(int i) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(34)) {
            updateStateForPendingOperation(w0(i), new qqf() { // from class: ave
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$increaseDeviceVolume$25(hVar);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setDeviceMuted(final boolean z, int i) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(34)) {
            updateStateForPendingOperation(E0(z, i), new qqf() { // from class: bwe
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setDeviceMuted$29(hVar, z);
                }
            });
        }
    }

    @Override // defpackage.yhc
    public final void setDeviceVolume(final int i, int i2) {
        verifyApplicationThreadAndInitState();
        final h hVar = this.i1;
        if (shouldHandleCommand(33)) {
            updateStateForPendingOperation(F0(i, i2), new qqf() { // from class: eve
                @Override // defpackage.qqf
                public final Object get() {
                    return hwe.lambda$setDeviceVolume$23(hVar, i);
                }
            });
        }
    }
}
