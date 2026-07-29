package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class gkd<T> extends vfd<T> {
    public static final c[] c = new c[0];
    public static final Object[] d = new Object[0];
    public final b<T> a;
    public final AtomicReference<c<T>[]> b = new AtomicReference<>(c);

    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        public final T a;

        public a(T t) {
            this.a = t;
        }
    }

    public interface b<T> {
        void add(T t);

        @h1b
        T getValue();

        T[] getValues(T[] tArr);

        void replay(c<T> cVar);

        int size();

        void trimHead();
    }

    public static final class c<T> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = 466549804534799122L;
        public final wgb<? super T> a;
        public final gkd<T> b;
        public Object c;
        public volatile boolean d;

        public c(wgb<? super T> wgbVar, gkd<T> gkdVar) {
            this.a = wgbVar;
            this.b = gkdVar;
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
        public final int a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public int e;
        public volatile f<T> f;
        public f<T> m;

        public d(int i, long j, TimeUnit timeUnit, e6e e6eVar) {
            if (i <= 0) {
                throw new IllegalArgumentException("maxSize > 0 required but it was " + i);
            }
            if (j <= 0) {
                throw new IllegalArgumentException("maxAge > 0 required but it was " + j);
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (e6eVar == null) {
                throw new NullPointerException("scheduler == null");
            }
            this.a = i;
            this.b = j;
            this.c = timeUnit;
            this.d = e6eVar;
            f<T> fVar = new f<>(null, 0L);
            this.m = fVar;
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

        @Override // gkd.b
        public void add(T t) {
            f<T> fVar = new f<>(t, this.d.now(this.c));
            f<T> fVar2 = this.m;
            this.m = fVar;
            this.e++;
            fVar2.set(fVar);
            c();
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

        @Override // gkd.b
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

        @Override // gkd.b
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

        @Override // gkd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = cVar.a;
            f<T> fVarA = (f) cVar.c;
            int iAddAndGet = 1;
            if (fVarA == null) {
                fVarA = a();
            }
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
                    wgbVar.onNext(fVar.a);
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

        @Override // gkd.b
        public int size() {
            return b(a());
        }

        @Override // gkd.b
        public void trimHead() {
            f<T> fVar = this.f;
            if (fVar.a != null) {
                f<T> fVar2 = new f<>(null, 0L);
                fVar2.lazySet(fVar.get());
                this.f = fVar2;
            }
        }
    }

    public static final class e<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        public final int a;
        public int b;
        public volatile a<T> c;
        public a<T> d;

        public e(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("maxSize > 0 required but it was " + i);
            }
            this.a = i;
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

        @Override // gkd.b
        public void add(T t) {
            a<T> aVar = new a<>(t);
            a<T> aVar2 = this.d;
            this.d = aVar;
            this.b++;
            aVar2.set(aVar);
            a();
        }

        @Override // gkd.b
        @h1b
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

        @Override // gkd.b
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

        @Override // gkd.b
        public void replay(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            wgb<? super T> wgbVar = cVar.a;
            a<T> aVar = (a) cVar.c;
            int iAddAndGet = 1;
            if (aVar == null) {
                aVar = this.c;
            }
            while (!cVar.d) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    wgbVar.onNext(aVar2.a);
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

        @Override // gkd.b
        public int size() {
            a<T> aVar = this.c;
            int i = 0;
            while (i != Integer.MAX_VALUE && (aVar = aVar.get()) != null) {
                i++;
            }
            return i;
        }

        @Override // gkd.b
        public void trimHead() {
            a<T> aVar = this.c;
            if (aVar.a != null) {
                a<T> aVar2 = new a<>(null);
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
        public final List<T> a;
        public volatile int b;

        public g(int i) {
            if (i > 0) {
                this.a = new ArrayList(i);
                return;
            }
            throw new IllegalArgumentException("capacityHint > 0 required but it was " + i);
        }

        @Override // gkd.b
        public void add(T t) {
            this.a.add(t);
            this.b++;
        }

        @Override // gkd.b
        @h1b
        public T getValue() {
            int i = this.b;
            if (i != 0) {
                return this.a.get(i - 1);
            }
            return null;
        }

        @Override // gkd.b
        public T[] getValues(T[] tArr) {
            int i = this.b;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            List<T> list = this.a;
            for (int i2 = 0; i2 < i; i2++) {
                tArr[i2] = list.get(i2);
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // gkd.b
        public void replay(c<T> cVar) {
            int iIntValue;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            List<T> list = this.a;
            wgb<? super T> wgbVar = cVar.a;
            Integer num = (Integer) cVar.c;
            int iAddAndGet = 1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.c = 0;
            }
            while (!cVar.d) {
                int i = this.b;
                while (i != iIntValue) {
                    if (cVar.d) {
                        cVar.c = null;
                        return;
                    } else {
                        wgbVar.onNext(list.get(iIntValue));
                        iIntValue++;
                    }
                }
                if (iIntValue == this.b) {
                    cVar.c = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.c = null;
        }

        @Override // gkd.b
        public int size() {
            return this.b;
        }

        @Override // gkd.b
        public void trimHead() {
        }
    }

    public gkd(b<T> bVar) {
        this.a = bVar;
    }

    public static <T> gkd<T> b() {
        return new gkd<>(new e(Integer.MAX_VALUE));
    }

    @iya
    @zv1
    public static <T> gkd<T> create() {
        return new gkd<>(new g(16));
    }

    @iya
    @zv1
    public static <T> gkd<T> createWithSize(int i) {
        return new gkd<>(new e(i));
    }

    @iya
    @zv1
    public static <T> gkd<T> createWithTime(long j, TimeUnit timeUnit, e6e e6eVar) {
        return new gkd<>(new d(Integer.MAX_VALUE, j, timeUnit, e6eVar));
    }

    @iya
    @zv1
    public static <T> gkd<T> createWithTimeAndSize(long j, TimeUnit timeUnit, e6e e6eVar, int i) {
        return new gkd<>(new d(i, j, timeUnit, e6eVar));
    }

    public boolean a(c<T> cVar) {
        c<T>[] cVarArr;
        c[] cVarArr2;
        do {
            cVarArr = this.b.get();
            int length = cVarArr.length;
            cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
        } while (!fra.a(this.b, cVarArr, cVarArr2));
        return true;
    }

    @Override // defpackage.vfd, defpackage.tu2
    public void accept(@iya T t) {
        if (t == null) {
            throw new NullPointerException("value == null");
        }
        b<T> bVar = this.a;
        bVar.add(t);
        for (c<T> cVar : this.b.get()) {
            bVar.replay(cVar);
        }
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
            if (cVarArr == c) {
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
                cVarArr2 = c;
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

    @h1b
    public T getValue() {
        return this.a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        Object[] objArr = d;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.vfd
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    public boolean hasValue() {
        return this.a.size() != 0;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> wgbVar) {
        c<T> cVar = new c<>(wgbVar, this);
        wgbVar.onSubscribe(cVar);
        if (cVar.d) {
            return;
        }
        if (a(cVar) && cVar.d) {
            d(cVar);
        } else {
            this.a.replay(cVar);
        }
    }

    @iya
    @zv1
    public static <T> gkd<T> create(int i) {
        return new gkd<>(new g(i));
    }

    public T[] getValues(T[] tArr) {
        return this.a.getValues(tArr);
    }
}
