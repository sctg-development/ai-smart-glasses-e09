package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@zj7
@qp4
public final class gp4<T> {
    public final a a;

    @tv1
    public final Comparator<T> b;

    public enum a {
        UNORDERED,
        STABLE,
        INSERTION,
        SORTED
    }

    private gp4(a type, @tv1 Comparator<T> comparator) {
        this.a = (a) bqc.checkNotNull(type);
        this.b = comparator;
        bqc.checkState((type == a.SORTED) == (comparator != null));
    }

    public static <S> gp4<S> insertion() {
        return new gp4<>(a.INSERTION, null);
    }

    public static <S extends Comparable<? super S>> gp4<S> natural() {
        return new gp4<>(a.SORTED, wqb.natural());
    }

    public static <S> gp4<S> sorted(Comparator<S> comparator) {
        return new gp4<>(a.SORTED, (Comparator) bqc.checkNotNull(comparator));
    }

    public static <S> gp4<S> stable() {
        return new gp4<>(a.STABLE, null);
    }

    public static <S> gp4<S> unordered() {
        return new gp4<>(a.UNORDERED, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T1 extends T> gp4<T1> a() {
        return this;
    }

    public <K extends T, V> Map<K, V> b(int expectedSize) {
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return lg9.newHashMapWithExpectedSize(expectedSize);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return lg9.newLinkedHashMapWithExpectedSize(expectedSize);
        }
        if (iOrdinal == 3) {
            return lg9.newTreeMap(comparator());
        }
        throw new AssertionError();
    }

    public Comparator<T> comparator() {
        Comparator<T> comparator = this.b;
        if (comparator != null) {
            return comparator;
        }
        throw new UnsupportedOperationException("This ordering does not define a comparator.");
    }

    public boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gp4)) {
            return false;
        }
        gp4 gp4Var = (gp4) obj;
        return this.a == gp4Var.a && v3b.equal(this.b, gp4Var.b);
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b);
    }

    public String toString() {
        tia.b bVarAdd = tia.toStringHelper(this).add("type", this.a);
        Comparator<T> comparator = this.b;
        if (comparator != null) {
            bVarAdd.add("comparator", comparator);
        }
        return bVarAdd.toString();
    }

    public a type() {
        return this.a;
    }
}
