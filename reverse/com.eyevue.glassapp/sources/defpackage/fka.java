package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public final class fka<E> extends l2<E> implements RandomAccess {

    @dza
    public final List<E> a;
    public int b;
    public int c;

    /* JADX WARN: Multi-variable type inference failed */
    public fka(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "list");
        this.a = list;
    }

    @Override // defpackage.l2, java.util.List
    public E get(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, this.c);
        return this.a.get(this.b + i);
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.c;
    }

    public final void move(int i, int i2) {
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.a.size());
        this.b = i;
        this.c = i2 - i;
    }
}
