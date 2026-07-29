package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class pac<E> extends oac<E> implements Iterator<E>, fc8 {
    public static final int F = 8;
    public int C;

    @dza
    public final nac<E> e;

    @k1b
    public E f;
    public boolean m;

    public pac(@dza nac<E> nacVar) {
        super(nacVar.getNode$runtime_release());
        this.e = nacVar;
        this.C = nacVar.getModCount$runtime_release();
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

    private final boolean isCollision(yrg<?> yrgVar) {
        return yrgVar.getBitmap() == 0;
    }

    private final void resetPath(int i, yrg<?> yrgVar, E e, int i2) {
        if (isCollision(yrgVar)) {
            int iIndexOf = a80.indexOf((E[]) yrgVar.getBuffer(), e);
            ic2.m2282assert(iIndexOf != -1);
            b().get(i2).reset(yrgVar.getBuffer(), iIndexOf);
            d(i2);
            return;
        }
        int iIndexOfCellAt$runtime_release = yrgVar.indexOfCellAt$runtime_release(1 << dsg.indexSegment(i, i2 * 5));
        b().get(i2).reset(yrgVar.getBuffer(), iIndexOfCellAt$runtime_release);
        Object obj = yrgVar.getBuffer()[iIndexOfCellAt$runtime_release];
        if (obj instanceof yrg) {
            resetPath(i, (yrg) obj, e, i2 + 1);
        } else {
            d(i2);
        }
    }

    @Override // defpackage.oac, java.util.Iterator
    public E next() {
        checkForComodification();
        E e = (E) super.next();
        this.f = e;
        this.m = true;
        return e;
    }

    @Override // defpackage.oac, java.util.Iterator
    public void remove() {
        checkNextWasInvoked();
        if (hasNext()) {
            E eA = a();
            kug.asMutableCollection(this.e).remove(this.f);
            resetPath(eA != null ? eA.hashCode() : 0, this.e.getNode$runtime_release(), eA, 0);
        } else {
            kug.asMutableCollection(this.e).remove(this.f);
        }
        this.f = null;
        this.m = false;
        this.C = this.e.getModCount$runtime_release();
    }
}
