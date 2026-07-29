package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class u4b<T, U extends Collection<? super T>> extends w3<T, U> {
    public final int b;
    public final int c;
    public final sqf<U> d;

    public static final class a<T, U extends Collection<? super T>> implements wgb<T>, o84 {
        public final wgb<? super U> a;
        public final int b;
        public final sqf<U> c;
        public U d;
        public int e;
        public o84 f;

        public a(wgb<? super U> actual, int count, sqf<U> bufferSupplier) {
            this.a = actual;
            this.b = count;
            this.c = bufferSupplier;
        }

        public boolean a() {
            try {
                U u = this.c.get();
                Objects.requireNonNull(u, "Empty buffer supplied");
                this.d = u;
                return true;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d = null;
                o84 o84Var = this.f;
                if (o84Var == null) {
                    ur4.error(th, this.a);
                    return false;
                }
                o84Var.dispose();
                this.a.onError(th);
                return false;
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.f.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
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

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.d = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends AtomicBoolean implements wgb<T>, o84 {
        private static final long serialVersionUID = -8223395059921494546L;
        public final wgb<? super U> a;
        public final int b;
        public final int c;
        public final sqf<U> d;
        public o84 e;
        public final ArrayDeque<U> f = new ArrayDeque<>();
        public long m;

        public b(wgb<? super U> actual, int count, int skip, sqf<U> bufferSupplier) {
            this.a = actual;
            this.b = count;
            this.c = skip;
            this.d = bufferSupplier;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            while (!this.f.isEmpty()) {
                this.a.onNext(this.f.poll());
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.f.clear();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            long j = this.m;
            this.m = 1 + j;
            if (j % ((long) this.c) == 0) {
                try {
                    this.f.offer((U) ((Collection) bz4.nullCheck(this.d.get(), "The bufferSupplier returned a null Collection.")));
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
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

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public u4b(deb<T> source, int count, int skip, sqf<U> bufferSupplier) {
        super(source);
        this.b = count;
        this.c = skip;
        this.d = bufferSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        int i = this.c;
        int i2 = this.b;
        if (i != i2) {
            this.a.subscribe(new b(t, this.b, this.c, this.d));
            return;
        }
        a aVar = new a(t, i2, this.d);
        if (aVar.a()) {
            this.a.subscribe(aVar);
        }
    }
}
