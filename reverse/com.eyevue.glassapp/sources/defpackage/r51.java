package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class r51<T> implements Iterable<T> {
    public final p1d<? extends T> a;

    public static final class a<T> extends q94<oza<T>> implements Iterator<T> {
        public final Semaphore b = new Semaphore(0);
        public final AtomicReference<oza<T>> c = new AtomicReference<>();
        public oza<T> d;

        @Override // java.util.Iterator
        public boolean hasNext() {
            oza<T> ozaVar = this.d;
            if (ozaVar != null && ozaVar.isOnError()) {
                throw bz4.wrapOrThrow(this.d.getError());
            }
            oza<T> ozaVar2 = this.d;
            if ((ozaVar2 == null || ozaVar2.isOnNext()) && this.d == null) {
                try {
                    w51.verifyNonBlocking();
                    this.b.acquire();
                    oza<T> andSet = this.c.getAndSet(null);
                    this.d = andSet;
                    if (andSet.isOnError()) {
                        throw bz4.wrapOrThrow(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.d = oza.createOnError(e);
                    throw bz4.wrapOrThrow(e);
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
        public void onError(Throwable e) {
            dxd.onError(e);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // defpackage.oof
        public void onNext(oza<T> args) {
            if (this.c.getAndSet(args) == null) {
                this.b.release();
            }
        }
    }

    public r51(p1d<? extends T> source) {
        this.a = source;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        vw5.fromPublisher(this.a).materialize().subscribe((u76<? super oza<T>>) aVar);
        return aVar;
    }
}
