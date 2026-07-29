package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes7.dex */
public class bd2<T extends Comparable<? super T>> implements m32<T> {

    @dza
    public final T a;

    @dza
    public final T b;

    public bd2(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "start");
        t08.checkNotNullParameter(t2, "endInclusive");
        this.a = t;
        this.b = t2;
    }

    @Override // defpackage.m32
    public boolean contains(@dza T t) {
        return m32.a.contains(this, t);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof bd2) {
            if (!isEmpty() || !((bd2) obj).isEmpty()) {
                bd2 bd2Var = (bd2) obj;
                if (!t08.areEqual(getStart(), bd2Var.getStart()) || !t08.areEqual(getEndInclusive(), bd2Var.getEndInclusive())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.m32
    @dza
    public T getEndInclusive() {
        return this.b;
    }

    @Override // defpackage.m32
    @dza
    public T getStart() {
        return this.a;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndInclusive().hashCode();
    }

    @Override // defpackage.m32
    public boolean isEmpty() {
        return m32.a.isEmpty(this);
    }

    @dza
    public String toString() {
        return getStart() + ".." + getEndInclusive();
    }
}
