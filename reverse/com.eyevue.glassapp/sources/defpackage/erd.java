package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public final class erd<T> implements Comparator<T> {

    @dza
    public final Comparator<T> a;

    public erd(@dza Comparator<T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        this.a = comparator;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t2, t);
    }

    @dza
    public final Comparator<T> getComparator() {
        return this.a;
    }

    @Override // java.util.Comparator
    @dza
    public final Comparator<T> reversed() {
        return this.a;
    }
}
