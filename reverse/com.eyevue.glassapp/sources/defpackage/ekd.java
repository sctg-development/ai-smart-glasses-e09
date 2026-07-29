package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ekd<T> extends b56<T> {
    public static final Object[] e = new Object[0];
    public static final c[] f = new c[0];
    public static final c[] m = new c[0];
    public final b<T> b;
    public boolean c;
    public final AtomicReference<c<T>[]> d = new AtomicReference<>(f);

    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;

        public a(T t) {
            this.a = t;
        }
    }

    public interface b<T> {
        void complete();

        void error(Throwable th);

        Throwable getError();

        @g1b
        T getValue();

        T[] getValues(T[] tArr);

        boolean isDone();

        void next(T t);

        void replay(c<T> cVar);

        int size();

        void trimHead();
    }

    public static final class c<T> extends AtomicInteger implements vof {
        private static final long serialVersionUID = 466549804534799122L;
        public final oof<? super T> a;
        public final ekd<T> b;
        public Object c;
        public final AtomicLong d = new AtomicLong();
        public volatile boolean e;
        public long f;

        public c(oof<? super T> oofVar, ekd<T> ekdVar) {
            this.a = oofVar;
            this.b = ekdVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.b.d(this);
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.d, j);
                this.b.b.replay(this);
            }
        }
    }

    public static final class d<T> implements b<T> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final d6e d;
        public int e;
        public volatile f<T> f;
        public f<T> g;
        public Throwable h;
        public volatile boolean i;

        public d(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = d3b.verifyPositive(i, "maxSize");
            this.b = d3b.verifyPositive(j, "maxAge");
            this.c = (TimeUnit) d3b.requireNonNull(timeUnit, "unit is null");
            this.d = (d6e) d3b.requireNonNull(d6eVar, "scheduler is null");
            f<T> fVar = new f<>(null, 0L);
            this.g = fVar;
            this.f = fVar;
        }

        public f<T> a() {
            f<T> fVar;
            f<T> fVar2 = this.f;
            long jNow = this.d.now(this.c) - this.b;
            f<T> fVar3 = fVar2.get();
            while (true) {
                f<T> fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || fVar2.b > jNow) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        public int b(f<T> fVar) {
            int i = 0;
            while (i != Integer.MAX_VALUE && (fVar = fVar.get()) != null) {
                i++;
            }
            return i;
        }

        public void c() {
            int i = this.e;
            if (i > this.a) {
                this.e = i - 1;
                this.f = this.f.get();
            }
            long jNow = this.d.now(this.c) - this.b;
            f<T> fVar = this.f;
            while (this.e > 1) {
                f<T> fVar2 = fVar.get();
                if (fVar2 == null) {
                    this.f = fVar;
                    return;
                } else if (fVar2.b > jNow) {
                    this.f = fVar;
                    return;
                } else {
                    this.e--;
                    fVar = fVar2;
                }
            }
            this.f = fVar;
        }

        @Override // ekd.b
        public void complete() {
            d();
            this.i = true;
        }

        public void d() {
            long jNow = this.d.now(this.c) - this.b;
            f<T> fVar = this.f;
            while (true) {
                f<T> fVar2 = fVar.get();
                if (fVar2 == null) {
                    if (fVar.a != null) {
                        this.f = new f<>(null, 0L);
                        return;
                    } else {
                        this.f = fVar;
                        return;
                    }
                }
                if (fVar2.b > jNow) {
                    if (fVar.a == null) {
                        this.f = fVar;
                        return;
                    }
                    f<T> fVar3 = new f<>(null, 0L);
                    fVar3.lazySet(fVar.get());
                    this.f = fVar3;
                    return;
                }
                fVar = fVar2;
            }
        }

        @Override // ekd.b
        public void error(Throwable th) {
            d();
            this.h = th;
            this.i = true;
        }

        @Override // ekd.b
        public Throwable getError() {
            return this.h;
        }

        @Override // ekd.b
        @g1b
        public T getValue() {
            f<T> fVar = this.f;
            while (true) {
                f<T> fVar2 = fVar.get();
                if (fVar2 == null) {
                    break;
                }
                fVar = fVar2;
            }
            if (fVar.b < this.d.now(this.c) - this.b) {
                return null;
            }
            return fVar.a;
        }

        @Override // ekd.b
        public T[] getValues(T[] tArr) {
            f<T> fVarA = a();
            int iB = b(fVarA);
            if (iB != 0) {
                if (tArr.length < iB) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iB));
                }
                for (int i = 0; i != iB; i++) {
                    fVarA = fVarA.get();
                    tArr[i] = fVarA.a;
                }
                if (tArr.length > iB) {
                    tArr[iB] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        @Override // ekd.b
        public boolean isDone() {
            return this.i;
        }

        @Override // ekd.b
        public void next(T t) {
            f<T> fVar = new f<>(t, this.d.now(this.c));
            f<T> fVar2 = this.g;
            this.g = fVar;
            this.e++;
            fVar2.set(fVar);
            c();
        }

        @Override // ekd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = cVar.a;
            f<T> fVarA = (f) cVar.c;
            if (fVarA == null) {
                fVarA = a();
            }
            long j = cVar.f;
            int iAddAndGet = 1;
            do {
                long j2 = cVar.d.get();
                while (j != j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    boolean z = this.i;
                    f<T> fVar = fVarA.get();
                    boolean z2 = fVar == null;
                    if (z && z2) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th = this.h;
                        if (th == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th);
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(fVar.a);
                    j++;
                    fVarA = fVar;
                }
                if (j == j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    if (this.i && fVarA.get() == null) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th2 = this.h;
                        if (th2 == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.c = fVarA;
                cVar.f = j;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // ekd.b
        public int size() {
            return b(a());
        }

        @Override // ekd.b
        public void trimHead() {
            if (this.f.a != null) {
                f<T> fVar = new f<>(null, 0L);
                fVar.lazySet(this.f.get());
                this.f = fVar;
            }
        }
    }

    public static final class e<T> implements b<T> {
        public final int a;
        public int b;
        public volatile a<T> c;
        public a<T> d;
        public Throwable e;
        public volatile boolean f;

        public e(int i) {
            this.a = d3b.verifyPositive(i, "maxSize");
            a<T> aVar = new a<>(null);
            this.d = aVar;
            this.c = aVar;
        }

        public void a() {
            int i = this.b;
            if (i > this.a) {
                this.b = i - 1;
                this.c = this.c.get();
            }
        }

        @Override // ekd.b
        public void complete() {
            trimHead();
            this.f = true;
        }

        @Override // ekd.b
        public void error(Throwable th) {
            this.e = th;
            trimHead();
            this.f = true;
        }

        @Override // ekd.b
        public Throwable getError() {
            return this.e;
        }

        @Override // ekd.b
        public T getValue() {
            a<T> aVar = this.c;
            while (true) {
                a<T> aVar2 = aVar.get();
                if (aVar2 == null) {
                    return aVar.a;
                }
                aVar = aVar2;
            }
        }

        @Override // ekd.b
        public T[] getValues(T[] tArr) {
            a<T> aVar = this.c;
            a<T> aVar2 = aVar;
            int i = 0;
            while (true) {
                aVar2 = aVar2.get();
                if (aVar2 == null) {
                    break;
                }
                i++;
            }
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            for (int i2 = 0; i2 < i; i2++) {
                aVar = aVar.get();
                tArr[i2] = aVar.a;
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // ekd.b
        public boolean isDone() {
            return this.f;
        }

        @Override // ekd.b
        public void next(T t) {
            a<T> aVar = new a<>(t);
            a<T> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.set(aVar);
            a();
        }

        @Override // ekd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = cVar.a;
            a<T> aVar = (a) cVar.c;
            if (aVar == null) {
                aVar = this.c;
            }
            long j = cVar.f;
            int iAddAndGet = 1;
            do {
                long j2 = cVar.d.get();
                while (j != j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    boolean z = this.f;
                    a<T> aVar2 = aVar.get();
                    boolean z2 = aVar2 == null;
                    if (z && z2) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th = this.e;
                        if (th == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th);
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(aVar2.a);
                    j++;
                    aVar = aVar2;
                }
                if (j == j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    if (this.f && aVar.get() == null) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th2 = this.e;
                        if (th2 == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.c = aVar;
                cVar.f = j;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // ekd.b
        public int size() {
            a<T> aVar = this.c;
            int i = 0;
            while (i != Integer.MAX_VALUE && (aVar = aVar.get()) != null) {
                i++;
            }
            return i;
        }

        @Override // ekd.b
        public void trimHead() {
            if (this.c.a != null) {
                a<T> aVar = new a<>(null);
                aVar.lazySet(this.c.get());
                this.c = aVar;
            }
        }
    }

    public static final class f<T> extends AtomicReference<f<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;
        public final long b;

        public f(T t, long j) {
            this.a = t;
            this.b = j;
        }
    }

    public static final class g<T> implements b<T> {
        public final List<T> a;
        public Throwable b;
        public volatile boolean c;
        public volatile int d;

        public g(int i) {
            this.a = new ArrayList(d3b.verifyPositive(i, "capacityHint"));
        }

        @Override // ekd.b
        public void complete() {
            this.c = true;
        }

        @Override // ekd.b
        public void error(Throwable th) {
            this.b = th;
            this.c = true;
        }

        @Override // ekd.b
        public Throwable getError() {
            return this.b;
        }

        @Override // ekd.b
        @g1b
        public T getValue() {
            int i = this.d;
            if (i == 0) {
                return null;
            }
            return this.a.get(i - 1);
        }

        @Override // ekd.b
        public T[] getValues(T[] tArr) {
            int i = this.d;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<T> list = this.a;
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            for (int i2 = 0; i2 < i; i2++) {
                tArr[i2] = list.get(i2);
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // ekd.b
        public boolean isDone() {
            return this.c;
        }

        @Override // ekd.b
        public void next(T t) {
            this.a.add(t);
            this.d++;
        }

        @Override // ekd.b
        public void replay(c<T> cVar) {
            int iIntValue;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<T> list = this.a;
            oof<? super T> oofVar = cVar.a;
            Integer num = (Integer) cVar.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.c = 0;
            }
            long j = cVar.f;
            int iAddAndGet = 1;
            do {
                long j2 = cVar.d.get();
                while (j != j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    boolean z = this.c;
                    int i = this.d;
                    if (z && iIntValue == i) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th = this.b;
                        if (th == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th);
                            return;
                        }
                    }
                    if (iIntValue == i) {
                        break;
                    }
                    oofVar.onNext(list.get(iIntValue));
                    iIntValue++;
                    j++;
                }
                if (j == j2) {
                    if (cVar.e) {
                        cVar.c = null;
                        return;
                    }
                    boolean z2 = this.c;
                    int i2 = this.d;
                    if (z2 && iIntValue == i2) {
                        cVar.c = null;
                        cVar.e = true;
                        Throwable th2 = this.b;
                        if (th2 == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(th2);
                            return;
                        }
                    }
                }
                cVar.c = Integer.valueOf(iIntValue);
                cVar.f = j;
                iAddAndGet = cVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // ekd.b
        public int size() {
            return this.d;
        }

        @Override // ekd.b
        public void trimHead() {
        }
    }

    public ekd(b<T> bVar) {
        this.b = bVar;
    }

    public static <T> ekd<T> c() {
        return new ekd<>(new e(Integer.MAX_VALUE));
    }

    @yv1
    @hya
    public static <T> ekd<T> create() {
        return new ekd<>(new g(16));
    }

    @yv1
    @hya
    public static <T> ekd<T> createWithSize(int i) {
        return new ekd<>(new e(i));
    }

    @yv1
    @hya
    public static <T> ekd<T> createWithTime(long j, TimeUnit timeUnit, d6e d6eVar) {
        return new ekd<>(new d(Integer.MAX_VALUE, j, timeUnit, d6eVar));
    }

    @yv1
    @hya
    public static <T> ekd<T> createWithTimeAndSize(long j, TimeUnit timeUnit, d6e d6eVar, int i) {
        return new ekd<>(new d(i, j, timeUnit, d6eVar));
    }

    public boolean b(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.d.get();
            if (cVarArr == m) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!fra.a(this.d, cVarArr, cVarArr2));
        return true;
    }

    public void cleanupBuffer() {
        this.b.trimHead();
    }

    public void d(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.d.get();
            if (cVarArr == m || cVarArr == f) {
                return;
            }
            int length = cVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cVarArr[i] == cVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                cVarArr2 = f;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i);
                System.arraycopy(cVarArr, i + 1, cVarArr3, i, (length - i) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!fra.a(this.d, cVarArr, cVarArr2));
    }

    public int e() {
        return this.b.size();
    }

    public int f() {
        return this.d.get().length;
    }

    @Override // defpackage.b56
    @g1b
    public Throwable getThrowable() {
        b<T> bVar = this.b;
        if (bVar.isDone()) {
            return bVar.getError();
        }
        return null;
    }

    public T getValue() {
        return this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        Object[] objArr = e;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        b<T> bVar = this.b;
        return bVar.isDone() && bVar.getError() == null;
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.d.get().length != 0;
    }

    @Override // defpackage.b56
    public boolean hasThrowable() {
        b<T> bVar = this.b;
        return bVar.isDone() && bVar.getError() != null;
    }

    public boolean hasValue() {
        return this.b.size() != 0;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        b<T> bVar = this.b;
        bVar.complete();
        for (c<T> cVar : this.d.getAndSet(m)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            exd.onError(th);
            return;
        }
        this.c = true;
        b<T> bVar = this.b;
        bVar.error(th);
        for (c<T> cVar : this.d.getAndSet(m)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            return;
        }
        b<T> bVar = this.b;
        bVar.next(t);
        for (c<T> cVar : this.d.get()) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (this.c) {
            vofVar.cancel();
        } else {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        c<T> cVar = new c<>(oofVar, this);
        oofVar.onSubscribe(cVar);
        if (b(cVar) && cVar.e) {
            d(cVar);
        } else {
            this.b.replay(cVar);
        }
    }

    @yv1
    @hya
    public static <T> ekd<T> create(int i) {
        return new ekd<>(new g(i));
    }

    public T[] getValues(T[] tArr) {
        return this.b.getValues(tArr);
    }
}
