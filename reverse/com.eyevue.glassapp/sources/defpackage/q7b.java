package defpackage;

import io.reactivex.Observable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class q7b<T> extends pxe<T> implements qo6<T> {
    public final eeb<T> a;
    public final long b;
    public final T c;

    public static final class a<T> implements vgb<T>, p84 {
        public final m1f<? super T> a;
        public final long b;
        public final T c;
        public p84 d;
        public long e;
        public boolean f;

        public a(m1f<? super T> m1fVar, long j, T t) {
            this.a = m1fVar;
            this.b = j;
            this.c = t;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
            } else {
                this.f = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.b) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.dispose();
            this.a.onSuccess(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public q7b(eeb<T> eebVar, long j, T t) {
        this.a = eebVar;
        this.b = j;
        this.c = t;
    }

    @Override // defpackage.qo6
    public Observable<T> fuseToObservable() {
        return exd.onAssembly(new m7b(this.a, this.b, this.c, true));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b, this.c));
    }
}
