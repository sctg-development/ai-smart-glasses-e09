package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class i61<T> implements Iterable<T> {
    public final eeb<T> a;

    public static final class a<T> extends j94<pza<T>> implements Iterator<T> {
        public pza<T> b;
        public final Semaphore c = new Semaphore(0);
        public final AtomicReference<pza<T>> d = new AtomicReference<>();

        @Override // java.util.Iterator
        public boolean hasNext() {
            pza<T> pzaVar = this.b;
            if (pzaVar != null && pzaVar.isOnError()) {
                throw az4.wrapOrThrow(this.b.getError());
            }
            if (this.b == null) {
                try {
                    x51.verifyNonBlocking();
                    this.c.acquire();
                    pza<T> andSet = this.d.getAndSet(null);
                    this.b = andSet;
                    if (andSet.isOnError()) {
                        throw az4.wrapOrThrow(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.b = pza.createOnError(e);
                    throw az4.wrapOrThrow(e);
                }
            }
            return this.b.isOnNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T value = this.b.getValue();
            this.b = null;
            return value;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            exd.onError(th);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // defpackage.vgb
        public void onNext(pza<T> pzaVar) {
            if (this.d.getAndSet(pzaVar) == null) {
                this.c.release();
            }
        }
    }

    public i61(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        Observable.wrap(this.a).materialize().subscribe(aVar);
        return aVar;
    }
}
