package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wba extends dn2<Integer> {
    public static final int l1 = -1;
    public static final h1a m1 = new h1a.c().setMediaId("MergingMediaSource").build();
    public final boolean L;
    public final boolean M;
    public final q8a[] N;
    public final List<List<d>> Q;
    public final gcg[] X;
    public final ArrayList<q8a> Y;
    public final gn2 Z;
    public final Map<Object, Long> g1;
    public final ena<Object, r22> h1;
    public int i1;
    public long[][] j1;

    @l1b
    public c k1;

    public static final class b extends zh6 {
        public final long[] f;
        public final long[] g;

        public b(gcg gcgVar, Map<Object, Long> map) {
            super(gcgVar);
            int windowCount = gcgVar.getWindowCount();
            this.g = new long[gcgVar.getWindowCount()];
            gcg.d dVar = new gcg.d();
            for (int i = 0; i < windowCount; i++) {
                this.g[i] = gcgVar.getWindow(i, dVar).m;
            }
            int periodCount = gcgVar.getPeriodCount();
            this.f = new long[periodCount];
            gcg.b bVar = new gcg.b();
            for (int i2 = 0; i2 < periodCount; i2++) {
                gcgVar.getPeriod(i2, bVar, true);
                long jLongValue = ((Long) r80.checkNotNull(map.get(bVar.b))).longValue();
                long[] jArr = this.f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.d : jLongValue;
                jArr[i2] = jLongValue;
                long j = bVar.d;
                if (j != ij1.b) {
                    long[] jArr2 = this.g;
                    int i3 = bVar.c;
                    jArr2[i3] = jArr2[i3] - (j - jLongValue);
                }
            }
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            super.getPeriod(i, bVar, z);
            bVar.d = this.f[i];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // defpackage.zh6, defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            long jMin;
            super.getWindow(i, dVar, j);
            long j2 = this.g[i];
            dVar.m = j2;
            if (j2 != ij1.b) {
                long j3 = dVar.l;
                if (j3 == ij1.b) {
                    jMin = dVar.l;
                } else {
                    jMin = Math.min(j3, j2);
                }
            } else {
                jMin = dVar.l;
            }
            dVar.l = jMin;
            return dVar;
        }
    }

    public static final class c extends IOException {
        public static final int b = 0;
        public final int a;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public c(int i) {
            this.a = i;
        }
    }

    public static final class d {
        public final q8a.b a;
        public final o4a b;

        private d(q8a.b bVar, o4a o4aVar) {
            this.a = bVar;
            this.b = o4aVar;
        }
    }

    public wba(q8a... q8aVarArr) {
        this(false, q8aVarArr);
    }

    private void computePeriodTimeOffsets() {
        gcg.b bVar = new gcg.b();
        for (int i = 0; i < this.i1; i++) {
            long j = -this.X[0].getPeriod(i, bVar).getPositionInWindowUs();
            int i2 = 1;
            while (true) {
                gcg[] gcgVarArr = this.X;
                if (i2 < gcgVarArr.length) {
                    this.j1[i][i2] = j - (-gcgVarArr[i2].getPeriod(i, bVar).getPositionInWindowUs());
                    i2++;
                }
            }
        }
    }

    private void updateClippedDuration() {
        gcg[] gcgVarArr;
        gcg.b bVar = new gcg.b();
        for (int i = 0; i < this.i1; i++) {
            int i2 = 0;
            long j = Long.MIN_VALUE;
            while (true) {
                gcgVarArr = this.X;
                if (i2 >= gcgVarArr.length) {
                    break;
                }
                long durationUs = gcgVarArr[i2].getPeriod(i, bVar).getDurationUs();
                if (durationUs != ij1.b) {
                    long j2 = durationUs + this.j1[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object uidOfPeriod = gcgVarArr[0].getUidOfPeriod(i);
            this.g1.put(uidOfPeriod, Long.valueOf(j));
            Iterator<r22> it = this.h1.get(uidOfPeriod).iterator();
            while (it.hasNext()) {
                it.next().updateClipping(0L, j);
            }
        }
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        q8a[] q8aVarArr = this.N;
        return q8aVarArr.length > 0 && q8aVarArr[0].canUpdateMediaItem(h1aVar);
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        int length = this.N.length;
        o4a[] o4aVarArr = new o4a[length];
        int indexOfPeriod = this.X[0].getIndexOfPeriod(bVar.a);
        for (int i = 0; i < length; i++) {
            q8a.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(this.X[i].getUidOfPeriod(indexOfPeriod));
            o4aVarArr[i] = this.N[i].createPeriod(bVarCopyWithPeriodUid, gnVar, j - this.j1[indexOfPeriod][i]);
            this.Q.get(i).add(new d(bVarCopyWithPeriodUid, o4aVarArr[i]));
        }
        vba vbaVar = new vba(this.Z, this.j1[indexOfPeriod], o4aVarArr);
        if (!this.M) {
            return vbaVar;
        }
        r22 r22Var = new r22(vbaVar, false, 0L, ((Long) r80.checkNotNull(this.g1.get(bVar.a))).longValue());
        this.h1.put(bVar.a, r22Var);
        return r22Var;
    }

    @Override // defpackage.q8a
    public h1a getMediaItem() {
        q8a[] q8aVarArr = this.N;
        return q8aVarArr.length > 0 ? q8aVarArr[0].getMediaItem() : m1;
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        super.l(zmgVar);
        for (int i = 0; i < this.N.length; i++) {
            v(Integer.valueOf(i), this.N[i]);
        }
    }

    @Override // defpackage.dn2, defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        c cVar = this.k1;
        if (cVar != null) {
            throw cVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        if (this.M) {
            r22 r22Var = (r22) o4aVar;
            for (Map.Entry<Object, r22> entry : this.h1.entries()) {
                if (entry.getValue().equals(r22Var)) {
                    this.h1.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            o4aVar = r22Var.a;
        }
        vba vbaVar = (vba) o4aVar;
        for (int i = 0; i < this.N.length; i++) {
            List<d> list = this.Q.get(i);
            o4a childPeriod = vbaVar.getChildPeriod(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (list.get(i2).b.equals(childPeriod)) {
                    list.remove(i2);
                    break;
                }
            }
            this.N[i].releasePeriod(vbaVar.getChildPeriod(i));
        }
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.X, (Object) null);
        this.i1 = -1;
        this.k1 = null;
        this.Y.clear();
        Collections.addAll(this.Y, this.N);
    }

    @Override // defpackage.q8a
    public void updateMediaItem(h1a h1aVar) {
        this.N[0].updateMediaItem(h1aVar);
    }

    @Override // defpackage.dn2
    @l1b
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public q8a.b r(Integer num, q8a.b bVar) {
        List<d> list = this.Q.get(num.intValue());
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).a.equals(bVar)) {
                return this.Q.get(0).get(i).a;
            }
        }
        return null;
    }

    @Override // defpackage.dn2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void lambda$prepareChildSource$0(Integer num, q8a q8aVar, gcg gcgVar) {
        if (this.k1 != null) {
            return;
        }
        if (this.i1 == -1) {
            this.i1 = gcgVar.getPeriodCount();
        } else if (gcgVar.getPeriodCount() != this.i1) {
            this.k1 = new c(0);
            return;
        }
        if (this.j1.length == 0) {
            this.j1 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.i1, this.X.length);
        }
        this.Y.remove(q8aVar);
        this.X[num.intValue()] = gcgVar;
        if (this.Y.isEmpty()) {
            if (this.L) {
                computePeriodTimeOffsets();
            }
            gcg bVar = this.X[0];
            if (this.M) {
                updateClippedDuration();
                bVar = new b(bVar, this.g1);
            }
            m(bVar);
        }
    }

    public wba(boolean z, q8a... q8aVarArr) {
        this(z, false, q8aVarArr);
    }

    public wba(boolean z, boolean z2, q8a... q8aVarArr) {
        this(z, z2, new lo3(), q8aVarArr);
    }

    public wba(boolean z, boolean z2, gn2 gn2Var, q8a... q8aVarArr) {
        this.L = z;
        this.M = z2;
        this.N = q8aVarArr;
        this.Z = gn2Var;
        this.Y = new ArrayList<>(Arrays.asList(q8aVarArr));
        this.i1 = -1;
        this.Q = new ArrayList(q8aVarArr.length);
        for (int i = 0; i < q8aVarArr.length; i++) {
            this.Q.add(new ArrayList());
        }
        this.X = new gcg[q8aVarArr.length];
        this.j1 = new long[0][];
        this.g1 = new HashMap();
        this.h1 = fna.hashKeys().arrayListValues().build();
    }
}
