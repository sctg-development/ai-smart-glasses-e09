package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class t4b<T, U extends Collection<? super T>> extends x3<T, U> {
    public final int b;
    public final int c;
    public final Callable<U> d;

    public static final class a<T, U extends Collection<? super T>> implements vgb<T>, p84 {
        public final vgb<? super U> a;
        public final int b;
        public final Callable<U> c;
        public U d;
        public int e;
        public p84 f;

        public a(vgb<? super U> vgbVar, int i, Callable<U> callable) {
            this.a = vgbVar;
            this.b = i;
            this.c = callable;
        }

        public boolean a() {
            try {
                this.d = (U) d3b.requireNonNull(this.c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.d = null;
                p84 p84Var = this.f;
                if (p84Var == null) {
                    vr4.error(th, this.a);
                    return false;
                }
                p84Var.dispose();
                this.a.onError(th);
                return false;
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.f.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            U u = this.d;
            if (u != null) {
                this.d = null;
                if (!u.isEmpty()) {
                    this.a.onNext(u);
                }
                this.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d = null;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            U u = this.d;
            if (u != null) {
                u.add(t);
                int i = this.e + 1;
                this.e = i;
                if (i >= this.b) {
                    this.a.onNext(u);
                    this.e = 0;
                    a();
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends AtomicBoolean implements vgb<T>, p84 {
        private static final long serialVersionUID = -8223395059921494546L;
        public final vgb<? super U> a;
        public final int b;
        public final int c;
        public final Callable<U> d;
        public p84 e;
        public final ArrayDeque<U> f = new ArrayDeque<>();
        public long m;

        public b(vgb<? super U> vgbVar, int i, int i2, Callable<U> callable) {
            this.a = vgbVar;
            this.b = i;
            this.c = i2;
            this.d = callable;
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
            while (!this.f.isEmpty()) {
                this.a.onNext(this.f.poll());
            }
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.f.clear();
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            long j = this.m;
            this.m = 1 + j;
            if (j % ((long) this.c) == 0) {
                try {
                    this.f.offer((U) ((Collection) d3b.requireNonNull(this.d.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
                } catch (Throwable th) {
                    this.f.clear();
                    this.e.dispose();
                    this.a.onError(th);
                    return;
                }
            }
            Iterator<U> it = this.f.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t);
                if (this.b <= next.size()) {
                    it.remove();
                    this.a.onNext(next);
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
    }

    public t4b(eeb<T> eebVar, int i, int i2, Callable<U> callable) {
        super(eebVar);
        this.b = i;
        this.c = i2;
        this.d = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        int i = this.c;
        int i2 = this.b;
        if (i != i2) {
            this.a.subscribe(new b(vgbVar, this.b, this.c, this.d));
            return;
        }
        a aVar = new a(vgbVar, i2, this.d);
        if (aVar.a()) {
            this.a.subscribe(aVar);
        }
    }
}
