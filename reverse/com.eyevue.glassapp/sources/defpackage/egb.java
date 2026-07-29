package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class egb<T> extends w3<T, c4b<T>> {
    public final long b;
    public final long c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;
        public final wgb<? super c4b<T>> a;
        public final long b;
        public final int c;
        public final AtomicBoolean d = new AtomicBoolean();
        public long e;
        public o84 f;
        public h1h<T> m;

        public a(wgb<? super c4b<T>> actual, long count, int capacityHint) {
            this.a = actual;
            this.b = count;
            this.c = capacityHint;
            lazySet(1);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            h1h<T> h1hVar = this.m;
            if (h1hVar != null) {
                this.m = null;
                h1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            h1h<T> h1hVar = this.m;
            if (h1hVar != null) {
                this.m = null;
                h1hVar.onError(t);
            }
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            kgb kgbVar;
            h1h<T> h1hVarCreate = this.m;
            if (h1hVarCreate != null || this.d.get()) {
                kgbVar = null;
            } else {
                getAndIncrement();
                h1hVarCreate = h1h.create(this.c, this);
                this.m = h1hVarCreate;
                kgbVar = new kgb(h1hVarCreate);
                this.a.onNext(kgbVar);
            }
            if (h1hVarCreate != null) {
                h1hVarCreate.onNext(t);
                long j = this.e + 1;
                this.e = j;
                if (j >= this.b) {
                    this.e = 0L;
                    this.m = null;
                    h1hVarCreate.onComplete();
                }
                if (kgbVar == null || !kgbVar.a()) {
                    return;
                }
                this.m = null;
                h1hVarCreate.onComplete();
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f.dispose();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements wgb<T>, o84, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;
        public long C;
        public o84 F;
        public final wgb<? super c4b<T>> a;
        public final long b;
        public final long c;
        public final int d;
        public final ArrayDeque<h1h<T>> e = new ArrayDeque<>();
        public final AtomicBoolean f = new AtomicBoolean();
        public long m;

        public b(wgb<? super c4b<T>> actual, long count, long skip, int capacityHint) {
            this.a = actual;
            this.b = count;
            this.c = skip;
            this.d = capacityHint;
            lazySet(1);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.f.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            ArrayDeque<h1h<T>> arrayDeque = this.e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            ArrayDeque<h1h<T>> arrayDeque = this.e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(t);
            }
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            kgb kgbVar;
            ArrayDeque<h1h<T>> arrayDeque = this.e;
            long j = this.m;
            long j2 = this.c;
            if (j % j2 != 0 || this.f.get()) {
                kgbVar = null;
            } else {
                getAndIncrement();
                h1h<T> h1hVarCreate = h1h.create(this.d, this);
                kgbVar = new kgb(h1hVarCreate);
                arrayDeque.offer(h1hVarCreate);
                this.a.onNext(kgbVar);
            }
            long j3 = this.C + 1;
            Iterator<h1h<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            if (j3 >= this.b) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.f.get()) {
                    return;
                } else {
                    this.C = j3 - j2;
                }
            } else {
                this.C = j3;
            }
            this.m = j + 1;
            if (kgbVar == null || !kgbVar.a()) {
                return;
            }
            kgbVar.a.onComplete();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.F, d)) {
                this.F = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.F.dispose();
            }
        }
    }

    public egb(deb<T> source, long count, long skip, int capacityHint) {
        super(source);
        this.b = count;
        this.c = skip;
        this.d = capacityHint;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super c4b<T>> t) {
        if (this.b == this.c) {
            this.a.subscribe(new a(t, this.b, this.d));
        } else {
            this.a.subscribe(new b(t, this.b, this.c, this.d));
        }
    }
}
