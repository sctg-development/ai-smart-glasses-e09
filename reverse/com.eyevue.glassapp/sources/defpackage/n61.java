package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class n61<T> implements Iterable<T> {
    public final deb<T> a;

    public static final class a<T> implements Iterator<T> {
        public final b<T> a;
        public final deb<T> b;
        public T c;
        public boolean d = true;
        public boolean e = true;
        public Throwable f;
        public boolean m;

        public a(deb<T> items, b<T> observer) {
            this.b = items;
            this.a = observer;
        }

        private boolean moveToNext() {
            if (!this.m) {
                this.m = true;
                this.a.b();
                new tab(this.b).subscribe(this.a);
            }
            try {
                oza<T> ozaVarTakeNext = this.a.takeNext();
                if (ozaVarTakeNext.isOnNext()) {
                    this.e = false;
                    this.c = ozaVarTakeNext.getValue();
                    return true;
                }
                this.d = false;
                if (ozaVarTakeNext.isOnComplete()) {
                    return false;
                }
                Throwable error = ozaVarTakeNext.getError();
                this.f = error;
                throw bz4.wrapOrThrow(error);
            } catch (InterruptedException e) {
                this.a.dispose();
                this.f = e;
                throw bz4.wrapOrThrow(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f;
            if (th != null) {
                throw bz4.wrapOrThrow(th);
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
                throw bz4.wrapOrThrow(th);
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

    public static final class b<T> extends i94<oza<T>> {
        public final BlockingQueue<oza<T>> b = new ArrayBlockingQueue(1);
        public final AtomicInteger c = new AtomicInteger();

        public void b() {
            this.c.set(1);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            dxd.onError(e);
        }

        public oza<T> takeNext() throws InterruptedException {
            b();
            w51.verifyNonBlocking();
            return this.b.take();
        }

        @Override // defpackage.wgb
        public void onNext(oza<T> args) {
            if (this.c.getAndSet(0) == 1 || !args.isOnNext()) {
                while (!this.b.offer(args)) {
                    oza<T> ozaVarPoll = this.b.poll();
                    if (ozaVarPoll != null && !ozaVarPoll.isOnNext()) {
                        args = ozaVarPoll;
                    }
                }
            }
        }
    }

    public n61(deb<T> source) {
        this.a = source;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.a, new b());
    }
}
