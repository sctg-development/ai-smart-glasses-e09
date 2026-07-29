package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d66<T> extends or2<T> implements v47<T> {
    public static final sqf f = new b();
    public final vw5<T> b;
    public final AtomicReference<i<T>> c;
    public final sqf<? extends f<T>> d;
    public final p1d<T> e;

    public static abstract class a<T> extends AtomicReference<e> implements f<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        public final boolean a;
        public e b;
        public int c;
        public long d;

        public a(boolean eagerTruncate) {
            this.a = eagerTruncate;
            e eVar = new e(null, 0L);
            this.b = eVar;
            set(eVar);
        }

        public final void a(e n) {
            this.b.set(n);
            this.b = n;
            this.c++;
        }

        public final void b(Collection<? super T> collection) {
            e eVarD = d();
            while (true) {
                eVarD = eVarD.get();
                if (eVarD == null) {
                    return;
                }
                Object objG = g(eVarD.a);
                if (k0b.isComplete(objG) || k0b.isError(objG)) {
                    return;
                } else {
                    collection.add((Object) k0b.getValue(objG));
                }
            }
        }

        public Object c(Object value, boolean terminal) {
            return value;
        }

        @Override // d66.f
        public final void complete() {
            Object objC = c(k0b.complete(), true);
            long j = this.d + 1;
            this.d = j;
            a(new e(objC, j));
            m();
        }

        public e d() {
            return get();
        }

        public boolean e() {
            Object obj = this.b.a;
            return obj != null && k0b.isComplete(g(obj));
        }

        @Override // d66.f
        public final void error(Throwable e) {
            Object objC = c(k0b.error(e), true);
            long j = this.d + 1;
            this.d = j;
            a(new e(objC, j));
            m();
        }

        public boolean f() {
            Object obj = this.b.a;
            return obj != null && k0b.isError(g(obj));
        }

        public Object g(Object value) {
            return value;
        }

        public final void h() {
            e eVar = get().get();
            if (eVar == null) {
                throw new IllegalStateException("Empty list!");
            }
            this.c--;
            j(eVar);
        }

        public final void i(int n) {
            e eVar = get();
            while (n > 0) {
                eVar = eVar.get();
                n--;
                this.c--;
            }
            j(eVar);
            e eVar2 = get();
            if (eVar2.get() == null) {
                this.b = eVar2;
            }
        }

        public final void j(e n) {
            if (this.a) {
                e eVar = new e(null, n.b);
                eVar.lazySet(n.get());
                n = eVar;
            }
            set(n);
        }

        public final void k() {
            e eVar = get();
            if (eVar.a != null) {
                e eVar2 = new e(null, 0L);
                eVar2.lazySet(eVar.get());
                set(eVar2);
            }
        }

        public abstract void l();

        public void m() {
            k();
        }

        @Override // d66.f
        public final void next(T value) {
            Object objC = c(k0b.next(value), false);
            long j = this.d + 1;
            this.d = j;
            a(new e(objC, j));
            l();
        }

        @Override // d66.f
        public final void replay(c<T> output) {
            synchronized (output) {
                try {
                    if (output.e) {
                        output.f = true;
                        return;
                    }
                    output.e = true;
                    while (true) {
                        long j = output.get();
                        boolean z = j == Long.MAX_VALUE;
                        e eVarD = (e) output.a();
                        if (eVarD == null) {
                            eVarD = d();
                            output.c = eVarD;
                            wm0.add(output.d, eVarD.b);
                        }
                        long j2 = 0;
                        while (j != 0) {
                            if (!output.isDisposed()) {
                                e eVar = eVarD.get();
                                if (eVar == null) {
                                    break;
                                }
                                Object objG = g(eVar.a);
                                try {
                                    if (k0b.accept(objG, output.b)) {
                                        output.c = null;
                                        return;
                                    } else {
                                        j2++;
                                        j--;
                                        eVarD = eVar;
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    output.c = null;
                                    output.dispose();
                                    if (k0b.isError(objG) || k0b.isComplete(objG)) {
                                        dxd.onError(th);
                                        return;
                                    } else {
                                        output.b.onError(th);
                                        return;
                                    }
                                }
                            } else {
                                output.c = null;
                                return;
                            }
                        }
                        if (j == 0 && output.isDisposed()) {
                            output.c = null;
                            return;
                        }
                        if (j2 != 0) {
                            output.c = eVarD;
                            if (!z) {
                                output.produced(j2);
                            }
                        }
                        synchronized (output) {
                            try {
                                if (!output.f) {
                                    output.e = false;
                                    return;
                                }
                                output.f = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static final class b implements sqf<Object> {
        @Override // defpackage.sqf
        public Object get() {
            return new m(16);
        }
    }

    public static final class c<T> extends AtomicLong implements vof, o84 {
        public static final long m = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        public final i<T> a;
        public final oof<? super T> b;
        public Object c;
        public final AtomicLong d = new AtomicLong();
        public boolean e;
        public boolean f;

        public c(i<T> parent, oof<? super T> child) {
            this.a = parent;
            this.b = child;
        }

        public <U> U a() {
            return (U) this.c;
        }

        @Override // defpackage.vof
        public void cancel() {
            dispose();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.a.c(this);
                this.a.b();
                this.c = null;
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        public long produced(long n) {
            return wm0.producedCancel(this, n);
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (!bpf.validate(n) || wm0.addCancel(this, n) == Long.MIN_VALUE) {
                return;
            }
            wm0.add(this.d, n);
            this.a.b();
            this.a.a.replay(this);
        }
    }

    public static final class d<R, U> extends vw5<R> {
        public final sqf<? extends or2<U>> b;
        public final im6<? super vw5<U>, ? extends p1d<R>> c;

        public final class a implements tu2<o84> {
            public final tof<R> a;

            public a(tof<R> srw) {
                this.a = srw;
            }

            @Override // defpackage.tu2
            public void accept(o84 r) {
                this.a.setResource(r);
            }
        }

        public d(sqf<? extends or2<U>> connectableFactory, im6<? super vw5<U>, ? extends p1d<R>> selector) {
            this.b = connectableFactory;
            this.c = selector;
        }

        @Override // defpackage.vw5
        public void subscribeActual(oof<? super R> child) {
            try {
                or2 or2Var = (or2) bz4.nullCheck(this.b.get(), "The connectableFactory returned a null ConnectableFlowable.");
                try {
                    p1d p1dVar = (p1d) bz4.nullCheck(this.c.apply(or2Var), "The selector returned a null Publisher.");
                    tof tofVar = new tof(child);
                    p1dVar.subscribe(tofVar);
                    or2Var.connect(new a(tofVar));
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    os4.error(th, child);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                os4.error(th2, child);
            }
        }
    }

    public static final class e extends AtomicReference<e> {
        private static final long serialVersionUID = 245354315435971818L;
        public final Object a;
        public final long b;

        public e(Object value, long index) {
            this.a = value;
            this.b = index;
        }
    }

    public interface f<T> {
        void complete();

        void error(Throwable e);

        void next(T value);

        void replay(c<T> output);
    }

    public static final class g<T> implements sqf<f<T>> {
        public final int a;
        public final boolean b;

        public g(int bufferSize, boolean eagerTruncate) {
            this.a = bufferSize;
            this.b = eagerTruncate;
        }

        @Override // defpackage.sqf
        public f<T> get() {
            return new l(this.a, this.b);
        }
    }

    public static final class h<T> implements p1d<T> {
        public final AtomicReference<i<T>> a;
        public final sqf<? extends f<T>> b;

        public h(AtomicReference<i<T>> curr, sqf<? extends f<T>> bufferFactory) {
            this.a = curr;
            this.b = bufferFactory;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> child) {
            i<T> iVar;
            while (true) {
                iVar = this.a.get();
                if (iVar != null) {
                    break;
                }
                try {
                    i<T> iVar2 = new i<>(this.b.get(), this.a);
                    if (fra.a(this.a, null, iVar2)) {
                        iVar = iVar2;
                        break;
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    os4.error(th, child);
                    return;
                }
            }
            c<T> cVar = new c<>(iVar, child);
            child.onSubscribe(cVar);
            iVar.a(cVar);
            if (cVar.isDisposed()) {
                iVar.c(cVar);
            } else {
                iVar.b();
                iVar.a.replay(cVar);
            }
        }
    }

    public static final class i<T> extends AtomicReference<vof> implements u76<T>, o84 {
        public static final c[] C = new c[0];
        public static final c[] F = new c[0];
        private static final long serialVersionUID = 7224554242710036740L;
        public final f<T> a;
        public boolean b;
        public long f;
        public final AtomicReference<i<T>> m;
        public final AtomicInteger e = new AtomicInteger();
        public final AtomicReference<c<T>[]> c = new AtomicReference<>(C);
        public final AtomicBoolean d = new AtomicBoolean();

        public i(f<T> buffer, AtomicReference<i<T>> current) {
            this.a = buffer;
            this.m = current;
        }

        public boolean a(c<T> producer) {
            c<T>[] cVarArr;
            c[] cVarArr2;
            do {
                cVarArr = this.c.get();
                if (cVarArr == F) {
                    return false;
                }
                int length = cVarArr.length;
                cVarArr2 = new c[length + 1];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                cVarArr2[length] = producer;
            } while (!fra.a(this.c, cVarArr, cVarArr2));
            return true;
        }

        public void b() {
            AtomicInteger atomicInteger = this.e;
            if (atomicInteger.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!isDisposed()) {
                vof vofVar = get();
                if (vofVar != null) {
                    long j = this.f;
                    long jMax = j;
                    for (c<T> cVar : this.c.get()) {
                        jMax = Math.max(jMax, cVar.d.get());
                    }
                    long j2 = jMax - j;
                    if (j2 != 0) {
                        this.f = jMax;
                        vofVar.request(j2);
                    }
                }
                iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void c(c<T> p) {
            c<T>[] cVarArr;
            c[] cVarArr2;
            do {
                cVarArr = this.c.get();
                int length = cVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (cVarArr[i].equals(p)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    cVarArr2 = C;
                } else {
                    c[] cVarArr3 = new c[length - 1];
                    System.arraycopy(cVarArr, 0, cVarArr3, 0, i);
                    System.arraycopy(cVarArr, i + 1, cVarArr3, i, (length - i) - 1);
                    cVarArr2 = cVarArr3;
                }
            } while (!fra.a(this.c, cVarArr, cVarArr2));
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.set(F);
            fra.a(this.m, this, null);
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.get() == F;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.complete();
            for (c<T> cVar : this.c.getAndSet(F)) {
                this.a.replay(cVar);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            if (this.b) {
                dxd.onError(e);
                return;
            }
            this.b = true;
            this.a.error(e);
            for (c<T> cVar : this.c.getAndSet(F)) {
                this.a.replay(cVar);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b) {
                return;
            }
            this.a.next(t);
            for (c<T> cVar : this.c.get()) {
                this.a.replay(cVar);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof p) {
            if (bpf.setOnce(this, p)) {
                b();
                for (c<T> cVar : this.c.get()) {
                    this.a.replay(cVar);
                }
            }
        }
    }

    public static final class j<T> implements sqf<f<T>> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;

        public j(int bufferSize, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            this.a = bufferSize;
            this.b = maxAge;
            this.c = unit;
            this.d = scheduler;
            this.e = eagerTruncate;
        }

        @Override // defpackage.sqf
        public f<T> get() {
            return new k(this.a, this.b, this.c, this.d, this.e);
        }
    }

    public static final class k<T> extends a<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        public final int C;
        public final e6e e;
        public final long f;
        public final TimeUnit m;

        public k(int limit, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
            super(eagerTruncate);
            this.e = scheduler;
            this.C = limit;
            this.f = maxAge;
            this.m = unit;
        }

        @Override // d66.a
        public Object c(Object value, boolean terminal) {
            return new bcg(value, terminal ? Long.MAX_VALUE : this.e.now(this.m), this.m);
        }

        @Override // d66.a
        public e d() {
            e eVar;
            long jNow = this.e.now(this.m) - this.f;
            e eVar2 = get();
            e eVar3 = eVar2.get();
            while (true) {
                e eVar4 = eVar3;
                eVar = eVar2;
                eVar2 = eVar4;
                if (eVar2 == null) {
                    break;
                }
                bcg bcgVar = (bcg) eVar2.a;
                if (k0b.isComplete(bcgVar.value()) || k0b.isError(bcgVar.value()) || bcgVar.time() > jNow) {
                    break;
                }
                eVar3 = eVar2.get();
            }
            return eVar;
        }

        @Override // d66.a
        public Object g(Object value) {
            return ((bcg) value).value();
        }

        @Override // d66.a
        public void l() {
            e eVar;
            long jNow = this.e.now(this.m) - this.f;
            e eVar2 = get();
            e eVar3 = eVar2.get();
            int i = 0;
            while (true) {
                e eVar4 = eVar3;
                eVar = eVar2;
                eVar2 = eVar4;
                int i2 = this.c;
                if (i2 > 1) {
                    if (i2 <= this.C) {
                        if (((bcg) eVar2.a).time() > jNow) {
                            break;
                        }
                        i++;
                        this.c--;
                        eVar3 = eVar2.get();
                    } else {
                        i++;
                        this.c = i2 - 1;
                        eVar3 = eVar2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                j(eVar);
            }
        }

        @Override // d66.a
        public void m() {
            e eVar;
            long jNow = this.e.now(this.m) - this.f;
            e eVar2 = get();
            e eVar3 = eVar2.get();
            int i = 0;
            while (true) {
                e eVar4 = eVar3;
                eVar = eVar2;
                eVar2 = eVar4;
                if (this.c <= 1 || ((bcg) eVar2.a).time() > jNow) {
                    break;
                }
                i++;
                this.c--;
                eVar3 = eVar2.get();
            }
            if (i != 0) {
                j(eVar);
            }
        }
    }

    public static final class l<T> extends a<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        public final int e;

        public l(int limit, boolean eagerTruncate) {
            super(eagerTruncate);
            this.e = limit;
        }

        @Override // d66.a
        public void l() {
            if (this.c > this.e) {
                h();
            }
        }
    }

    public static final class m<T> extends ArrayList<Object> implements f<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        public volatile int a;

        public m(int capacityHint) {
            super(capacityHint);
        }

        @Override // d66.f
        public void complete() {
            add(k0b.complete());
            this.a++;
        }

        @Override // d66.f
        public void error(Throwable e) {
            add(k0b.error(e));
            this.a++;
        }

        @Override // d66.f
        public void next(T value) {
            add(k0b.next(value));
            this.a++;
        }

        @Override // d66.f
        public void replay(c<T> output) {
            synchronized (output) {
                try {
                    if (output.e) {
                        output.f = true;
                        return;
                    }
                    output.e = true;
                    oof<? super T> oofVar = output.b;
                    while (!output.isDisposed()) {
                        int i = this.a;
                        Integer num = (Integer) output.a();
                        int iIntValue = num != null ? num.intValue() : 0;
                        long j = output.get();
                        long j2 = j;
                        long j3 = 0;
                        while (j2 != 0 && iIntValue < i) {
                            Object obj = get(iIntValue);
                            try {
                                if (k0b.accept(obj, oofVar) || output.isDisposed()) {
                                    return;
                                }
                                iIntValue++;
                                j2--;
                                j3++;
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                output.dispose();
                                if (k0b.isError(obj) || k0b.isComplete(obj)) {
                                    dxd.onError(th);
                                    return;
                                } else {
                                    oofVar.onError(th);
                                    return;
                                }
                            }
                        }
                        if (j3 != 0) {
                            output.c = Integer.valueOf(iIntValue);
                            if (j != Long.MAX_VALUE) {
                                output.produced(j3);
                            }
                        }
                        synchronized (output) {
                            try {
                                if (!output.f) {
                                    output.e = false;
                                    return;
                                }
                                output.f = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private d66(p1d<T> onSubscribe, vw5<T> source, final AtomicReference<i<T>> current, final sqf<? extends f<T>> bufferFactory) {
        this.e = onSubscribe;
        this.b = source;
        this.c = current;
        this.d = bufferFactory;
    }

    public static <T> or2<T> b(vw5<T> source, final sqf<? extends f<T>> bufferFactory) {
        AtomicReference atomicReference = new AtomicReference();
        return dxd.onAssembly((or2) new d66(new h(atomicReference, bufferFactory), source, atomicReference, bufferFactory));
    }

    public static <T> or2<T> create(vw5<T> source, final int bufferSize, boolean eagerTruncate) {
        return bufferSize == Integer.MAX_VALUE ? createFrom(source) : b(source, new g(bufferSize, eagerTruncate));
    }

    public static <T> or2<T> createFrom(vw5<? extends T> source) {
        return b(source, f);
    }

    public static <U, R> vw5<R> multicastSelector(final sqf<? extends or2<U>> connectableFactory, final im6<? super vw5<U>, ? extends p1d<R>> selector) {
        return new d(connectableFactory, selector);
    }

    @Override // defpackage.or2
    public void connect(tu2<? super o84> connection) {
        i<T> iVar;
        while (true) {
            iVar = this.c.get();
            if (iVar != null && !iVar.isDisposed()) {
                break;
            }
            try {
                i<T> iVar2 = new i<>(this.d.get(), this.c);
                if (fra.a(this.c, iVar, iVar2)) {
                    iVar = iVar2;
                    break;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                throw bz4.wrapOrThrow(th);
            }
        }
        boolean z = !iVar.d.get() && iVar.d.compareAndSet(false, true);
        try {
            connection.accept(iVar);
            if (z) {
                this.b.subscribe((u76) iVar);
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            if (z) {
                iVar.d.compareAndSet(true, false);
            }
            fz4.throwIfFatal(th2);
            throw bz4.wrapOrThrow(th2);
        }
    }

    @Override // defpackage.or2
    public void reset() {
        i<T> iVar = this.c.get();
        if (iVar == null || !iVar.isDisposed()) {
            return;
        }
        fra.a(this.c, iVar, null);
    }

    @Override // defpackage.v47
    public p1d<T> source() {
        return this.b;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.e.subscribe(s);
    }

    public static <T> or2<T> create(vw5<T> source, long maxAge, TimeUnit unit, e6e scheduler, boolean eagerTruncate) {
        return create(source, maxAge, unit, scheduler, Integer.MAX_VALUE, eagerTruncate);
    }

    public static <T> or2<T> create(vw5<T> source, final long maxAge, final TimeUnit unit, final e6e scheduler, final int bufferSize, boolean eagerTruncate) {
        return b(source, new j(bufferSize, maxAge, unit, scheduler, eagerTruncate));
    }
}
