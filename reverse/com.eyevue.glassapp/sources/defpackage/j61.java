package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j61<T> implements Iterable<T> {
    public final deb<T> a;

    public static final class a<T> extends i94<oza<T>> implements Iterator<T> {
        public oza<T> b;
        public final Semaphore c = new Semaphore(0);
        public final AtomicReference<oza<T>> d = new AtomicReference<>();

        @Override // java.util.Iterator
        public boolean hasNext() {
            oza<T> ozaVar = this.b;
            if (ozaVar != null && ozaVar.isOnError()) {
                throw bz4.wrapOrThrow(this.b.getError());
            }
            if (this.b == null) {
                try {
                    w51.verifyNonBlocking();
                    this.c.acquire();
                    oza<T> andSet = this.d.getAndSet(null);
                    this.b = andSet;
                    if (andSet.isOnError()) {
                        throw bz4.wrapOrThrow(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.b = oza.createOnError(e);
                    throw bz4.wrapOrThrow(e);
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            dxd.onError(e);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // defpackage.wgb
        public void onNext(oza<T> args) {
            if (this.d.getAndSet(args) == null) {
                this.c.release();
            }
        }
    }

    public j61(deb<T> source) {
        this.a = source;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        c4b.wrap(this.a).materialize().subscribe(aVar);
        return aVar;
    }
}
