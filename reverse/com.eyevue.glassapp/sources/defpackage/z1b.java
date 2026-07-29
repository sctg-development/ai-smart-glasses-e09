package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class z1b<T> extends wqb<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final wqb<? super T> c;

    public z1b(wqb<? super T> ordering) {
        this.c = ordering;
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@tv1 T left, @tv1 T right) {
        if (left == right) {
            return 0;
        }
        if (left == null) {
            return -1;
        }
        if (right == null) {
            return 1;
        }
        return this.c.compare(left, right);
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof z1b) {
            return this.c.equals(((z1b) object).c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ 957692532;
    }

    @Override // defpackage.wqb
    public <S extends T> wqb<S> nullsFirst() {
        return this;
    }

    @Override // defpackage.wqb
    public <S extends T> wqb<S> nullsLast() {
        return this.c.nullsLast();
    }

    @Override // defpackage.wqb
    public <S extends T> wqb<S> reverse() {
        return this.c.reverse().nullsLast();
    }

    public String toString() {
        return this.c + ".nullsFirst()";
    }
}
