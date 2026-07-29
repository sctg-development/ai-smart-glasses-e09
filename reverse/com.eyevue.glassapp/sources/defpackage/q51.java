package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class q51<T> implements Iterable<T> {
    public final p1d<? extends T> a;

    public static final class a<T> extends p94<pza<T>> implements Iterator<T> {
        public final Semaphore b = new Semaphore(0);
        public final AtomicReference<pza<T>> c = new AtomicReference<>();
        public pza<T> d;

        @Override // java.util.Iterator
        public boolean hasNext() {
            pza<T> pzaVar = this.d;
            if (pzaVar != null && pzaVar.isOnError()) {
                throw az4.wrapOrThrow(this.d.getError());
            }
            pza<T> pzaVar2 = this.d;
            if ((pzaVar2 == null || pzaVar2.isOnNext()) && this.d == null) {
                try {
                    x51.verifyNonBlocking();
                    this.b.acquire();
                    pza<T> andSet = this.c.getAndSet(null);
                    this.d = andSet;
                    if (andSet.isOnError()) {
                        throw az4.wrapOrThrow(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.d = pza.createOnError(e);
                    throw az4.wrapOrThrow(e);
                }
            }
            return this.d.isOnNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext() || !this.d.isOnNext()) {
                throw new NoSuchElementException();
            }
            T value = this.d.getValue();
            this.d = null;
            return value;
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            exd.onError(th);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // defpackage.oof
        public void onNext(pza<T> pzaVar) {
            if (this.c.getAndSet(pzaVar) == null) {
                this.b.release();
            }
        }
    }

    public q51(p1d<? extends T> p1dVar) {
        this.a = p1dVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        ww5.fromPublisher(this.a).materialize().subscribe((v76<? super pza<T>>) aVar);
        return aVar;
    }
}
