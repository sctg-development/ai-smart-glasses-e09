package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class ia6<T, R> extends m1<T, R> {

    @h1b
    public final p1d<?>[] c;

    @h1b
    public final Iterable<? extends p1d<?>> d;
    public final im6<? super Object[], R> e;

    public final class a implements im6<T, R> {
        public a() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            R rApply = ia6.this.e.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    public static final class b<T, R> extends AtomicInteger implements cq2<T>, vof {
        private static final long serialVersionUID = 1577321883966341961L;
        public volatile boolean C;
        public final oof<? super R> a;
        public final im6<? super Object[], R> b;
        public final c[] c;
        public final AtomicReferenceArray<Object> d;
        public final AtomicReference<vof> e;
        public final AtomicLong f;
        public final mb0 m;

        public b(oof<? super R> actual, im6<? super Object[], R> combiner, int n) {
            this.a = actual;
            this.b = combiner;
            c[] cVarArr = new c[n];
            for (int i = 0; i < n; i++) {
                cVarArr[i] = new c(this, i);
            }
            this.c = cVarArr;
            this.d = new AtomicReferenceArray<>(n);
            this.e = new AtomicReference<>();
            this.f = new AtomicLong();
            this.m = new mb0();
        }

        public void a(int index) {
            c[] cVarArr = this.c;
            for (int i = 0; i < cVarArr.length; i++) {
                if (i != index) {
                    cVarArr[i].a();
                }
            }
        }

        public void b(int index, boolean nonEmpty) {
            if (nonEmpty) {
                return;
            }
            this.C = true;
            bpf.cancel(this.e);
            a(index);
            q17.onComplete(this.a, this, this.m);
        }

        public void c(int index, Throwable t) {
            this.C = true;
            bpf.cancel(this.e);
            a(index);
            q17.onError(this.a, t, this, this.m);
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.e);
            for (c cVar : this.c) {
                cVar.a();
            }
        }

        public void d(int index, Object o) {
            this.d.set(index, o);
        }

        public void e(p1d<?>[] others, int n) {
            c[] cVarArr = this.c;
            AtomicReference<vof> atomicReference = this.e;
            for (int i = 0; i < n && atomicReference.get() != bpf.CANCELLED; i++) {
                others[i].subscribe(cVarArr[i]);
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            a(-1);
            q17.onComplete(this.a, this, this.m);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.C = true;
            a(-1);
            q17.onError(this.a, t, this, this.m);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.C) {
                return;
            }
            this.e.get().request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.e, this.f, s);
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.e, this.f, n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.C) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t;
            int i = 0;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return false;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                R rApply = this.b.apply(objArr);
                Objects.requireNonNull(rApply, "The combiner returned a null value");
                q17.onNext(this.a, rApply, this, this.m);
                return true;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    public static final class c extends AtomicReference<vof> implements u76<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        public final b<?, ?> a;
        public final int b;
        public boolean c;

        public c(b<?, ?> parent, int index) {
            this.a = parent;
            this.b = index;
        }

        public void a() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.b(this.b, this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.c(this.b, t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            if (!this.c) {
                this.c = true;
            }
            this.a.d(this.b, t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public ia6(@iya vw5<T> source, @iya p1d<?>[] otherArray, im6<? super Object[], R> combiner) {
        super(source);
        this.c = otherArray;
        this.d = null;
        this.e = combiner;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        int length;
        p1d<?>[] p1dVarArr = this.c;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                length = 0;
                for (p1d<?> p1dVar : this.d) {
                    if (length == p1dVarArr.length) {
                        p1dVarArr = (p1d[]) Arrays.copyOf(p1dVarArr, (length >> 1) + length);
                    }
                    int i = length + 1;
                    p1dVarArr[length] = p1dVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                os4.error(th, s);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        if (length == 0) {
            new n36(this.b, new a()).subscribeActual(s);
            return;
        }
        b bVar = new b(s, this.e, length);
        s.onSubscribe(bVar);
        bVar.e(p1dVarArr, length);
        this.b.subscribe((u76) bVar);
    }

    public ia6(@iya vw5<T> source, @iya Iterable<? extends p1d<?>> otherIterable, @iya im6<? super Object[], R> combiner) {
        super(source);
        this.c = null;
        this.d = otherIterable;
        this.e = combiner;
    }
}
