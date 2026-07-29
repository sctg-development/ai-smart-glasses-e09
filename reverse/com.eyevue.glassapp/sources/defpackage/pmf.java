package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
@g17
@rp4
public abstract class pmf extends Number {
    public static final long C;
    public static final long F;
    public static final ThreadLocal<int[]> d = new ThreadLocal<>();
    public static final Random e = new Random();
    public static final int f = Runtime.getRuntime().availableProcessors();
    public static final Unsafe m;

    @tv1
    public volatile transient b[] a;
    public volatile transient long b;
    public volatile transient int c;

    public class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    public static final class b {
        public static final Unsafe p;
        public static final long q;
        public volatile long a;
        public volatile long b;
        public volatile long c;
        public volatile long d;
        public volatile long e;
        public volatile long f;
        public volatile long g;
        public volatile long h;
        public volatile long i;
        public volatile long j;
        public volatile long k;
        public volatile long l;
        public volatile long m;
        public volatile long n;
        public volatile long o;

        static {
            try {
                Unsafe unsafe = pmf.getUnsafe();
                p = unsafe;
                q = unsafe.objectFieldOffset(b.class.getDeclaredField(w32.g));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public b(long x) {
            this.h = x;
        }

        public final boolean a(long cmp, long val) {
            return p.compareAndSwapLong(this, q, cmp, val);
        }
    }

    static {
        try {
            Unsafe unsafe = getUnsafe();
            m = unsafe;
            C = unsafe.objectFieldOffset(pmf.class.getDeclaredField(tqh.r));
            F = unsafe.objectFieldOffset(pmf.class.getDeclaredField("c"));
        } catch (Exception e2) {
            throw new Error(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new a());
        }
    }

    public final boolean b(long cmp, long val) {
        return m.compareAndSwapLong(this, C, cmp, val);
    }

    public final boolean c() {
        return m.compareAndSwapInt(this, F, 0, 1);
    }

    public abstract long d(long currentValue, long newValue);

    public final void e(long initialValue) {
        b[] bVarArr = this.a;
        this.b = initialValue;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.h = initialValue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final void f(long x, @tv1 int[] hc, boolean wasUncontended) {
        int iNextInt;
        int[] iArr;
        boolean z;
        int length;
        boolean z2;
        int length2;
        if (hc == null) {
            iArr = new int[1];
            d.set(iArr);
            iNextInt = e.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr[0] = iNextInt;
        } else {
            iNextInt = hc[0];
            iArr = hc;
        }
        boolean z3 = false;
        int i = iNextInt;
        boolean z4 = wasUncontended;
        while (true) {
            b[] bVarArr = this.a;
            if (bVarArr != null && (length = bVarArr.length) > 0) {
                b bVar = bVarArr[(length - 1) & i];
                if (bVar == null) {
                    if (this.c == 0) {
                        b bVar2 = new b(x);
                        if (this.c == 0 && c()) {
                            try {
                                b[] bVarArr2 = this.a;
                                if (bVarArr2 == null || (length2 = bVarArr2.length) <= 0) {
                                    z2 = false;
                                } else {
                                    int i2 = (length2 - 1) & i;
                                    if (bVarArr2[i2] == null) {
                                        bVarArr2[i2] = bVar2;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                this.c = 0;
                                if (z2) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.c = 0;
                                throw th;
                            }
                        }
                    }
                    z3 = false;
                    int i3 = i ^ (i << 13);
                    int i4 = i3 ^ (i3 >>> 17);
                    i = i4 ^ (i4 << 5);
                    iArr[0] = i;
                } else {
                    if (z4) {
                        long j = bVar.h;
                        if (bVar.a(j, d(j, x))) {
                            return;
                        }
                        if (length >= f || this.a != bVarArr) {
                            z3 = false;
                        } else if (!z3) {
                            z3 = true;
                        } else if (this.c == 0 && c()) {
                            try {
                                if (this.a == bVarArr) {
                                    b[] bVarArr3 = new b[length << 1];
                                    for (int i5 = 0; i5 < length; i5++) {
                                        bVarArr3[i5] = bVarArr[i5];
                                    }
                                    this.a = bVarArr3;
                                }
                                this.c = 0;
                                z3 = false;
                            } catch (Throwable th2) {
                                this.c = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    int i6 = i ^ (i << 13);
                    int i7 = i6 ^ (i6 >>> 17);
                    i = i7 ^ (i7 << 5);
                    iArr[0] = i;
                }
            } else if (this.c == 0 && this.a == bVarArr && c()) {
                try {
                    if (this.a == bVarArr) {
                        b[] bVarArr4 = new b[2];
                        bVarArr4[i & 1] = new b(x);
                        this.a = bVarArr4;
                        z = true;
                    } else {
                        z = false;
                    }
                    this.c = 0;
                    if (z) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.c = 0;
                    throw th3;
                }
            } else {
                long j2 = this.b;
                if (b(j2, d(j2, x))) {
                    return;
                }
            }
        }
    }
}
