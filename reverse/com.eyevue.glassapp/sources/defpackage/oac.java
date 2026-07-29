package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class oac<E> implements Iterator<E>, cc8 {
    public static final int d = 8;

    @dza
    public final List<bsg<E>> a;
    public int b;
    public boolean c;

    public oac(@dza yrg<E> yrgVar) {
        List<bsg<E>> listMutableListOf = t82.mutableListOf(new bsg());
        this.a = listMutableListOf;
        this.c = true;
        bsg.reset$default(listMutableListOf.get(0), yrgVar.getBuffer(), 0, 2, null);
        this.b = 0;
        ensureNextElementIsReady();
    }

    private final void ensureNextElementIsReady() {
        if (this.a.get(this.b).hasNextElement()) {
            return;
        }
        for (int i = this.b; -1 < i; i--) {
            int iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            if (iMoveToNextNodeWithData == -1 && this.a.get(i).hasNextCell()) {
                this.a.get(i).moveToNextCell();
                iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            }
            if (iMoveToNextNodeWithData != -1) {
                this.b = iMoveToNextNodeWithData;
                return;
            }
            if (i > 0) {
                this.a.get(i - 1).moveToNextCell();
            }
            this.a.get(i).reset(yrg.d.getEMPTY$runtime_release().getBuffer(), 0);
        }
        this.c = false;
    }

    private static /* synthetic */ void getHasNext$annotations() {
    }

    private final int moveToNextNodeWithData(int i) {
        if (this.a.get(i).hasNextElement()) {
            return i;
        }
        if (!this.a.get(i).hasNextNode()) {
            return -1;
        }
        yrg<? extends E> yrgVarCurrentNode = this.a.get(i).currentNode();
        int i2 = i + 1;
        if (i2 == this.a.size()) {
            this.a.add(new bsg<>());
        }
        bsg.reset$default(this.a.get(i2), yrgVarCurrentNode.getBuffer(), 0, 2, null);
        return moveToNextNodeWithData(i2);
    }

    public final E a() {
        ic2.m2282assert(hasNext());
        return this.a.get(this.b).currentElement();
    }

    @dza
    public final List<bsg<E>> b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d(int i) {
        this.b = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public E next() {
        if (!this.c) {
            throw new NoSuchElementException();
        }
        E eNextElement = this.a.get(this.b).nextElement();
        ensureNextElementIsReady();
        return eNextElement;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
