package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gcg {
    public static final gcg a = new a();
    public static final String b = x8h.intToStringMaxRadix(0);
    public static final String c = x8h.intToStringMaxRadix(1);
    public static final String d = x8h.intToStringMaxRadix(2);

    public class a extends gcg {
        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // defpackage.gcg
        public b getPeriod(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return 0;
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // defpackage.gcg
        public d getWindow(int i, d dVar, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return 0;
        }
    }

    public static final class b {
        public static final String h = x8h.intToStringMaxRadix(0);
        public static final String i = x8h.intToStringMaxRadix(1);
        public static final String j = x8h.intToStringMaxRadix(2);
        public static final String k = x8h.intToStringMaxRadix(3);
        public static final String l = x8h.intToStringMaxRadix(4);

        @l1b
        public Object a;

        @l1b
        public Object b;
        public int c;

        @f4h
        public long d;

        @f4h
        public long e;
        public boolean f;

        @f4h
        public mf g = mf.l;

        @f4h
        public static b fromBundle(Bundle bundle) {
            int i2 = bundle.getInt(h, 0);
            long j2 = bundle.getLong(i, ij1.b);
            long j3 = bundle.getLong(j, 0L);
            boolean z = bundle.getBoolean(k, false);
            Bundle bundle2 = bundle.getBundle(l);
            mf mfVarFromBundle = bundle2 != null ? mf.fromBundle(bundle2) : mf.l;
            b bVar = new b();
            bVar.set(null, null, i2, j2, j3, mfVarFromBundle, z);
            return bVar;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b) && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && Objects.equals(this.g, bVar.g);
        }

        public int getAdCountInAdGroup(int i2) {
            return this.g.getAdGroup(i2).b;
        }

        public long getAdDurationUs(int i2, int i3) {
            mf.b adGroup = this.g.getAdGroup(i2);
            return adGroup.b != -1 ? adGroup.g[i3] : ij1.b;
        }

        public int getAdGroupCount() {
            return this.g.b;
        }

        public int getAdGroupIndexAfterPositionUs(long j2) {
            return this.g.getAdGroupIndexAfterPositionUs(j2, this.d);
        }

        public int getAdGroupIndexForPositionUs(long j2) {
            return this.g.getAdGroupIndexForPositionUs(j2, this.d);
        }

        public long getAdGroupTimeUs(int i2) {
            return this.g.getAdGroup(i2).a;
        }

        public long getAdResumePositionUs() {
            return this.g.c;
        }

        @f4h
        public int getAdState(int i2, int i3) {
            mf.b adGroup = this.g.getAdGroup(i2);
            if (adGroup.b != -1) {
                return adGroup.f[i3];
            }
            return 0;
        }

        @l1b
        public Object getAdsId() {
            return this.g.a;
        }

        @f4h
        public long getContentResumeOffsetUs(int i2) {
            return this.g.getAdGroup(i2).i;
        }

        public long getDurationMs() {
            return x8h.usToMs(this.d);
        }

        public long getDurationUs() {
            return this.d;
        }

        public int getFirstAdIndexToPlay(int i2) {
            return this.g.getAdGroup(i2).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i2, int i3) {
            return this.g.getAdGroup(i2).getNextAdIndexToPlay(i3);
        }

        public long getPositionInWindowMs() {
            return x8h.usToMs(this.e);
        }

        public long getPositionInWindowUs() {
            return this.e;
        }

        public int getRemovedAdGroupCount() {
            return this.g.e;
        }

        public boolean hasPlayedAdGroup(int i2) {
            return !this.g.getAdGroup(i2).hasUnplayedAds();
        }

        public int hashCode() {
            Object obj = this.a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
            long j2 = this.d;
            int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.e;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + this.g.hashCode();
        }

        @f4h
        public boolean isLivePostrollPlaceholder(int i2) {
            return i2 == getAdGroupCount() - 1 && this.g.isLivePostrollPlaceholder(i2);
        }

        @f4h
        public boolean isServerSideInsertedAdGroup(int i2) {
            return this.g.getAdGroup(i2).j;
        }

        @vn1
        @f4h
        public b set(@l1b Object obj, @l1b Object obj2, int i2, long j2, long j3) {
            return set(obj, obj2, i2, j2, j3, mf.l, false);
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i2 = this.c;
            if (i2 != 0) {
                bundle.putInt(h, i2);
            }
            long j2 = this.d;
            if (j2 != ij1.b) {
                bundle.putLong(i, j2);
            }
            long j3 = this.e;
            if (j3 != 0) {
                bundle.putLong(j, j3);
            }
            boolean z = this.f;
            if (z) {
                bundle.putBoolean(k, z);
            }
            if (!this.g.equals(mf.l)) {
                bundle.putBundle(l, this.g.toBundle());
            }
            return bundle;
        }

        @vn1
        @f4h
        public b set(@l1b Object obj, @l1b Object obj2, int i2, long j2, long j3, mf mfVar, boolean z) {
            this.a = obj;
            this.b = obj2;
            this.c = i2;
            this.d = j2;
            this.e = j3;
            this.g = mfVar;
            this.f = z;
            return this;
        }
    }

    @f4h
    public static final class c extends gcg {
        public final qk7<d> e;
        public final qk7<b> f;
        public final int[] g;
        public final int[] h;

        public c(qk7<d> qk7Var, qk7<b> qk7Var2, int[] iArr) {
            r80.checkArgument(qk7Var.size() == iArr.length);
            this.e = qk7Var;
            this.f = qk7Var2;
            this.g = iArr;
            this.h = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.h[iArr[i]] = i;
            }
        }

        @Override // defpackage.gcg
        public int getFirstWindowIndex(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            if (z) {
                return this.g[0];
            }
            return 0;
        }

        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.gcg
        public int getLastWindowIndex(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            return z ? this.g[getWindowCount() - 1] : getWindowCount() - 1;
        }

        @Override // defpackage.gcg
        public int getNextWindowIndex(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != getLastWindowIndex(z)) {
                return z ? this.g[this.h[i] + 1] : i + 1;
            }
            if (i2 == 2) {
                return getFirstWindowIndex(z);
            }
            return -1;
        }

        @Override // defpackage.gcg
        public b getPeriod(int i, b bVar, boolean z) {
            b bVar2 = this.f.get(i);
            bVar.set(bVar2.a, bVar2.b, bVar2.c, bVar2.d, bVar2.e, bVar2.g, bVar2.f);
            return bVar;
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.f.size();
        }

        @Override // defpackage.gcg
        public int getPreviousWindowIndex(int i, int i2, boolean z) {
            if (i2 == 1) {
                return i;
            }
            if (i != getFirstWindowIndex(z)) {
                return z ? this.g[this.h[i] - 1] : i - 1;
            }
            if (i2 == 2) {
                return getLastWindowIndex(z);
            }
            return -1;
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.gcg
        public d getWindow(int i, d dVar, long j) {
            d dVar2 = this.e.get(i);
            dVar.set(dVar2.a, dVar2.c, dVar2.d, dVar2.e, dVar2.f, dVar2.g, dVar2.h, dVar2.i, dVar2.j, dVar2.l, dVar2.m, dVar2.n, dVar2.o, dVar2.p);
            dVar.k = dVar2.k;
            return dVar;
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return this.e.size();
        }
    }

    public static final class d {

        @l1b
        @f4h
        @Deprecated
        public Object b;

        @l1b
        public Object d;
        public long e;
        public long f;
        public long g;
        public boolean h;
        public boolean i;

        @l1b
        public h1a.g j;
        public boolean k;

        @f4h
        public long l;

        @f4h
        public long m;
        public int n;
        public int o;

        @f4h
        public long p;
        public static final Object q = new Object();
        public static final Object r = new Object();
        public static final h1a s = new h1a.c().setMediaId("androidx.media3.common.Timeline").setUri(Uri.EMPTY).build();
        public static final String t = x8h.intToStringMaxRadix(1);
        public static final String u = x8h.intToStringMaxRadix(2);
        public static final String v = x8h.intToStringMaxRadix(3);
        public static final String w = x8h.intToStringMaxRadix(4);
        public static final String x = x8h.intToStringMaxRadix(5);
        public static final String y = x8h.intToStringMaxRadix(6);
        public static final String z = x8h.intToStringMaxRadix(7);
        public static final String A = x8h.intToStringMaxRadix(8);
        public static final String B = x8h.intToStringMaxRadix(9);
        public static final String C = x8h.intToStringMaxRadix(10);
        public static final String D = x8h.intToStringMaxRadix(11);
        public static final String E = x8h.intToStringMaxRadix(12);
        public static final String F = x8h.intToStringMaxRadix(13);
        public Object a = q;
        public h1a c = s;

        @f4h
        public static d fromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(t);
            h1a h1aVarFromBundle = bundle2 != null ? h1a.fromBundle(bundle2) : h1a.j;
            long j = bundle.getLong(u, ij1.b);
            long j2 = bundle.getLong(v, ij1.b);
            long j3 = bundle.getLong(w, ij1.b);
            boolean z2 = bundle.getBoolean(x, false);
            boolean z3 = bundle.getBoolean(y, false);
            Bundle bundle3 = bundle.getBundle(z);
            h1a.g gVarFromBundle = bundle3 != null ? h1a.g.fromBundle(bundle3) : null;
            boolean z4 = bundle.getBoolean(A, false);
            long j4 = bundle.getLong(B, 0L);
            long j5 = bundle.getLong(C, ij1.b);
            int i = bundle.getInt(D, 0);
            int i2 = bundle.getInt(E, 0);
            long j6 = bundle.getLong(F, 0L);
            d dVar = new d();
            dVar.set(r, h1aVarFromBundle, null, j, j2, j3, z2, z3, gVarFromBundle, j4, j5, i, i2, j6);
            dVar.k = z4;
            return dVar;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.a, dVar.a) && Objects.equals(this.c, dVar.c) && Objects.equals(this.d, dVar.d) && Objects.equals(this.j, dVar.j) && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h && this.i == dVar.i && this.k == dVar.k && this.l == dVar.l && this.m == dVar.m && this.n == dVar.n && this.o == dVar.o && this.p == dVar.p;
        }

        public long getCurrentUnixTimeMs() {
            return x8h.getNowUnixTimeMs(this.g);
        }

        public long getDefaultPositionMs() {
            return x8h.usToMs(this.l);
        }

        public long getDefaultPositionUs() {
            return this.l;
        }

        public long getDurationMs() {
            return x8h.usToMs(this.m);
        }

        public long getDurationUs() {
            return this.m;
        }

        public long getPositionInFirstPeriodMs() {
            return x8h.usToMs(this.p);
        }

        public long getPositionInFirstPeriodUs() {
            return this.p;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31;
            Object obj = this.d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            h1a.g gVar = this.j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j = this.e;
            int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.g;
            int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
            long j4 = this.l;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.m;
            int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.n) * 31) + this.o) * 31;
            long j6 = this.p;
            return i5 + ((int) (j6 ^ (j6 >>> 32)));
        }

        public boolean isLive() {
            return this.j != null;
        }

        @vn1
        @f4h
        public d set(Object obj, @l1b h1a h1aVar, @l1b Object obj2, long j, long j2, long j3, boolean z2, boolean z3, @l1b h1a.g gVar, long j4, long j5, int i, int i2, long j6) {
            h1a.h hVar;
            this.a = obj;
            this.c = h1aVar != null ? h1aVar : s;
            this.b = (h1aVar == null || (hVar = h1aVar.b) == null) ? null : hVar.i;
            this.d = obj2;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = z2;
            this.i = z3;
            this.j = gVar;
            this.l = j4;
            this.m = j5;
            this.n = i;
            this.o = i2;
            this.p = j6;
            this.k = false;
            return this;
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!h1a.j.equals(this.c)) {
                bundle.putBundle(t, this.c.toBundle());
            }
            long j = this.e;
            if (j != ij1.b) {
                bundle.putLong(u, j);
            }
            long j2 = this.f;
            if (j2 != ij1.b) {
                bundle.putLong(v, j2);
            }
            long j3 = this.g;
            if (j3 != ij1.b) {
                bundle.putLong(w, j3);
            }
            boolean z2 = this.h;
            if (z2) {
                bundle.putBoolean(x, z2);
            }
            boolean z3 = this.i;
            if (z3) {
                bundle.putBoolean(y, z3);
            }
            h1a.g gVar = this.j;
            if (gVar != null) {
                bundle.putBundle(z, gVar.toBundle());
            }
            boolean z4 = this.k;
            if (z4) {
                bundle.putBoolean(A, z4);
            }
            long j4 = this.l;
            if (j4 != 0) {
                bundle.putLong(B, j4);
            }
            long j5 = this.m;
            if (j5 != ij1.b) {
                bundle.putLong(C, j5);
            }
            int i = this.n;
            if (i != 0) {
                bundle.putInt(D, i);
            }
            int i2 = this.o;
            if (i2 != 0) {
                bundle.putInt(E, i2);
            }
            long j6 = this.p;
            if (j6 != 0) {
                bundle.putLong(F, j6);
            }
            return bundle;
        }
    }

    @f4h
    public gcg() {
    }

    @f4h
    public static gcg fromBundle(Bundle bundle) {
        qk7 qk7VarFromBundleListRetriever = fromBundleListRetriever(new bn6() { // from class: ecg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return gcg.d.fromBundle((Bundle) obj);
            }
        }, bundle.getBinder(b));
        qk7 qk7VarFromBundleListRetriever2 = fromBundleListRetriever(new bn6() { // from class: fcg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return gcg.b.fromBundle((Bundle) obj);
            }
        }, bundle.getBinder(c));
        int[] intArray = bundle.getIntArray(d);
        if (intArray == null) {
            intArray = generateUnshuffledIndices(qk7VarFromBundleListRetriever.size());
        }
        return new c(qk7VarFromBundleListRetriever, qk7VarFromBundleListRetriever2, intArray);
    }

    private static <T> qk7<T> fromBundleListRetriever(bn6<Bundle, T> bn6Var, @l1b IBinder iBinder) {
        return iBinder == null ? qk7.of() : xf1.fromBundleList(bn6Var, fg1.getList(iBinder));
    }

    private static int[] generateUnshuffledIndices(int i) {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = i2;
        }
        return iArr;
    }

    @f4h
    public final gcg copyWithSingleWindow(int i) {
        if (getWindowCount() == 1) {
            return this;
        }
        d window = getWindow(i, new d(), 0L);
        qk7.a aVarBuilder = qk7.builder();
        int i2 = window.n;
        while (true) {
            int i3 = window.o;
            if (i2 > i3) {
                window.o = i3 - window.n;
                window.n = 0;
                return new c(qk7.of(window), aVarBuilder.build(), new int[]{0});
            }
            b period = getPeriod(i2, new b(), true);
            period.c = 0;
            aVarBuilder.add(period);
            i2++;
        }
    }

    public boolean equals(@l1b Object obj) {
        int lastWindowIndex;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcg)) {
            return false;
        }
        gcg gcgVar = (gcg) obj;
        if (gcgVar.getWindowCount() != getWindowCount() || gcgVar.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i = 0; i < getWindowCount(); i++) {
            if (!getWindow(i, dVar).equals(gcgVar.getWindow(i, dVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < getPeriodCount(); i2++) {
            if (!getPeriod(i2, bVar, true).equals(gcgVar.getPeriod(i2, bVar2, true))) {
                return false;
            }
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        if (firstWindowIndex != gcgVar.getFirstWindowIndex(true) || (lastWindowIndex = getLastWindowIndex(true)) != gcgVar.getLastWindowIndex(true)) {
            return false;
        }
        while (firstWindowIndex != lastWindowIndex) {
            int nextWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
            if (nextWindowIndex != gcgVar.getNextWindowIndex(firstWindowIndex, 0, true)) {
                return false;
            }
            firstWindowIndex = nextWindowIndex;
        }
        return true;
    }

    public int getFirstWindowIndex(boolean z) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i, b bVar, d dVar, int i2, boolean z) {
        int i3 = getPeriod(i, bVar).c;
        if (getWindow(i3, dVar).o != i) {
            return i + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i3, i2, z);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, dVar).n;
    }

    public int getNextWindowIndex(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == getLastWindowIndex(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == getLastWindowIndex(z) ? getFirstWindowIndex(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public final b getPeriod(int i, b bVar) {
        return getPeriod(i, bVar, false);
    }

    public abstract b getPeriod(int i, b bVar, boolean z);

    public b getPeriodByUid(Object obj, b bVar) {
        return getPeriod(getIndexOfPeriod(obj), bVar, true);
    }

    public abstract int getPeriodCount();

    @f4h
    @Deprecated
    @xp7(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs)")
    public final Pair<Object, Long> getPeriodPosition(d dVar, b bVar, int i, long j) {
        return getPeriodPositionUs(dVar, bVar, i, j);
    }

    public final Pair<Object, Long> getPeriodPositionUs(d dVar, b bVar, int i, long j) {
        return (Pair) r80.checkNotNull(getPeriodPositionUs(dVar, bVar, i, j, 0L));
    }

    public int getPreviousWindowIndex(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == getFirstWindowIndex(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == getFirstWindowIndex(z) ? getLastWindowIndex(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object getUidOfPeriod(int i);

    public final d getWindow(int i, d dVar) {
        return getWindow(i, dVar, 0L);
    }

    public abstract d getWindow(int i, d dVar, long j);

    public abstract int getWindowCount();

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int windowCount = 217 + getWindowCount();
        for (int i = 0; i < getWindowCount(); i++) {
            windowCount = (windowCount * 31) + getWindow(i, dVar).hashCode();
        }
        int periodCount = (windowCount * 31) + getPeriodCount();
        for (int i2 = 0; i2 < getPeriodCount(); i2++) {
            periodCount = (periodCount * 31) + getPeriod(i2, bVar, true).hashCode();
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        while (firstWindowIndex != -1) {
            periodCount = (periodCount * 31) + firstWindowIndex;
            firstWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
        }
        return periodCount;
    }

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i, b bVar, d dVar, int i2, boolean z) {
        return getNextPeriodIndex(i, bVar, dVar, i2, z) == -1;
    }

    @f4h
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int windowCount = getWindowCount();
        d dVar = new d();
        for (int i = 0; i < windowCount; i++) {
            arrayList.add(getWindow(i, dVar, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int periodCount = getPeriodCount();
        b bVar = new b();
        for (int i2 = 0; i2 < periodCount; i2++) {
            arrayList2.add(getPeriod(i2, bVar, false).toBundle());
        }
        int[] iArr = new int[windowCount];
        if (windowCount > 0) {
            iArr[0] = getFirstWindowIndex(true);
        }
        for (int i3 = 1; i3 < windowCount; i3++) {
            iArr[i3] = getNextWindowIndex(iArr[i3 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(b, new fg1(arrayList));
        bundle.putBinder(c, new fg1(arrayList2));
        bundle.putIntArray(d, iArr);
        return bundle;
    }

    @l1b
    @f4h
    @Deprecated
    @xp7(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs, defaultPositionProjectionUs)")
    public final Pair<Object, Long> getPeriodPosition(d dVar, b bVar, int i, long j, long j2) {
        return getPeriodPositionUs(dVar, bVar, i, j, j2);
    }

    @l1b
    public final Pair<Object, Long> getPeriodPositionUs(d dVar, b bVar, int i, long j, long j2) {
        r80.checkIndex(i, 0, getWindowCount());
        getWindow(i, dVar, j2);
        if (j == ij1.b) {
            j = dVar.getDefaultPositionUs();
            if (j == ij1.b) {
                return null;
            }
        }
        int i2 = dVar.n;
        getPeriod(i2, bVar);
        while (i2 < dVar.o && bVar.e != j) {
            int i3 = i2 + 1;
            if (getPeriod(i3, bVar).e > j) {
                break;
            }
            i2 = i3;
        }
        getPeriod(i2, bVar, true);
        long jMin = j - bVar.e;
        long j3 = bVar.d;
        if (j3 != ij1.b) {
            jMin = Math.min(jMin, j3 - 1);
        }
        return Pair.create(r80.checkNotNull(bVar.b), Long.valueOf(Math.max(0L, jMin)));
    }
}
