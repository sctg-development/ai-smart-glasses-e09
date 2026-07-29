package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k6b<T> extends Observable<T> {
    public final kbb<T> a;

    public static final class a<T> extends AtomicReference<p84> implements t7b<T>, p84 {
        private static final long serialVersionUID = -3434801548987643227L;
        public final vgb<? super T> a;

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.t7b, defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.kq4
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // defpackage.kq4
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.a.onNext(t);
            }
        }

        @Override // defpackage.t7b
        public t7b<T> serialize() {
            return new b(this);
        }

        @Override // defpackage.t7b
        public void setCancellable(ho1 ho1Var) {
            setDisposable(new qo1(ho1Var));
        }

        @Override // defpackage.t7b
        public void setDisposable(p84 p84Var) {
            d94.set(this, p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.t7b
        public boolean tryOnError(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.a.onError(th);
                return true;
            } finally {
                dispose();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements t7b<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        public final t7b<T> a;
        public final nb0 b = new nb0();
        public final ucf<T> c = new ucf<>(16);
        public volatile boolean d;

        public b(t7b<T> t7bVar) {
            this.a = t7bVar;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        public void b() {
            t7b<T> t7bVar = this.a;
            ucf<T> ucfVar = this.c;
            nb0 nb0Var = this.b;
            int iAddAndGet = 1;
            while (!t7bVar.isDisposed()) {
                if (nb0Var.get() != null) {
                    ucfVar.clear();
                    t7bVar.onError(nb0Var.terminate());
                    return;
                }
                boolean z = this.d;
                T tPoll = ucfVar.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    t7bVar.onComplete();
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    t7bVar.onNext(tPoll);
                }
            }
            ucfVar.clear();
        }

        @Override // defpackage.t7b, defpackage.p84
        public boolean isDisposed() {
            return this.a.isDisposed();
        }

        @Override // defpackage.kq4
        public void onComplete() {
            if (this.a.isDisposed() || this.d) {
                return;
            }
            this.d = true;
            a();
        }

        @Override // defpackage.kq4
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.kq4
        public void onNext(T t) {
            if (this.a.isDisposed() || this.d) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.a.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                ucf<T> ucfVar = this.c;
                synchronized (ucfVar) {
                    ucfVar.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // defpackage.t7b
        public t7b<T> serialize() {
            return this;
        }

        @Override // defpackage.t7b
        public void setCancellable(ho1 ho1Var) {
            this.a.setCancellable(ho1Var);
        }

        @Override // defpackage.t7b
        public void setDisposable(p84 p84Var) {
            this.a.setDisposable(p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.a.toString();
        }

        @Override // defpackage.t7b
        public boolean tryOnError(Throwable th) {
            if (!this.a.isDisposed() && !this.d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.b.addThrowable(th)) {
                    this.d = true;
                    a();
                    return true;
                }
            }
            return false;
        }
    }

    public k6b(kbb<T> kbbVar) {
        this.a = kbbVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a aVar = new a(vgbVar);
        vgbVar.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
