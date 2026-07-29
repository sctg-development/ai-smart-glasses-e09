package defpackage;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@d17(emulated = true)
@mp4
public final class ck1<K, V> {
    public static final int q = 16;
    public static final int r = 4;
    public static final int s = 0;
    public static final int t = 0;
    public static final qqf<? extends n0.b> u = uqf.ofInstance(new a());
    public static final cl1 v = new cl1(0, 0, 0, 0, 0, 0);
    public static final qqf<n0.b> w = new b();
    public static final jag x = new c();
    public static final int y = -1;

    @tv1
    public arh<? super K, ? super V> f;

    @tv1
    public zz8.t g;

    @tv1
    public zz8.t h;

    @tv1
    public mw4<Object> l;

    @tv1
    public mw4<Object> m;

    @tv1
    public ygd<? super K, ? super V> n;

    @tv1
    public jag o;
    public boolean a = true;
    public int b = -1;
    public int c = -1;
    public long d = -1;
    public long e = -1;
    public long i = -1;
    public long j = -1;
    public long k = -1;
    public qqf<? extends n0.b> p = u;

    public class a implements n0.b {
        @Override // n0.b
        public void recordEviction() {
        }

        @Override // n0.b
        public void recordHits(int count) {
        }

        @Override // n0.b
        public void recordLoadException(long loadTime) {
        }

        @Override // n0.b
        public void recordLoadSuccess(long loadTime) {
        }

        @Override // n0.b
        public void recordMisses(int count) {
        }

        @Override // n0.b
        public cl1 snapshot() {
            return ck1.v;
        }
    }

    public class b implements qqf<n0.b> {
        @Override // defpackage.qqf
        public n0.b get() {
            return new n0.a();
        }
    }

    public class c extends jag {
        @Override // defpackage.jag
        public long read() {
            return 0L;
        }
    }

    public static final class d {
        public static final Logger a = Logger.getLogger(ck1.class.getName());

        private d() {
        }
    }

    public enum e implements ygd<Object, Object> {
        INSTANCE;

        @Override // defpackage.ygd
        public void onRemoval(chd<Object, Object> notification) {
        }
    }

    public enum f implements arh<Object, Object> {
        INSTANCE;

        @Override // defpackage.arh
        public int weigh(Object key, Object value) {
            return 1;
        }
    }

    private ck1() {
    }

