package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class w9c<K, V, T> implements Iterator<T>, cc8 {
    public static final int d = 8;

    @dza
    public final zrg<K, V, T>[] a;
    public int b;
    public boolean c = true;

    public w9c(@dza xrg<K, V> xrgVar, @dza zrg<K, V, T>[] zrgVarArr) {
        this.a = zrgVarArr;
        zrgVarArr[0].reset(xrgVar.getBuffer$runtime_release(), xrgVar.entryCount$runtime_release() * 2);
        this.b = 0;
        ensureNextEntryIsReady();
    }

    private final void checkHasNext() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void ensureNextEntryIsReady() {
        if (this.a[this.b].hasNextKey()) {
            return;
        }
        for (int i = this.b; -1 < i; i--) {
            int iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            if (iMoveToNextNodeWithData == -1 && this.a[i].hasNextNode()) {
                this.a[i].moveToNextNode();
                iMoveToNextNodeWithData = moveToNextNodeWithData(i);
            }
            if (iMoveToNextNodeWithData != -1) {
                this.b = iMoveToNextNodeWithData;
                return;
            }
            if (i > 0) {
                this.a[i - 1].moveToNextNode();
            }
            this.a[i].reset(xrg.e.getEMPTY$runtime_release().getBuffer$runtime_release(), 0);
        }
        this.c = false;
    }

    private static /* synthetic */ void getHasNext$annotations() {
    }

    private final int moveToNextNodeWithData(int i) {
        if (this.a[i].hasNextKey()) {
            return i;
        }
        if (!this.a[i].hasNextNode()) {
            return -1;
        }
        xrg<? extends K, ? extends V> xrgVarCurrentNode = this.a[i].currentNode();
        if (i == 6) {
            this.a[i + 1].reset(xrgVarCurrentNode.getBuffer$runtime_release(), xrgVarCurrentNode.getBuffer$runtime_release().length);
        } else {
            this.a[i + 1].reset(xrgVarCurrentNode.getBuffer$runtime_release(), xrgVarCurrentNode.entryCount$runtime_release() * 2);
        }
        return moveToNextNodeWithData(i + 1);
    }

    public final K a() {
        checkHasNext();
        return this.a[this.b].currentKey();
    }

    @dza
    public final zrg<K, V, T>[] b() {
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
    public T next() {
        checkHasNext();
        T next = this.a[this.b].next();
        ensureNextEntryIsReady();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
