package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class lbc<E> extends kbc<E> implements Iterator<E>, fc8 {
    public static final int F = 8;
    public int C;

    @dza
    public final jbc<E> e;

    @k1b
    public E f;
    public boolean m;

    public lbc(@dza jbc<E> jbcVar) {
        super(jbcVar.getFirstElement$runtime_release(), jbcVar.getHashMapBuilder$runtime_release());
        this.e = jbcVar;
        this.C = jbcVar.getHashMapBuilder$runtime_release().getModCount$runtime_release();
    }

    private final void checkForComodification() {
        if (this.e.getHashMapBuilder$runtime_release().getModCount$runtime_release() != this.C) {
            throw new ConcurrentModificationException();
        }
    }

    private final void checkNextWasInvoked() {
        if (!this.m) {
            throw new IllegalStateException();
        }
    }

    @Override // defpackage.kbc, java.util.Iterator
    public E next() {
        checkForComodification();
        E e = (E) super.next();
        this.f = e;
        this.m = true;
        return e;
    }

    @Override // defpackage.kbc, java.util.Iterator
    public void remove() {
        checkNextWasInvoked();
        kug.asMutableCollection(this.e).remove(this.f);
        this.f = null;
        this.m = false;
        this.C = this.e.getHashMapBuilder$runtime_release().getModCount$runtime_release();
        setIndex$runtime_release(getIndex$runtime_release() - 1);
    }
}
