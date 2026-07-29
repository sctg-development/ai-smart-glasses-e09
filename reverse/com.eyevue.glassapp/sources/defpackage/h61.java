package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public final class h61<T> implements Iterable<T> {
    public final deb<? extends T> a;
    public final int b;

    public static final class a<T> extends AtomicReference<o84> implements wgb<T>, Iterator<T>, o84 {
        private static final long serialVersionUID = 6695226475494099826L;
        public final tcf<T> a;
        public final Lock b;
        public final Condition c;
        public volatile boolean d;
        public volatile Throwable e;

        public a(int batchSize) {
            this.a = new tcf<>(batchSize);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.b = reentrantLock;
            this.c = reentrantLock.newCondition();
        }

        public void a() {
            this.b.lock();
            try {
                this.c.signalAll();
            } finally {
                this.b.unlock();
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z = this.d;
                boolean zIsEmpty = this.a.isEmpty();
                if (z) {
                    Throwable th = this.e;
                    if (th != null) {
                        throw bz4.wrapOrThrow(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    w51.verifyNonBlocking();
                    this.b.lock();
                    while (!this.d && this.a.isEmpty() && !isDisposed()) {
                        try {
                            this.c.await();
                        } catch (Throwable th2) {
                            this.b.unlock();
                            throw th2;
                        }
                    }
                    this.b.unlock();
                } catch (InterruptedException e) {
                    c94.dispose(this);
                    a();
                    throw bz4.wrapOrThrow(e);
                }
            }
            Throwable th3 = this.e;
            if (th3 == null) {
                return false;
            }
            throw bz4.wrapOrThrow(th3);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                return this.a.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.d = true;
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.e = t;
            this.d = true;
            a();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.offer(t);
            a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public h61(deb<? extends T> source, int bufferSize) {
        this.a = source;
        this.b = bufferSize;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe(aVar);
        return aVar;
    }
}
