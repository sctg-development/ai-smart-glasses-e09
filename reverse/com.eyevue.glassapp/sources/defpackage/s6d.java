package defpackage;

import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
@nrf({"ClassVerificationFailure"})
public final class s6d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements m32<T> {
        public final /* synthetic */ Range<T> a;

        public a(Range<T> range) {
            this.a = range;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Z */
        @Override // defpackage.m32
        public boolean contains(@dza Comparable comparable) {
            return m32.a.contains(this, comparable);
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // defpackage.m32
        public Comparable getEndInclusive() {
            return this.a.getUpper();
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // defpackage.m32
        public Comparable getStart() {
            return this.a.getLower();
        }

        @Override // defpackage.m32
        public boolean isEmpty() {
            return m32.a.isEmpty(this);
        }
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> Range<T> and(@dza Range<T> range, @dza Range<T> range2) {
        return range.intersect(range2);
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> Range<T> plus(@dza Range<T> range, @dza T t) {
        return range.extend(t);
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> Range<T> rangeTo(@dza T t, @dza T t2) {
        return new Range<>(t, t2);
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> m32<T> toClosedRange(@dza Range<T> range) {
        return new a(range);
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> Range<T> toRange(@dza m32<T> m32Var) {
        return new Range<>(m32Var.getStart(), m32Var.getEndInclusive());
    }

    @smd(21)
    @dza
    public static final <T extends Comparable<? super T>> Range<T> plus(@dza Range<T> range, @dza Range<T> range2) {
        return range.extend(range2);
    }
}
