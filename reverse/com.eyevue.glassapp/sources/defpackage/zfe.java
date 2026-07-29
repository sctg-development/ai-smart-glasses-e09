package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class zfe<T> extends age<T> implements Iterator<T>, uy2<u1h>, cc8 {
    public int a;

    @k1b
    public T b;

    @k1b
    public Iterator<? extends T> c;

    @k1b
    public uy2<? super u1h> d;

    private final Throwable exceptionalState() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    private final T nextNotReady() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return tr4.a;
    }

    @k1b
    public final uy2<u1h> getNextStep() {
        return this.d;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw exceptionalState();
                }
                Iterator<? extends T> it = this.c;
                t08.checkNotNull(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            uy2<? super u1h> uy2Var = this.d;
            t08.checkNotNull(uy2Var);
            this.d = null;
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return nextNotReady();
        }
        if (i == 2) {
            this.a = 1;
            Iterator<? extends T> it = this.c;
            t08.checkNotNull(it);
            return it.next();
        }
        if (i != 3) {
            throw exceptionalState();
        }
        this.a = 0;
        T t = this.b;
        this.b = null;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        opd.throwOnFailure(obj);
        this.a = 4;
    }

    public final void setNextStep(@k1b uy2<? super u1h> uy2Var) {
        this.d = uy2Var;
    }

    @Override // defpackage.age
    @k1b
    public Object yield(T t, @dza uy2<? super u1h> uy2Var) {
        this.b = t;
        this.a = 3;
        this.d = uy2Var;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return coroutine_suspended == w08.getCOROUTINE_SUSPENDED() ? coroutine_suspended : u1h.a;
    }

    @Override // defpackage.age
    @k1b
    public Object yieldAll(@dza Iterator<? extends T> it, @dza uy2<? super u1h> uy2Var) {
        if (!it.hasNext()) {
            return u1h.a;
        }
        this.c = it;
        this.a = 2;
        this.d = uy2Var;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return coroutine_suspended == w08.getCOROUTINE_SUSPENDED() ? coroutine_suspended : u1h.a;
    }
}
