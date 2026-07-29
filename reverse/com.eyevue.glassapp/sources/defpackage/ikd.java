package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ikd<T> extends eof<T> {
    public static final c[] d = new c[0];
    public static final c[] e = new c[0];
    public static final Object[] f = new Object[0];
    public final b<T> a;
    public final AtomicReference<c<T>[]> b = new AtomicReference<>(d);
    public boolean c;

    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;

        public a(T t) {
            this.a = t;
        }
    }

    public interface b<T> {
        void add(T t);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        @g1b
        T getValue();

        T[] getValues(T[] tArr);

        void replay(c<T> cVar);

        int size();

        void trimHead();
    }

    public static final class c<T> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = 466549804534799122L;
        public final vgb<? super T> a;
        public final ikd<T> b;
        public Object c;
        public volatile boolean d;

        public c(vgb<? super T> vgbVar, ikd<T> ikdVar) {
            this.a = vgbVar;
            this.b = ikdVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.d(this);
        }

        @Override // defpackage.p84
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
        public final d6e d;
        public int e;
        public volatile f<Object> f;
        public f<Object> m;

        public d(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
            this.a = d3b.verifyPositive(i, "maxSize");
            this.b = d3b.verifyPositive(j, "maxAge");
            this.c = (TimeUnit) d3b.requireNonNull(timeUnit, "unit is null");
            this.d = (d6e) d3b.requireNonNull(d6eVar, "scheduler is null");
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

        @Override // ikd.b
        public void add(T t) {
            f<Object> fVar = new f<>(t, this.d.now(this.c));
            f<Object> fVar2 = this.m;
            this.m = fVar;
            this.e++;
            fVar2.set(fVar);
            c();
        }

        @Override // ikd.b
        public void addFinal(Object obj) {
            f<Object> fVar = new f<>(obj, Long.MAX_VALUE);
            f<Object> fVar2 = this.m;
            this.m = fVar;
            this.e++;
            fVar2.lazySet(fVar);
            d();
            this.C = true;
        }

        public int b(f<Object> fVar) {
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                f<T> fVar2 = fVar.get();
                if (fVar2 == null) {
                    Object obj = fVar.a;
                    return (j0b.isComplete(obj) || j0b.isError(obj)) ? i - 1 : i;
                }
                i++;
                fVar = fVar2;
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

        @Override // ikd.b
        @g1b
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
                return (j0b.isComplete(t) || j0b.isError(t)) ? (T) fVar2.a : t;
            }
            return null;
        }

        @Override // ikd.b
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

        @Override // ikd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            vgb<? super T> vgbVar = cVar.a;
            f<Object> fVarA = (f) cVar.c;
            if (fVarA == null) {
                fVarA = a();
            }
            int iAddAndGet = 1;
            while (!cVar.d) {
                while (true) {
                    if (cVar.d) {
                        cVar.c = null;
                        return;
                    }
                    f<T> fVar = fVarA.get();
                    if (fVar == null) {
                        break;
                    }
                    T t = fVar.a;
                    if (this.C && fVar.get() == null) {
                        if (j0b.isComplete(t)) {
                            vgbVar.onComplete();
                        } else {
                            vgbVar.onError(j0b.getError(t));
                        }
                        cVar.c = null;
                        cVar.d = true;
                        return;
                    }
                    vgbVar.onNext(t);
                    fVarA = fVar;
                }
                if (fVarA.get() == null) {
                    cVar.c = fVarA;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.c = null;
        }

        @Override // ikd.b
        public int size() {
            return b(a());
        }

        @Override // ikd.b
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

        public e(int i) {
            this.a = d3b.verifyPositive(i, "maxSize");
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

        @Override // ikd.b
        public void add(T t) {
            a<Object> aVar = new a<>(t);
            a<Object> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.set(aVar);
            a();
        }

        @Override // ikd.b
        public void addFinal(Object obj) {
            a<Object> aVar = new a<>(obj);
            a<Object> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.lazySet(aVar);
            trimHead();
            this.e = true;
        }

        @Override // ikd.b
        @g1b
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
            return (j0b.isComplete(t) || j0b.isError(t)) ? (T) aVar2.a : t;
        }

        @Override // ikd.b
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

        @Override // ikd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            vgb<? super T> vgbVar = cVar.a;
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
                        if (j0b.isComplete(t)) {
                            vgbVar.onComplete();
                        } else {
                            vgbVar.onError(j0b.getError(t));
                        }
                        cVar.c = null;
                        cVar.d = true;
                        return;
                    }
                    vgbVar.onNext(t);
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

        @Override // ikd.b
        public int size() {
            a<Object> aVar = this.c;
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                a<T> aVar2 = aVar.get();
                if (aVar2 == null) {
                    Object obj = aVar.a;
                    return (j0b.isComplete(obj) || j0b.isError(obj)) ? i - 1 : i;
                }
                i++;
                aVar = aVar2;
            }
            return i;
        }

        @Override // ikd.b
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

        public f(T t, long j) {
            this.a = t;
            this.b = j;
        }
    }

    public static final class g<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = -733876083048047795L;
        public final List<Object> a;
        public volatile boolean b;
        public volatile int c;

        public g(int i) {
            this.a = new ArrayList(d3b.verifyPositive(i, "capacityHint"));
        }

        @Override // ikd.b
        public void add(T t) {
            this.a.add(t);
            this.c++;
        }

        @Override // ikd.b
        public void addFinal(Object obj) {
            this.a.add(obj);
            trimHead();
            this.c++;
            this.b = true;
        }

        @Override // ikd.b
        @g1b
        public T getValue() {
            int i = this.c;
            if (i == 0) {
                return null;
            }
            List<Object> list = this.a;
            T t = (T) list.get(i - 1);
            if (!j0b.isComplete(t) && !j0b.isError(t)) {
                return t;
            }
            if (i == 1) {
                return null;
            }
            return (T) list.get(i - 2);
        }

        @Override // ikd.b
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
            if ((j0b.isComplete(obj) || j0b.isError(obj)) && (i = i - 1) == 0) {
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

        @Override // ikd.b
        public void replay(c<T> cVar) {
            int iIntValue;
            int i;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.a;
            vgb<? super T> vgbVar = cVar.a;
            Integer num = (Integer) cVar.c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.c = 0;
            }
            int iAddAndGet = 1;
            while (!cVar.d) {
                int i2 = this.c;
                while (i2 != iIntValue) {
                    if (cVar.d) {
                        cVar.c = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.b && (i = iIntValue + 1) == i2 && i == (i2 = this.c)) {
                        if (j0b.isComplete(obj)) {
                            vgbVar.onComplete();
                        } else {
                            vgbVar.onError(j0b.getError(obj));
                        }
                        cVar.c = null;
                        cVar.d = true;
                        return;
                    }
                    vgbVar.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.c) {
                    cVar.c = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.c = null;
        }

        @Override // ikd.b
        public int size() {
            int i = this.c;
            if (i == 0) {
                return 0;
            }
            int i2 = i - 1;
            Object obj = this.a.get(i2);
            return (j0b.isComplete(obj) || j0b.isError(obj)) ? i2 : i;
        }

        @Override // ikd.b
        public void trimHead() {
        }
    }

    public ikd(b<T> bVar) {
        this.a = bVar;
    }

    public static <T> ikd<T> b() {
        return new ikd<>(new e(Integer.MAX_VALUE));
    }

    @yv1
    @hya
    public static <T> ikd<T> create() {
        return new ikd<>(new g(16));
    }

    @yv1
    @hya
    public static <T> ikd<T> createWithSize(int i) {
        return new ikd<>(new e(i));
    }

    @yv1
    @hya
    public static <T> ikd<T> createWithTime(long j, TimeUnit timeUnit, d6e d6eVar) {
        return new ikd<>(new d(Integer.MAX_VALUE, j, timeUnit, d6eVar));
    }

    @yv1
    @hya
    public static <T> ikd<T> createWithTimeAndSize(long j, TimeUnit timeUnit, d6e d6eVar, int i) {
        return new ikd<>(new d(i, j, timeUnit, d6eVar));
    }

    public boolean a(c<T> cVar) {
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
            cVarArr2[length] = cVar;
        } while (!fra.a(this.b, cVarArr, cVarArr2));
        return true;
    }

    public int c() {
        return this.b.get().length;
    }

    public void cleanupBuffer() {
        this.a.trimHead();
    }

    public void d(c<T> cVar) {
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
                cVarArr2 = d;
            } else {
                c[] cVarArr3 = new c[length - 1];
                System.arraycopy(cVarArr, 0, cVarArr3, 0, i);
                System.arraycopy(cVarArr, i + 1, cVarArr3, i, (length - i) - 1);
                cVarArr2 = cVarArr3;
            }
        } while (!fra.a(this.b, cVarArr, cVarArr2));
    }

    public int e() {
        return this.a.size();
    }

    public c<T>[] f(Object obj) {
        return this.a.compareAndSet(null, obj) ? this.b.getAndSet(e) : e;
    }

    @Override // defpackage.eof
    @g1b
    public Throwable getThrowable() {
        Object obj = this.a.get();
        if (j0b.isError(obj)) {
            return j0b.getError(obj);
        }
        return null;
    }

    @g1b
    public T getValue() {
        return this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        Object[] objArr = f;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.eof
    public boolean hasComplete() {
        return j0b.isComplete(this.a.get());
    }

    @Override // defpackage.eof
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.eof
    public boolean hasThrowable() {
        return j0b.isError(this.a.get());
    }

    public boolean hasValue() {
        return this.a.size() != 0;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        Object objComplete = j0b.complete();
        b<T> bVar = this.a;
        bVar.addFinal(objComplete);
        for (c<T> cVar : f(objComplete)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            exd.onError(th);
            return;
        }
        this.c = true;
        Object objError = j0b.error(th);
        b<T> bVar = this.a;
        bVar.addFinal(objError);
        for (c<T> cVar : f(objError)) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            return;
        }
        b<T> bVar = this.a;
        bVar.add(t);
        for (c<T> cVar : this.b.get()) {
            bVar.replay(cVar);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (this.c) {
            p84Var.dispose();
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        c<T> cVar = new c<>(vgbVar, this);
        vgbVar.onSubscribe(cVar);
        if (cVar.d) {
            return;
        }
        if (a(cVar) && cVar.d) {
            d(cVar);
        } else {
            this.a.replay(cVar);
        }
    }

    @yv1
    @hya
    public static <T> ikd<T> create(int i) {
        return new ikd<>(new g(i));
    }

    public T[] getValues(T[] tArr) {
        return this.a.getValues(tArr);
    }
}
