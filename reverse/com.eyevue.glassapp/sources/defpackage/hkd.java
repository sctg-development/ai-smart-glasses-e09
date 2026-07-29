package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class hkd<T> extends fof<T> {
    public static final c[] d = new c[0];
    public static final c[] e = new c[0];
    public static final Object[] f = new Object[0];
    public final b<T> a;
    public final AtomicReference<c<T>[]> b = new AtomicReference<>(d);
    public boolean c;

    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;

        public a(T value) {
            this.a = value;
        }
    }

    public interface b<T> {
        void add(T value);

        void addFinal(Object notificationLite);

        boolean compareAndSet(Object expected, Object next);

        Object get();

        @h1b
        T getValue();

        T[] getValues(T[] array);

        void replay(c<T> rs);

        int size();

        void trimHead();
    }

    public static final class c<T> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = 466549804534799122L;
        public final wgb<? super T> a;
        public final hkd<T> b;
        public Object c;
        public volatile boolean d;

        public c(wgb<? super T> actual, hkd<T> state) {
            this.a = actual;
            this.b = state;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.d(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }
    }

    public static final class d<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        public volatile boolean C;
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public int e;
        public volatile f<Object> f;
        public f<Object> m;

        public d(int maxSize, long maxAge, TimeUnit unit, e6e scheduler) {
            this.a = maxSize;
            this.b = maxAge;
            this.c = unit;
            this.d = scheduler;
            f<Object> fVar = new f<>(null, 0L);
            this.m = fVar;
            this.f = fVar;
        }

        public f<Object> a() {
            f<Object> fVar;
            f<Object> fVar2 = this.f;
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

        @Override // hkd.b
        public void add(T value) {
            f<Object> fVar = new f<>(value, this.d.now(this.c));
            f<Object> fVar2 = this.m;
            this.m = fVar;
            this.e++;
            fVar2.set(fVar);
            c();
        }

        @Override // hkd.b
        public void addFinal(Object notificationLite) {
            f<Object> fVar = new f<>(notificationLite, Long.MAX_VALUE);
            f<Object> fVar2 = this.m;
            this.m = fVar;
            this.e++;
            fVar2.lazySet(fVar);
            d();
            this.C = true;
        }

        public int b(f<Object> h) {
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                f<T> fVar = h.get();
                if (fVar == null) {
                    Object obj = h.a;
                    return (k0b.isComplete(obj) || k0b.isError(obj)) ? i - 1 : i;
                }
                i++;
                h = fVar;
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
            f<Object> fVar = this.f;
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

        public void d() {
            long jNow = this.d.now(this.c) - this.b;
            f<Object> fVar = this.f;
            while (true) {
                f<T> fVar2 = fVar.get();
                if (fVar2.get() == null) {
                    if (fVar.a == null) {
                        this.f = fVar;
                        return;
                    }
                    f<Object> fVar3 = new f<>(null, 0L);
                    fVar3.lazySet(fVar.get());
                    this.f = fVar3;
                    return;
                }
                if (fVar2.b > jNow) {
                    if (fVar.a == null) {
                        this.f = fVar;
                        return;
                    }
                    f<Object> fVar4 = new f<>(null, 0L);
                    fVar4.lazySet(fVar.get());
                    this.f = fVar4;
                    return;
                }
                fVar = fVar2;
            }
        }

        @Override // hkd.b
        @h1b
        public T getValue() {
            T t;
            f<Object> fVar = this.f;
            f<Object> fVar2 = null;
            while (true) {
                f<T> fVar3 = fVar.get();
                if (fVar3 == null) {
                    break;
                }
                fVar2 = fVar;
                fVar = fVar3;
            }
            if (fVar.b >= this.d.now(this.c) - this.b && (t = (T) fVar.a) != null) {
                return (k0b.isComplete(t) || k0b.isError(t)) ? (T) fVar2.a : t;
            }
            return null;
        }

        @Override // hkd.b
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

        @Override // hkd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = cVar.a;
            f<Object> fVarA = (f) cVar.c;
            if (fVarA == null) {
                fVarA = a();
            }
            int iAddAndGet = 1;
            while (!cVar.d) {
                f<T> fVar = fVarA.get();
                if (fVar == null) {
                    cVar.c = fVarA;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    T t = fVar.a;
                    if (this.C && fVar.get() == null) {
                        if (k0b.isComplete(t)) {
                            wgbVar.onComplete();
                        } else {
                            wgbVar.onError(k0b.getError(t));
                        }
                        cVar.c = null;
                        cVar.d = true;
                        return;
                    }
                    wgbVar.onNext(t);
                    fVarA = fVar;
                }
            }
            cVar.c = null;
        }

        @Override // hkd.b
        public int size() {
            return b(a());
        }

        @Override // hkd.b
        public void trimHead() {
            f<Object> fVar = this.f;
            if (fVar.a != null) {
                f<Object> fVar2 = new f<>(null, 0L);
                fVar2.lazySet(fVar.get());
                this.f = fVar2;
            }
        }
    }

    public static final class e<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        public final int a;
        public int b;
        public volatile a<Object> c;
        public a<Object> d;
        public volatile boolean e;

        public e(int maxSize) {
            this.a = maxSize;
            a<Object> aVar = new a<>(null);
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

        @Override // hkd.b
        public void add(T value) {
            a<Object> aVar = new a<>(value);
            a<Object> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.set(aVar);
            a();
        }

        @Override // hkd.b
        public void addFinal(Object notificationLite) {
            a<Object> aVar = new a<>(notificationLite);
            a<Object> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.lazySet(aVar);
            trimHead();
            this.e = true;
        }

        @Override // hkd.b
        @h1b
        public T getValue() {
            a<Object> aVar = this.c;
            a<Object> aVar2 = null;
            while (true) {
                a<T> aVar3 = aVar.get();
                if (aVar3 == null) {
                    break;
                }
                aVar2 = aVar;
                aVar = aVar3;
            }
            T t = (T) aVar.a;
            if (t == null) {
                return null;
            }
            return (k0b.isComplete(t) || k0b.isError(t)) ? (T) aVar2.a : t;
        }

        @Override // hkd.b
        public T[] getValues(T[] tArr) {
            a<T> aVar = this.c;
            int size = size();
            if (size != 0) {
                if (tArr.length < size) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
                }
                for (int i = 0; i != size; i++) {
                    aVar = aVar.get();
                    tArr[i] = aVar.a;
                }
                if (tArr.length > size) {
                    tArr[size] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        @Override // hkd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = cVar.a;
            a<Object> aVar = (a) cVar.c;
            if (aVar == null) {
                aVar = this.c;
            }
            int iAddAndGet = 1;
            while (!cVar.d) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t = aVar2.a;
                    if (this.e && aVar2.get() == null) {
                        if (k0b.isComplete(t)) {
                            wgbVar.onComplete();
                        } else {
                            wgbVar.onError(k0b.getError(t));
                        }
                        cVar.c = null;
                        cVar.d = true;
                        return;
                    }
                    wgbVar.onNext(t);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    cVar.c = aVar;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.c = null;
        }

        @Override // hkd.b
        public int size() {
            a<Object> aVar = this.c;
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                a<T> aVar2 = aVar.get();
                if (aVar2 == null) {
                    Object obj = aVar.a;
                    return (k0b.isComplete(obj) || k0b.isError(obj)) ? i - 1 : i;
                }
                i++;
                aVar = aVar2;
            }
            return i;
        }

        @Override // hkd.b
        public void trimHead() {
            a<Object> aVar = this.c;
            if (aVar.a != null) {
                a<Object> aVar2 = new a<>(null);
                aVar2.lazySet(aVar.get());
                this.c = aVar2;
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

    public static final class g<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = -733876083048047795L;
        public final List<Object> a;
        public volatile boolean b;
        public volatile int c;

        public g(int capacityHint) {
            this.a = new ArrayList(capacityHint);
        }

        @Override // hkd.b
        public void add(T value) {
            this.a.add(value);
            this.c++;
        }

        @Override // hkd.b
        public void addFinal(Object notificationLite) {
            this.a.add(notificationLite);
            trimHead();
            this.c++;
            this.b = true;
        }

        @Override // hkd.b
        @h1b
        public T getValue() {
            int i = this.c;
            if (i == 0) {
                return null;
            }
            List<Object> list = this.a;
            T t = (T) list.get(i - 1);
            if (!k0b.isComplete(t) && !k0b.isError(t)) {
                return t;
            }
            if (i == 1) {
                return null;
            }
            return (T) list.get(i - 2);
        }

        @Override // hkd.b
        public T[] getValues(T[] tArr) {
            int i = this.c;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.a;
            Object obj = list.get(i - 1);
            if ((k0b.isComplete(obj) || k0b.isError(obj)) && (i = i - 1) == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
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

        @Override // hkd.b
        public void replay(c<T> rs) {
            int iIntValue;
            int i;
            if (rs.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.a;
            wgb<? super T> wgbVar = rs.a;
            Integer num = (Integer) rs.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                rs.c = 0;
            }
            int iAddAndGet = 1;
            while (!rs.d) {
                int i2 = this.c;
                while (i2 != iIntValue) {
                    if (rs.d) {
                        rs.c = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.b && (i = iIntValue + 1) == i2 && i == (i2 = this.c)) {
                        if (k0b.isComplete(obj)) {
                            wgbVar.onComplete();
                        } else {
                            wgbVar.onError(k0b.getError(obj));
                        }
                        rs.c = null;
                        rs.d = true;
                        return;
                    }
                    wgbVar.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.c) {
                    rs.c = Integer.valueOf(iIntValue);
                    iAddAndGet = rs.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            rs.c = null;
        }

        @Override // hkd.b
        public int size() {
            int i = this.c;
            if (i == 0) {
                return 0;
            }
            int i2 = i - 1;
            Object obj = this.a.get(i2);
            return (k0b.isComplete(obj) || k0b.isError(obj)) ? i2 : i;
        }

        @Override // hkd.b
        public void trimHead() {
        }
    }

    public hkd(b<T> buffer) {
        this.a = buffer;
    }

    public static <T> hkd<T> b() {
        return new hkd<>(new e(Integer.MAX_VALUE));
    }

    @iya
    @zv1
    public static <T> hkd<T> create() {
        return new hkd<>(new g(16));
    }

    @iya
    @zv1
    public static <T> hkd<T> createWithSize(int maxSize) {
        e3b.verifyPositive(maxSize, "maxSize");
        return new hkd<>(new e(maxSize));
    }

    @iya
    @zv1
    public static <T> hkd<T> createWithTime(long maxAge, @iya TimeUnit unit, @iya e6e scheduler) {
        e3b.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new hkd<>(new d(Integer.MAX_VALUE, maxAge, unit, scheduler));
    }

    @iya
    @zv1
    public static <T> hkd<T> createWithTimeAndSize(long maxAge, @iya TimeUnit unit, @iya e6e scheduler, int maxSize) {
        e3b.verifyPositive(maxSize, "maxSize");
        e3b.verifyPositive(maxAge, "maxAge");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return new hkd<>(new d(maxSize, maxAge, unit, scheduler));
    }

    public boolean a(c<T> rs) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.b.get();
            if (cVarArr == e) {
                return false;
            }
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = rs;
        } while (!fra.a(this.b, cVarArr, cVarArr2));
        return true;
    }

    @zv1
    public int c() {
        return this.b.get().length;
    }

    public void cleanupBuffer() {
        this.a.trimHead();
    }

    public void d(c<T> rs) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.b.get();
            if (cVarArr == e || cVarArr == d) {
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
                cVarArr2 = d;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i);
                System.arraycopy(cVarArr, i + 1, cVarArr3, i, (length - i) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!fra.a(this.b, cVarArr, cVarArr2));
    }

    @zv1
    public int e() {
        return this.a.size();
    }

    public c<T>[] f(Object terminalValue) {
        this.a.compareAndSet(null, terminalValue);
        return this.b.getAndSet(e);
    }

    @Override // defpackage.fof
    @h1b
    @zv1
    public Throwable getThrowable() {
        Object obj = this.a.get();
        if (k0b.isError(obj)) {
            return k0b.getError(obj);
        }
        return null;
    }

    @h1b
    @zv1
    public T getValue() {
        return this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @zv1
    public Object[] getValues() {
        Object[] objArr = f;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasComplete() {
        return k0b.isComplete(this.a.get());
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasThrowable() {
        return k0b.isError(this.a.get());
    }

    @zv1
    public boolean hasValue() {
        return this.a.size() != 0;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        Object objComplete = k0b.complete();
        b<T> bVar = this.a;
        bVar.addFinal(objComplete);
        for (c<T> cVar : f(objComplete)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (this.c) {
            dxd.onError(t);
            return;
        }
        this.c = true;
        Object objError = k0b.error(t);
        b<T> bVar = this.a;
        bVar.addFinal(objError);
        for (c<T> cVar : f(objError)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.c) {
            return;
        }
        b<T> bVar = this.a;
        bVar.add(t);
        for (c<T> cVar : this.b.get()) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d2) {
        if (this.c) {
            d2.dispose();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        c<T> cVar = new c<>(observer, this);
        observer.onSubscribe(cVar);
        if (a(cVar) && cVar.d) {
            d(cVar);
        } else {
            this.a.replay(cVar);
        }
    }

    @iya
    @zv1
    public static <T> hkd<T> create(int capacityHint) {
        e3b.verifyPositive(capacityHint, "capacityHint");
        return new hkd<>(new g(capacityHint));
    }

    @zv1
    public T[] getValues(T[] array) {
        return this.a.getValues(array);
    }
}
