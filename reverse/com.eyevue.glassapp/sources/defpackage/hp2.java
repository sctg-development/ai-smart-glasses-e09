package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class hp2 extends dn2<Integer> {
    public static final int Y = 1;
    public final qk7<d> L;
    public final IdentityHashMap<o4a, d> M;

    @l1b
    public Handler N;
    public boolean Q;

    @k07("this")
    public h1a X;

    public static final class b {
        public final qk7.a<d> a = qk7.builder();
        public int b;

        @l1b
        public h1a c;

        @l1b
        public q8a.a d;

        @vn1
        public b add(h1a h1aVar) {
            return add(h1aVar, ij1.b);
        }

        public hp2 build() {
            r80.checkArgument(this.b > 0, "Must add at least one source to the concatenation.");
            if (this.c == null) {
                this.c = h1a.fromUri(Uri.EMPTY);
            }
            return new hp2(this.c, this.a.build());
        }

        @vn1
        public b setMediaItem(h1a h1aVar) {
            this.c = h1aVar;
            return this;
        }

        @vn1
        public b setMediaSourceFactory(q8a.a aVar) {
            this.d = (q8a.a) r80.checkNotNull(aVar);
            return this;
        }

        @vn1
        public b useDefaultMediaSourceFactory(Context context) {
            return setMediaSourceFactory(new br3(context));
        }

        @vn1
        public b add(h1a h1aVar, long j) {
            r80.checkNotNull(h1aVar);
            if (j == ij1.b) {
                h1a.d dVar = h1aVar.f;
                if (dVar.c != Long.MIN_VALUE) {
                    j = x8h.usToMs(dVar.d - dVar.b);
                }
            }
            r80.checkStateNotNull(this.d, "Must use useDefaultMediaSourceFactory or setMediaSourceFactory first.");
            return add(this.d.createMediaSource(h1aVar), j);
        }

        @vn1
        public b add(q8a q8aVar) {
            return add(q8aVar, ij1.b);
        }

        @vn1
        public b add(q8a q8aVar, long j) {
            r80.checkNotNull(q8aVar);
            r80.checkState(((q8aVar instanceof dxc) && j == ij1.b) ? false : true, "Progressive media source must define an initial placeholder duration.");
            qk7.a<d> aVar = this.a;
            int i = this.b;
            this.b = i + 1;
            aVar.add(new d(q8aVar, i, x8h.msToUs(j)));
            return this;
        }
    }

    public static final class c extends gcg {
        public final h1a e;
        public final qk7<gcg> f;
        public final qk7<Integer> g;
        public final qk7<Long> h;
        public final boolean i;
        public final boolean j;
        public final long k;
        public final long l;

        @l1b
        public final Object m;

        public c(h1a h1aVar, qk7<gcg> qk7Var, qk7<Integer> qk7Var2, qk7<Long> qk7Var3, boolean z, boolean z2, long j, long j2, @l1b Object obj) {
            this.e = h1aVar;
            this.f = qk7Var;
            this.g = qk7Var2;
            this.h = qk7Var3;
            this.i = z;
            this.j = z2;
            this.k = j;
            this.l = j2;
            this.m = obj;
        }

        private int getChildIndexByPeriodIndex(int i) {
            return x8h.binarySearchFloor((List<? extends Comparable<? super Integer>>) this.g, Integer.valueOf(i + 1), false, false);
        }

        private long getPeriodDurationUs(gcg.b bVar, int i) {
            if (bVar.d == ij1.b) {
                return ij1.b;
            }
            return (i == this.h.size() + (-1) ? this.k : this.h.get(i + 1).longValue()) - this.h.get(i).longValue();
        }

        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            if (!(obj instanceof Pair) || !(((Pair) obj).first instanceof Integer)) {
                return -1;
            }
            int childIndex = hp2.getChildIndex(obj);
            int indexOfPeriod = this.f.get(childIndex).getIndexOfPeriod(hp2.getChildPeriodUid(obj));
            if (indexOfPeriod == -1) {
                return -1;
            }
            return this.g.get(childIndex).intValue() + indexOfPeriod;
        }

        @Override // defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            int childIndexByPeriodIndex = getChildIndexByPeriodIndex(i);
            this.f.get(childIndexByPeriodIndex).getPeriod(i - this.g.get(childIndexByPeriodIndex).intValue(), bVar, z);
            bVar.c = 0;
            bVar.e = this.h.get(i).longValue();
            bVar.d = getPeriodDurationUs(bVar, i);
            if (z) {
                bVar.b = hp2.getPeriodUid(childIndexByPeriodIndex, r80.checkNotNull(bVar.b));
            }
            return bVar;
        }

        @Override // defpackage.gcg
        public gcg.b getPeriodByUid(Object obj, gcg.b bVar) {
            int childIndex = hp2.getChildIndex(obj);
            Object childPeriodUid = hp2.getChildPeriodUid(obj);
            gcg gcgVar = this.f.get(childIndex);
            int iIntValue = this.g.get(childIndex).intValue() + gcgVar.getIndexOfPeriod(childPeriodUid);
            gcgVar.getPeriodByUid(childPeriodUid, bVar);
            bVar.c = 0;
            bVar.e = this.h.get(iIntValue).longValue();
            bVar.d = getPeriodDurationUs(bVar, iIntValue);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.h.size();
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            int childIndexByPeriodIndex = getChildIndexByPeriodIndex(i);
            return hp2.getPeriodUid(childIndexByPeriodIndex, this.f.get(childIndexByPeriodIndex).getUidOfPeriod(i - this.g.get(childIndexByPeriodIndex).intValue()));
        }

        @Override // defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            return dVar.set(gcg.d.q, this.e, this.m, ij1.b, ij1.b, ij1.b, this.i, this.j, null, this.l, this.k, 0, getPeriodCount() - 1, -this.h.get(0).longValue());
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return 1;
        }
    }

    public static final class d {
        public final hi9 a;
        public final int b;
        public final long c;
        public final HashMap<Object, Long> d = new HashMap<>();
        public int e;

        public d(q8a q8aVar, int i, long j) {
            this.a = new hi9(q8aVar, false);
            this.b = i;
            this.c = j;
        }
    }

    private void disableUnusedMediaSources() {
        for (int i = 0; i < this.L.size(); i++) {
            d dVar = this.L.get(i);
            if (dVar.e == 0) {
                p(Integer.valueOf(dVar.b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getChildIndex(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    private static int getChildIndexFromChildWindowSequenceNumber(long j, int i) {
        return (int) (j % ((long) i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object getChildPeriodUid(Object obj) {
        return ((Pair) obj).second;
    }

    private static long getChildWindowSequenceNumber(long j, int i, int i2) {
        return (j * ((long) i)) + ((long) i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object getPeriodUid(int i, Object obj) {
        return Pair.create(Integer.valueOf(i), obj);
    }

    private static long getWindowSequenceNumberFromChildWindowSequenceNumber(long j, int i) {
        return j / ((long) i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            updateTimeline();
        }
        return true;
    }

    @l1b
    private c maybeCreateConcatenatedTimeline() {
        gcg gcgVar;
        long j;
        gcg.b bVar;
        boolean z;
        hp2 hp2Var = this;
        gcg.d dVar = new gcg.d();
        gcg.b bVar2 = new gcg.b();
        qk7.a aVarBuilder = qk7.builder();
        qk7.a aVarBuilder2 = qk7.builder();
        qk7.a aVarBuilder3 = qk7.builder();
        int size = hp2Var.L.size();
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        int i = 0;
        Object obj = null;
        int periodCount = 0;
        boolean z5 = false;
        boolean z6 = false;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (i < size) {
            d dVar2 = hp2Var.L.get(i);
            gcg timeline = dVar2.a.getTimeline();
            r80.checkArgument(timeline.isEmpty() ^ z2, "Can't concatenate empty child Timeline.");
            aVarBuilder.add(timeline);
            aVarBuilder2.add(Integer.valueOf(periodCount));
            periodCount += timeline.getPeriodCount();
            int i2 = 0;
            while (i2 < timeline.getWindowCount()) {
                timeline.getWindow(i2, dVar);
                if (!z5) {
                    obj = dVar.d;
                    z5 = true;
                }
                boolean z7 = z3 && Objects.equals(obj, dVar.d);
                long j5 = dVar.m;
                if (j5 == ij1.b) {
                    j5 = dVar2.c;
                    if (j5 == ij1.b) {
                        return null;
                    }
                }
                j2 += j5;
                if (dVar2.b == 0 && i2 == 0) {
                    j3 = dVar.l;
                    j4 = -dVar.p;
                }
                z4 &= dVar.h || dVar.k;
                z6 |= dVar.i;
                int i3 = dVar.n;
                while (i3 <= dVar.o) {
                    aVarBuilder3.add(Long.valueOf(j4));
                    timeline.getPeriod(i3, bVar2, true);
                    int i4 = periodCount;
                    long j6 = bVar2.d;
                    if (j6 == ij1.b) {
                        r80.checkArgument(dVar.n == dVar.o, "Can't apply placeholder duration to multiple periods with unknown duration in a single window.");
                        j6 = dVar.p + j5;
                    }
                    if (i3 != dVar.n || ((dVar2.b == 0 && i2 == 0) || j6 == ij1.b)) {
                        gcgVar = timeline;
                        j = 0;
                    } else {
                        gcg gcgVar2 = timeline;
                        j = -dVar.p;
                        j6 += j;
                        gcgVar = gcgVar2;
                    }
                    Object objCheckNotNull = r80.checkNotNull(bVar2.b);
                    gcg.d dVar3 = dVar;
                    if (dVar2.e == 0 || !dVar2.d.containsKey(objCheckNotNull)) {
                        bVar = bVar2;
                    } else {
                        bVar = bVar2;
                        if (!dVar2.d.get(objCheckNotNull).equals(Long.valueOf(j))) {
                            z = false;
                        }
                        r80.checkArgument(z, "Can't handle windows with changing offset in first period.");
                        dVar2.d.put(objCheckNotNull, Long.valueOf(j));
                        j4 += j6;
                        i3++;
                        periodCount = i4;
                        obj = obj;
                        timeline = gcgVar;
                        dVar = dVar3;
                        bVar2 = bVar;
                    }
                    z = true;
                    r80.checkArgument(z, "Can't handle windows with changing offset in first period.");
                    dVar2.d.put(objCheckNotNull, Long.valueOf(j));
                    j4 += j6;
                    i3++;
                    periodCount = i4;
                    obj = obj;
                    timeline = gcgVar;
                    dVar = dVar3;
                    bVar2 = bVar;
                }
                i2++;
                i = i;
                z3 = z7;
                obj = obj;
            }
            i++;
            z2 = true;
            hp2Var = this;
        }
        return new c(getMediaItem(), aVarBuilder.build(), aVarBuilder2.build(), aVarBuilder3.build(), z4, z6, j2, j3, z3 ? obj : null);
    }

    private void scheduleTimelineUpdate() {
        if (this.Q) {
            return;
        }
        ((Handler) r80.checkNotNull(this.N)).obtainMessage(1).sendToTarget();
        this.Q = true;
    }

    private void updateTimeline() {
        this.Q = false;
        c cVarMaybeCreateConcatenatedTimeline = maybeCreateConcatenatedTimeline();
        if (cVarMaybeCreateConcatenatedTimeline != null) {
            m(cVarMaybeCreateConcatenatedTimeline);
        }
    }

    @Override // defpackage.dn2
    @l1b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public q8a.b r(Integer num, q8a.b bVar) {
        if (num.intValue() != getChildIndexFromChildWindowSequenceNumber(bVar.d, this.L.size())) {
            return null;
        }
        return bVar.copyWithPeriodUid(getPeriodUid(num.intValue(), bVar.a)).copyWithWindowSequenceNumber(getWindowSequenceNumberFromChildWindowSequenceNumber(bVar.d, this.L.size()));
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public long s(Integer num, long j, @l1b q8a.b bVar) {
        Long l;
        return (j == ij1.b || bVar == null || bVar.isAd() || (l = this.L.get(num.intValue()).d.get(bVar.a)) == null) ? j : j + x8h.usToMs(l.longValue());
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int t(Integer num, int i) {
        return 0;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void lambda$prepareChildSource$0(Integer num, q8a q8aVar, gcg gcgVar) {
        scheduleTimelineUpdate();
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return true;
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        d dVar = this.L.get(getChildIndex(bVar.a));
        q8a.b bVarCopyWithWindowSequenceNumber = bVar.copyWithPeriodUid(getChildPeriodUid(bVar.a)).copyWithWindowSequenceNumber(getChildWindowSequenceNumber(bVar.d, this.L.size(), dVar.b));
        q(Integer.valueOf(dVar.b));
        dVar.e++;
        long jLongValue = bVar.isAd() ? 0L : ((Long) r80.checkNotNull(dVar.d.get(bVarCopyWithWindowSequenceNumber.a))).longValue();
        ebg ebgVar = new ebg(dVar.a.createPeriod(bVarCopyWithWindowSequenceNumber, gnVar, j - jLongValue), jLongValue);
        this.M.put(ebgVar, dVar);
        disableUnusedMediaSources();
        return ebgVar;
    }

    @Override // defpackage.q8a
    @l1b
    public gcg getInitialTimeline() {
        return maybeCreateConcatenatedTimeline();
    }

    @Override // defpackage.q8a
    public synchronized h1a getMediaItem() {
        return this.X;
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void h() {
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        super.l(zmgVar);
        this.N = new Handler(new Handler.Callback() { // from class: gp2
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.handleMessage(message);
            }
        });
        for (int i = 0; i < this.L.size(); i++) {
            v(Integer.valueOf(i), this.L.get(i).a);
        }
        scheduleTimelineUpdate();
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        d dVar = (d) r80.checkNotNull(this.M.remove(o4aVar));
        dVar.a.releasePeriod(((ebg) o4aVar).getWrappedMediaPeriod());
        dVar.e--;
        if (this.M.isEmpty()) {
            return;
        }
        disableUnusedMediaSources();
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        Handler handler = this.N;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.N = null;
        }
        this.Q = false;
    }

    @Override // defpackage.q8a
    public synchronized void updateMediaItem(h1a h1aVar) {
        this.X = h1aVar;
    }

    private hp2(h1a h1aVar, qk7<d> qk7Var) {
        this.X = h1aVar;
        this.L = qk7Var;
        this.M = new IdentityHashMap<>();
    }
}
