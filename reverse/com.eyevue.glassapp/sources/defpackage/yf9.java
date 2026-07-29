package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@i48
@np4
public final class yf9 {
    public static final int g = 16;
    public static final int h = 4;
    public static final int i = -1;
    public boolean a;
    public int b = -1;
    public int c = -1;

    @tv1
    public zf9.p d;

    @tv1
    public zf9.p e;

    @tv1
    public mw4<Object> f;

    public enum a {
        VALUE
    }

    public int a() {
        int i2 = this.c;
        if (i2 == -1) {
            return 4;
        }
        return i2;
    }

    public int b() {
        int i2 = this.b;
        if (i2 == -1) {
            return 16;
        }
        return i2;
    }

    public mw4<Object> c() {
        return (mw4) tia.firstNonNull(this.f, d().a());
    }

    @vn1
    public yf9 concurrencyLevel(int concurrencyLevel) {
        int i2 = this.c;
        bqc.checkState(i2 == -1, "concurrency level was already set to %s", i2);
        bqc.checkArgument(concurrencyLevel > 0);
        this.c = concurrencyLevel;
        return this;
    }

    public zf9.p d() {
        return (zf9.p) tia.firstNonNull(this.d, zf9.p.a);
    }

    public zf9.p e() {
        return (zf9.p) tia.firstNonNull(this.e, zf9.p.a);
    }

    @g17
    @vn1
    public yf9 f(mw4<Object> equivalence) {
        mw4<Object> mw4Var = this.f;
        bqc.checkState(mw4Var == null, "key equivalence was already set to %s", mw4Var);
        this.f = (mw4) bqc.checkNotNull(equivalence);
        this.a = true;
        return this;
    }

    public yf9 g(zf9.p strength) {
        zf9.p pVar = this.d;
        bqc.checkState(pVar == null, "Key strength was already set to %s", pVar);
        this.d = (zf9.p) bqc.checkNotNull(strength);
        if (strength != zf9.p.a) {
            this.a = true;
        }
        return this;
    }

    public yf9 h(zf9.p strength) {
        zf9.p pVar = this.e;
        bqc.checkState(pVar == null, "Value strength was already set to %s", pVar);
        this.e = (zf9.p) bqc.checkNotNull(strength);
        if (strength != zf9.p.a) {
            this.a = true;
        }
        return this;
    }

    @vn1
    public yf9 initialCapacity(int initialCapacity) {
        int i2 = this.b;
        bqc.checkState(i2 == -1, "initial capacity was already set to %s", i2);
        bqc.checkArgument(initialCapacity >= 0);
        this.b = initialCapacity;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> makeMap() {
        return !this.a ? new ConcurrentHashMap(b(), 0.75f, a()) : zf9.b(this);
    }

    public String toString() {
        tia.b stringHelper = tia.toStringHelper(this);
        int i2 = this.b;
        if (i2 != -1) {
            stringHelper.add("initialCapacity", i2);
        }
        int i3 = this.c;
        if (i3 != -1) {
            stringHelper.add("concurrencyLevel", i3);
        }
        zf9.p pVar = this.d;
        if (pVar != null) {
            stringHelper.add("keyStrength", e80.toLowerCase(pVar.toString()));
        }
        zf9.p pVar2 = this.e;
        if (pVar2 != null) {
            stringHelper.add("valueStrength", e80.toLowerCase(pVar2.toString()));
        }
        if (this.f != null) {
            stringHelper.addValue("keyEquivalence");
        }
        return stringHelper.toString();
    }

    @g17
    @vn1
    public yf9 weakKeys() {
        return g(zf9.p.b);
    }

    @g17
    @vn1
    public yf9 weakValues() {
        return h(zf9.p.b);
    }
}
