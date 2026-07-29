package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class fkd<T> extends a56<T> {
    public static final Object[] e = new Object[0];
    public static final c[] f = new c[0];
    public static final c[] m = new c[0];
    public final b<T> b;
    public boolean c;
    public final AtomicReference<c<T>[]> d = new AtomicReference<>(f);

    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;

        public a(T value) {
            this.a = value;
        }
    }

    public interface b<T> {
        void complete();

        void error(Throwable ex);

        Throwable getError();

        @h1b
        T getValue();

        T[] getValues(T[] array);

        boolean isDone();

        void next(T value);

        void replay(c<T> rs);

        int size();

        void trimHead();
    }

    public static final class c<T> extends AtomicInteger implements vof {
        private static final long serialVersionUID = 466549804534799122L;
        public final oof<? super T> a;
        public final fkd<T> b;
        public Object c;
        public final AtomicLong d = new AtomicLong();
        public volatile boolean e;
        public long f;

        public c(oof<? super T> actual, fkd<T> state) {
            this.a = actual;
            this.b = state;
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
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                this.b.b.replay(this);
            }
        }
    }

    public static final class d<T> implements b<T> {
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public int e;
        public volatile f<T> f;
        public f<T> g;
        public Throwable h;
        public volatile boolean i;

        public d(int maxSize, long maxAge, TimeUnit unit, e6e scheduler) {
            this.a = maxSize;
            this.b = maxAge;
            this.c = unit;
            this.d = scheduler;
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

        public int b(f<T> h) {
            int i = 0;
            while (i != Integer.MAX_VALUE && (h = h.get()) != null) {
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
                if (fVar2.b > jNow) {
                    this.f = fVar;
                    return;
                } else {
                    this.e--;
                    fVar = fVar2;
                }
            }
            this.f = fVar;
        }

        @Override // fkd.b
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

        @Override // fkd.b
        public void error(Throwable ex) {
            d();
            this.h = ex;
            this.i = true;
        }

        @Override // fkd.b
        public Throwable getError() {
            return this.h;
        }

        @Override // fkd.b
        @h1b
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

        @Override // fkd.b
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

        @Override // fkd.b
        public boolean isDone() {
            return this.i;
        }

        @Override // fkd.b
        public void next(T value) {
            f<T> fVar = new f<>(value, this.d.now(this.c));
            f<T> fVar2 = this.g;
            this.g = fVar;
            this.e++;
            fVar2.set(fVar);
            c();
        }

        @Override // fkd.b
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

        @Override // fkd.b
        public int size() {
            return b(a());
        }

        @Override // fkd.b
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

        public e(int maxSize) {
            this.a = maxSize;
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

        @Override // fkd.b
        public void complete() {
            trimHead();
            this.f = true;
        }

        @Override // fkd.b
        public void error(Throwable ex) {
            this.e = ex;
            trimHead();
            this.f = true;
        }

        @Override // fkd.b
        public Throwable getError() {
            return this.e;
        }

        @Override // fkd.b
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

        @Override // fkd.b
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

        @Override // fkd.b
        public boolean isDone() {
            return this.f;
        }

        @Override // fkd.b
        public void next(T value) {
            a<T> aVar = new a<>(value);
            a<T> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.set(aVar);
            a();
        }

        @Override // fkd.b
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

        @Override // fkd.b
        public int size() {
            a<T> aVar = this.c;
            int i = 0;
            while (i != Integer.MAX_VALUE && (aVar = aVar.get()) != null) {
                i++;
            }
            return i;
        }

        @Override // fkd.b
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

        public f(T value, long time) {
            this.a = value;
            this.b = time;
        }
    }

    public static final class g<T> implements b<T> {
        public final List<T> a;
        public Throwable b;
        public volatile boolean c;
        public volatile int d;

        public g(int capacityHint) {
            this.a = new ArrayList(capacityHint);
        }

        @Override // fkd.b
        public void complete() {
            this.c = true;
        }

        @Override // fkd.b
        public void error(Throwable ex) {
            this.b = ex;
            this.c = true;
        }

        @Override // fkd.b
        public Throwable getError() {
            return this.b;
        }

        @Override // fkd.b
        @h1b
        public T getValue() {
            int i = this.d;
            if (i == 0) {
                return null;
            }
            return this.a.get(i - 1);
        }

        @Override // fkd.b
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

        @Override // fkd.b
        public boolean isDone() {
            return this.c;
        }

        @Override // fkd.b
        public void next(T value) {
            this.a.add(value);
            this.d++;
        }

        @Override // fkd.b
        public void replay(c<T> rs) {
            int iIntValue;
            if (rs.getAndIncrement() != 0) {
                return;
            }
            List<T> list = this.a;
            oof<? super T> oofVar = rs.a;
            Integer num = (Integer) rs.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                rs.c = 0;
            }
            long j = rs.f;
            int iAddAndGet = 1;
            do {
                long j2 = rs.d.get();
                while (j != j2) {
                    if (rs.e) {
                        rs.c = null;
                        return;
                    }
                    boolean z = this.c;
                    int i = this.d;
                    if (z && iIntValue == i) {
                        rs.c = null;
                        rs.e = true;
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
                    if (rs.e) {
                        rs.c = null;
                        return;
                    }
                    boolean z2 = this.c;
                    int i2 = this.d;
                    if (z2 && iIntValue == i2) {
                        rs.c = null;
                        rs.e = true;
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
                rs.c = Integer.valueOf(iIntValue);
                rs.f = j;
                iAddAndGet = rs.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // fkd.b
        public int size() {
            return this.d;
        }

        @Override // fkd.b
        public void trimHead() {
        }
    }

    public fkd(b<T> buffer) {
        this.b = buffer;
    }

    @zv1
    public static <T> fkd<T> c() {
        return new fkd<>(new e(Integer.MAX_VALUE));
    }

    @iya
    @zv1
    public static <T> fkd<T> create() {
        return new fkd<>(new g(16));
    }

    @iya
    @zv1
    public static <T> fkd<T> createWithSize(int maxSize) {
        e3b.verifyPositive(maxSize, "maxSize");
        return new fkd<>(new e(maxSize));
    }

    @iya
    @zv1
    public static <T> fkd<T> createWithTime(long maxAge, @iya TimeUnit unit, @iya e6e scheduler) {
        e3b.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new fkd<>(new d(Integer.MAX_VALUE, maxAge, unit, scheduler));
    }

    @iya
    @zv1
    public static <T> fkd<T> createWithTimeAndSize(long maxAge, @iya TimeUnit unit, @iya e6e scheduler, int maxSize) {
        e3b.verifyPositive(maxSize, "maxSize");
        e3b.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new fkd<>(new d(maxSize, maxAge, unit, scheduler));
    }

    public boolean b(c<T> rs) {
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
            cVarArr2[length] = rs;
        } while (!fra.a(this.d, cVarArr, cVarArr2));
        return true;
    }

    public void cleanupBuffer() {
        this.b.trimHead();
    }

    public void d(c<T> rs) {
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
                } else if (cVarArr[i] == rs) {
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

    @zv1
    public int e() {
        return this.b.size();
    }

    @zv1
    public int f() {
        return this.d.get().length;
    }

    @Override // defpackage.a56
    @h1b
    @zv1
    public Throwable getThrowable() {
        b<T> bVar = this.b;
        if (bVar.isDone()) {
            return bVar.getError();
        }
        return null;
    }

    @zv1
    public T getValue() {
        return this.b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    public Object[] getValues() {
        Object[] objArr = e;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        b<T> bVar = this.b;
        return bVar.isDone() && bVar.getError() == null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.d.get().length != 0;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        b<T> bVar = this.b;
        return bVar.isDone() && bVar.getError() != null;
    }

    @zv1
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
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (this.c) {
            dxd.onError(t);
            return;
        }
        this.c = true;
        b<T> bVar = this.b;
        bVar.error(t);
        for (c<T> cVar : this.d.getAndSet(m)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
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
    public void onSubscribe(vof s) {
        if (this.c) {
            s.cancel();
        } else {
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        c<T> cVar = new c<>(s, this);
        s.onSubscribe(cVar);
        if (b(cVar) && cVar.e) {
            d(cVar);
        } else {
            this.b.replay(cVar);
        }
    }

    @iya
    @zv1
    public static <T> fkd<T> create(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new fkd<>(new g(capacityHint));
    }

    @zv1
    public T[] getValues(T[] array) {
        return this.b.getValues(array);
    }
}
