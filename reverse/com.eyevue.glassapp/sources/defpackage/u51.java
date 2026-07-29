package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class u51<T> implements Iterable<T> {
    public final p1d<? extends T> a;

    public static final class a<T> implements Iterator<T> {
        public final b<T> a;
        public final p1d<? extends T> b;
        public T c;
        public boolean d = true;
        public boolean e = true;
        public Throwable f;
        public boolean m;

        public a(p1d<? extends T> p1dVar, b<T> bVar) {
            this.b = p1dVar;
            this.a = bVar;
        }

        private boolean moveToNext() {
            try {
                if (!this.m) {
                    this.m = true;
                    this.a.d();
                    ww5.fromPublisher(this.b).materialize().subscribe((v76<? super pza<T>>) this.a);
                }
                pza<T> pzaVarTakeNext = this.a.takeNext();
                if (pzaVarTakeNext.isOnNext()) {
                    this.e = false;
                    this.c = pzaVarTakeNext.getValue();
                    return true;
                }
                this.d = false;
                if (pzaVarTakeNext.isOnComplete()) {
                    return false;
                }
                if (!pzaVarTakeNext.isOnError()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable error = pzaVarTakeNext.getError();
                this.f = error;
                throw az4.wrapOrThrow(error);
            } catch (InterruptedException e) {
                this.a.dispose();
                this.f = e;
                throw az4.wrapOrThrow(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f;
            if (th != null) {
                throw az4.wrapOrThrow(th);
            }
            if (this.d) {
                return !this.e || moveToNext();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f;
            if (th != null) {
                throw az4.wrapOrThrow(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.e = true;
            return this.c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    public static final class b<T> extends p94<pza<T>> {
        public final BlockingQueue<pza<T>> b = new ArrayBlockingQueue(1);
        public final AtomicInteger c = new AtomicInteger();

        public void d() {
            this.c.set(1);
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            exd.onError(th);
        }

        public pza<T> takeNext() throws InterruptedException {
            d();
            x51.verifyNonBlocking();
            return this.b.take();
        }

        @Override // defpackage.oof
        public void onNext(pza<T> pzaVar) {
            if (this.c.getAndSet(0) == 1 || !pzaVar.isOnNext()) {
                while (!this.b.offer(pzaVar)) {
                    pza<T> pzaVarPoll = this.b.poll();
                    if (pzaVarPoll != null && !pzaVarPoll.isOnNext()) {
                        pzaVar = pzaVarPoll;
                    }
                }
            }
        }
    }

    public u51(p1d<? extends T> p1dVar) {
        this.a = p1dVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.a, new b());
    }
}
