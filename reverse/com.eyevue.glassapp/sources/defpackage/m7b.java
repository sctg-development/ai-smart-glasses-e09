package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class m7b<T> extends x3<T, T> {
    public final long b;
    public final T c;
    public final boolean d;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final long b;
        public final T c;
        public final boolean d;
        public p84 e;
        public long f;
        public boolean m;

        public a(vgb<? super T> vgbVar, long j, T t, boolean z) {
            this.a = vgbVar;
            this.b = j;
            this.c = t;
            this.d = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            T t = this.c;
            if (t == null && this.d) {
                this.a.onError(new NoSuchElementException());
                return;
            }
            if (t != null) {
                this.a.onNext(t);
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
            } else {
                this.m = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            long j = this.f;
            if (j != this.b) {
                this.f = j + 1;
                return;
            }
            this.m = true;
            this.e.dispose();
            this.a.onNext(t);
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public m7b(eeb<T> eebVar, long j, T t, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = t;
        this.d = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d));
    }
}
