package defpackage;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes7.dex */
public class ad2<T extends Comparable<? super T>> implements tob<T> {

    @dza
    public final T a;

    @dza
    public final T b;

    public ad2(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "start");
        t08.checkNotNullParameter(t2, "endExclusive");
        this.a = t;
        this.b = t2;
    }

    @Override // defpackage.tob
    public boolean contains(@dza T t) {
        return tob.a.contains(this, t);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof ad2) {
            if (!isEmpty() || !((ad2) obj).isEmpty()) {
                ad2 ad2Var = (ad2) obj;
                if (!t08.areEqual(getStart(), ad2Var.getStart()) || !t08.areEqual(getEndExclusive(), ad2Var.getEndExclusive())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.tob
    @dza
    public T getEndExclusive() {
        return this.b;
    }

    @Override // defpackage.tob
    @dza
    public T getStart() {
        return this.a;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndExclusive().hashCode();
    }

    @Override // defpackage.tob
    public boolean isEmpty() {
        return tob.a.isEmpty(this);
    }

    @dza
    public String toString() {
        return getStart() + "..<" + getEndExclusive();
    }
}
