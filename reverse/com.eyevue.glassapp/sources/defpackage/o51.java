package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public final class o51<T> implements Iterable<T> {
    public final ww5<T> a;
    public final int b;

    public static final class a<T> extends AtomicReference<vof> implements v76<T>, Iterator<T>, Runnable, p84 {
        private static final long serialVersionUID = 6695226475494099826L;
        public volatile Throwable C;
        public final scf<T> a;
        public final long b;
        public final long c;
        public final Lock d;
        public final Condition e;
        public long f;
        public volatile boolean m;

        public a(int i) {
            this.a = new scf<>(i);
            this.b = i;
            this.c = i - (i >> 2);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.d = reentrantLock;
            this.e = reentrantLock.newCondition();
        }

        public void a() {
            this.d.lock();
            try {
                this.e.signalAll();
            } finally {
                this.d.unlock();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            cpf.cancel(this);
            a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z = this.m;
                boolean zIsEmpty = this.a.isEmpty();
                if (z) {
                    Throwable th = this.C;
                    if (th != null) {
                        throw az4.wrapOrThrow(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                x51.verifyNonBlocking();
                this.d.lock();
                while (!this.m && this.a.isEmpty() && !isDisposed()) {
                    try {
                        try {
                            this.e.await();
                        } catch (InterruptedException e) {
                            run();
                            throw az4.wrapOrThrow(e);
                        }
                    } catch (Throwable th2) {
                        this.d.unlock();
                        throw th2;
                    }
                }
                this.d.unlock();
            }
            Throwable th3 = this.C;
            if (th3 == null) {
                return false;
            }
            throw az4.wrapOrThrow(th3);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == cpf.CANCELLED;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tPoll = this.a.poll();
            long j = this.f + 1;
            if (j == this.c) {
                this.f = 0L;
                get().request(j);
            } else {
                this.f = j;
            }
            return tPoll;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.m = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.C = th;
            this.m = true;
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.a.offer(t)) {
                a();
            } else {
                cpf.cancel(this);
                onError(new rfa("Queue full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, this.b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.lang.Runnable
        public void run() {
            cpf.cancel(this);
            a();
        }
    }

    public o51(ww5<T> ww5Var, int i) {
        this.a = ww5Var;
        this.b = i;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe((v76) aVar);
        return aVar;
    }
}
