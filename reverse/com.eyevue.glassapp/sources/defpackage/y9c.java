package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class y9c<K, V, T> extends w9c<K, V, T> implements Iterator<T>, fc8 {
    public static final int F = 8;
    public int C;

    @dza
    public final x9c<K, V> e;

    @k1b
    public K f;
    public boolean m;

    public y9c(@dza x9c<K, V> x9cVar, @dza zrg<K, V, T>[] zrgVarArr) {
        super(x9cVar.getNode$runtime_release(), zrgVarArr);
        this.e = x9cVar;
        this.C = x9cVar.getModCount$runtime_release();
    }

    private final void checkForComodification() {
        if (this.e.getModCount$runtime_release() != this.C) {
            throw new ConcurrentModificationException();
        }
    }

    private final void checkNextWasInvoked() {
        if (!this.m) {
            throw new IllegalStateException();
        }
    }

    private final void resetPath(int i, xrg<?, ?> xrgVar, K k, int i2) {
        int i3 = i2 * 5;
        if (i3 > 30) {
            b()[i2].reset(xrgVar.getBuffer$runtime_release(), xrgVar.getBuffer$runtime_release().length, 0);
            while (!t08.areEqual(b()[i2].currentKey(), k)) {
                b()[i2].moveToNextKey();
            }
            d(i2);
            return;
        }
        int iIndexSegment = 1 << esg.indexSegment(i, i3);
        if (xrgVar.hasEntryAt$runtime_release(iIndexSegment)) {
            b()[i2].reset(xrgVar.getBuffer$runtime_release(), xrgVar.entryCount$runtime_release() * 2, xrgVar.entryKeyIndex$runtime_release(iIndexSegment));
            d(i2);
        } else {
            int iNodeIndex$runtime_release = xrgVar.nodeIndex$runtime_release(iIndexSegment);
            xrg<?, ?> xrgVarNodeAtIndex$runtime_release = xrgVar.nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
            b()[i2].reset(xrgVar.getBuffer$runtime_release(), xrgVar.entryCount$runtime_release() * 2, iNodeIndex$runtime_release);
            resetPath(i, xrgVarNodeAtIndex$runtime_release, k, i2 + 1);
        }
    }

    @Override // defpackage.w9c, java.util.Iterator
    public T next() {
        checkForComodification();
        this.f = a();
        this.m = true;
        return (T) super.next();
    }

    @Override // defpackage.w9c, java.util.Iterator
    public void remove() {
        checkNextWasInvoked();
        if (hasNext()) {
            K kA = a();
            kug.asMutableMap(this.e).remove(this.f);
            resetPath(kA != null ? kA.hashCode() : 0, this.e.getNode$runtime_release(), kA, 0);
        } else {
            kug.asMutableMap(this.e).remove(this.f);
        }
        this.f = null;
        this.m = false;
        this.C = this.e.getModCount$runtime_release();
    }

    public final void setValue(K k, V v) {
        if (this.e.containsKey(k)) {
            if (hasNext()) {
                K kA = a();
                this.e.put(k, v);
                resetPath(kA != null ? kA.hashCode() : 0, this.e.getNode$runtime_release(), kA, 0);
            } else {
                this.e.put(k, v);
            }
            this.C = this.e.getModCount$runtime_release();
        }
    }
}
