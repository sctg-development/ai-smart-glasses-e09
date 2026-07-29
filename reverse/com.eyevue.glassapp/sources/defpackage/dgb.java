package defpackage;

import io.reactivex.Observable;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class dgb<T> extends x3<T, Observable<T>> {
    public final long b;
    public final long c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements vgb<T>, p84, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;
        public final vgb<? super Observable<T>> a;
        public final long b;
        public final int c;
        public long d;
        public p84 e;
        public i1h<T> f;
        public volatile boolean m;

        public a(vgb<? super Observable<T>> vgbVar, long j, int i) {
            this.a = vgbVar;
            this.b = j;
            this.c = i;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            i1h<T> i1hVar = this.f;
            if (i1hVar != null) {
                this.f = null;
                i1hVar.onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            i1h<T> i1hVar = this.f;
            if (i1hVar != null) {
                this.f = null;
                i1hVar.onError(th);
            }
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            i1h<T> i1hVarCreate = this.f;
            if (i1hVarCreate == null && !this.m) {
                i1hVarCreate = i1h.create(this.c, this);
                this.f = i1hVarCreate;
                this.a.onNext(i1hVarCreate);
            }
            if (i1hVarCreate != null) {
                i1hVarCreate.onNext(t);
                long j = this.d + 1;
                this.d = j;
                if (j >= this.b) {
                    this.d = 0L;
                    this.f = null;
                    i1hVarCreate.onComplete();
                    if (this.m) {
                        this.e.dispose();
                    }
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.m) {
                this.e.dispose();
            }
        }
    }

    public static final class b<T> extends AtomicBoolean implements vgb<T>, p84, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;
        public long C;
        public p84 F;
        public final vgb<? super Observable<T>> a;
        public final long b;
        public final long c;
        public final int d;
        public long f;
        public volatile boolean m;
        public final AtomicInteger H = new AtomicInteger();
        public final ArrayDeque<i1h<T>> e = new ArrayDeque<>();

        public b(vgb<? super Observable<T>> vgbVar, long j, long j2, int i) {
            this.a = vgbVar;
            this.b = j;
            this.c = j2;
            this.d = i;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.m = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            ArrayDeque<i1h<T>> arrayDeque = this.e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            ArrayDeque<i1h<T>> arrayDeque = this.e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th);
            }
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            ArrayDeque<i1h<T>> arrayDeque = this.e;
            long j = this.f;
            long j2 = this.c;
            if (j % j2 == 0 && !this.m) {
                this.H.getAndIncrement();
                i1h<T> i1hVarCreate = i1h.create(this.d, this);
                arrayDeque.offer(i1hVarCreate);
                this.a.onNext(i1hVarCreate);
            }
            long j3 = this.C + 1;
            Iterator<i1h<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            if (j3 >= this.b) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.m) {
                    this.F.dispose();
                    return;
                }
                this.C = j3 - j2;
            } else {
                this.C = j3;
            }
            this.f = j + 1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.F, p84Var)) {
                this.F = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.H.decrementAndGet() == 0 && this.m) {
                this.F.dispose();
            }
        }
    }

    public dgb(eeb<T> eebVar, long j, long j2, int i) {
        super(eebVar);
        this.b = j;
        this.c = j2;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Observable<T>> vgbVar) {
        if (this.b == this.c) {
            this.a.subscribe(new a(vgbVar, this.b, this.d));
        } else {
            this.a.subscribe(new b(vgbVar, this.b, this.c, this.d));
        }
    }
}