    private void checkNonLoadingCache() {
        bqc.checkState(this.k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    private void checkWeightWithWeigher() {
        if (this.f == null) {
            bqc.checkState(this.e == -1, "maximumWeight requires weigher");
        } else if (this.a) {
            bqc.checkState(this.e != -1, "weigher requires maximumWeight");
        } else if (this.e == -1) {
            d.a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    @g17
    public static ck1<Object, Object> from(dk1 spec) {
        return spec.b().q();
    }

    public static ck1<Object, Object> newBuilder() {
        return new ck1<>();
    }

    @g17
    @xe7
    private static long toNanosSaturated(Duration duration) {
        try {
            return duration.toNanos();
        } catch (ArithmeticException unused) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }

    public int a() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public long b() {
        long j = this.j;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public <K1 extends K, V1 extends V> tz8<K1, V1> build(yk1<? super K1, V1> loader) {
        checkWeightWithWeigher();
        return new zz8.n(this, loader);
    }

    public long c() {
        long j = this.i;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    @vn1
    public ck1<K, V> concurrencyLevel(int concurrencyLevel) {
        int i = this.c;
        bqc.checkState(i == -1, "concurrency level was already set to %s", i);
        bqc.checkArgument(concurrencyLevel > 0);
        this.c = concurrencyLevel;
        return this;
    }

    public int d() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public mw4<Object> e() {
        return (mw4) tia.firstNonNull(this.l, f().a());
    }

    @vn1
    @xe7
    @g17
    public ck1<K, V> expireAfterAccess(Duration duration) {
        return expireAfterAccess(toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    @vn1
    @xe7
    @g17
    public ck1<K, V> expireAfterWrite(Duration duration) {
        return expireAfterWrite(toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public zz8.t f() {
        return (zz8.t) tia.firstNonNull(this.g, zz8.t.a);
    }

    public long g() {
        if (this.i == 0 || this.j == 0) {
            return 0L;
        }
        return this.f == null ? this.d : this.e;
    }

    public long h() {
        long j = this.k;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public <K1 extends K, V1 extends V> ygd<K1, V1> i() {
        return (ygd) tia.firstNonNull(this.n, e.INSTANCE);
    }

    @vn1
    public ck1<K, V> initialCapacity(int initialCapacity) {
        int i = this.b;
        bqc.checkState(i == -1, "initial capacity was already set to %s", i);
        bqc.checkArgument(initialCapacity >= 0);
        this.b = initialCapacity;
        return this;
    }

    public qqf<? extends n0.b> j() {
        return this.p;
    }

    public jag k(boolean recordsTime) {
        jag jagVar = this.o;
        if (jagVar != null) {
            return jagVar;
        }
        return recordsTime ? jag.systemTicker() : x;
    }

    public mw4<Object> l() {
        return (mw4) tia.firstNonNull(this.m, m().a());
    }

    public zz8.t m() {
        return (zz8.t) tia.firstNonNull(this.h, zz8.t.a);
    }

    @vn1
    public ck1<K, V> maximumSize(long maximumSize) {
        long j = this.d;
        bqc.checkState(j == -1, "maximum size was already set to %s", j);
        long j2 = this.e;
        bqc.checkState(j2 == -1, "maximum weight was already set to %s", j2);
        bqc.checkState(this.f == null, "maximum size can not be combined with weigher");
        bqc.checkArgument(maximumSize >= 0, "maximum size must not be negative");
        this.d = maximumSize;
        return this;
    }

    @g17
    @vn1
    public ck1<K, V> maximumWeight(long maximumWeight) {
        long j = this.e;
        bqc.checkState(j == -1, "maximum weight was already set to %s", j);
        long j2 = this.d;
        bqc.checkState(j2 == -1, "maximum size was already set to %s", j2);
        bqc.checkArgument(maximumWeight >= 0, "maximum weight must not be negative");
        this.e = maximumWeight;
        return this;
    }

    public <K1 extends K, V1 extends V> arh<K1, V1> n() {
        return (arh) tia.firstNonNull(this.f, f.INSTANCE);
    }

    public boolean o() {
        return this.p == w;
    }

    @g17
    @vn1
    public ck1<K, V> p(mw4<Object> equivalence) {
        mw4<Object> mw4Var = this.l;
        bqc.checkState(mw4Var == null, "key equivalence was already set to %s", mw4Var);
        this.l = (mw4) bqc.checkNotNull(equivalence);
        return this;
    }

    @g17
    @vn1
    public ck1<K, V> q() {
        this.a = false;
        return this;
    }

    @vn1
    public ck1<K, V> r(zz8.t strength) {
        zz8.t tVar = this.g;
        bqc.checkState(tVar == null, "Key strength was already set to %s", tVar);
        this.g = (zz8.t) bqc.checkNotNull(strength);
        return this;
    }

    @vn1
    public ck1<K, V> recordStats() {
        this.p = w;
        return this;
    }

    @vn1
    @xe7
    @g17
    public ck1<K, V> refreshAfterWrite(Duration duration) {
        return refreshAfterWrite(toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> ck1<K1, V1> removalListener(ygd<? super K1, ? super V1> listener) {
        bqc.checkState(this.n == null);
        this.n = (ygd) bqc.checkNotNull(listener);
        return this;
    }

    @vn1
    public ck1<K, V> s(zz8.t strength) {
        zz8.t tVar = this.h;
        bqc.checkState(tVar == null, "Value strength was already set to %s", tVar);
        this.h = (zz8.t) bqc.checkNotNull(strength);
        return this;
    }

    @g17
    @vn1
    public ck1<K, V> softValues() {
        return s(zz8.t.b);
    }

    @g17
    @vn1
    public ck1<K, V> t(mw4<Object> equivalence) {
        mw4<Object> mw4Var = this.m;
        bqc.checkState(mw4Var == null, "value equivalence was already set to %s", mw4Var);
        this.m = (mw4) bqc.checkNotNull(equivalence);
        return this;
    }

    @vn1
    public ck1<K, V> ticker(jag ticker) {
        bqc.checkState(this.o == null);
        this.o = (jag) bqc.checkNotNull(ticker);
        return this;
    }

    public String toString() {
        tia.b stringHelper = tia.toStringHelper(this);
        int i = this.b;
        if (i != -1) {
            stringHelper.add("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            stringHelper.add("concurrencyLevel", i2);
        }
        long j = this.d;
        if (j != -1) {
            stringHelper.add("maximumSize", j);
        }
        long j2 = this.e;
        if (j2 != -1) {
            stringHelper.add("maximumWeight", j2);
        }
        if (this.i != -1) {
            stringHelper.add("expireAfterWrite", this.i + "ns");
        }
        if (this.j != -1) {
            stringHelper.add("expireAfterAccess", this.j + "ns");
        }
        zz8.t tVar = this.g;
        if (tVar != null) {
            stringHelper.add("keyStrength", e80.toLowerCase(tVar.toString()));
        }
        zz8.t tVar2 = this.h;
        if (tVar2 != null) {
            stringHelper.add("valueStrength", e80.toLowerCase(tVar2.toString()));
        }
        if (this.l != null) {
            stringHelper.addValue("keyEquivalence");
        }
        if (this.m != null) {
            stringHelper.addValue("valueEquivalence");
        }
        if (this.n != null) {
            stringHelper.addValue("removalListener");
        }
        return stringHelper.toString();
    }

    @g17
    @vn1
    public ck1<K, V> weakKeys() {
        return r(zz8.t.c);
    }

    @g17
    @vn1
    public ck1<K, V> weakValues() {
        return s(zz8.t.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    @vn1
    public <K1 extends K, V1 extends V> ck1<K1, V1> weigher(arh<? super K1, ? super V1> weigher) {
        bqc.checkState(this.f == null);
        if (this.a) {
            long j = this.d;
            bqc.checkState(j == -1, "weigher can not be combined with maximum size (%s provided)", j);
        }
        this.f = (arh) bqc.checkNotNull(weigher);
        return this;
    }

    @g17
    public static ck1<Object, Object> from(String spec) {
        return from(dk1.parse(spec));
    }

    @vn1
    public ck1<K, V> expireAfterAccess(long duration, TimeUnit unit) {
        long j = this.j;
        bqc.checkState(j == -1, "expireAfterAccess was already set to %s ns", j);
        bqc.checkArgument(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.j = unit.toNanos(duration);
        return this;
    }

    @vn1
    public ck1<K, V> expireAfterWrite(long duration, TimeUnit unit) {
        long j = this.i;
        bqc.checkState(j == -1, "expireAfterWrite was already set to %s ns", j);
        bqc.checkArgument(duration >= 0, "duration cannot be negative: %s %s", duration, unit);
        this.i = unit.toNanos(duration);
        return this;
    }

    @g17
    @vn1
    public ck1<K, V> refreshAfterWrite(long duration, TimeUnit unit) {
        bqc.checkNotNull(unit);
        long j = this.k;
        bqc.checkState(j == -1, "refresh was already set to %s ns", j);
        bqc.checkArgument(duration > 0, "duration must be positive: %s %s", duration, unit);
        this.k = unit.toNanos(duration);
        return this;
    }

    public <K1 extends K, V1 extends V> ak1<K1, V1> build() {
        checkWeightWithWeigher();
        checkNonLoadingCache();
        return new zz8.o(this);
    }
}
