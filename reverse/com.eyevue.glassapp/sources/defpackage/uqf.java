package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class uqf {

    @nkh
    public static class a<T> implements qqf<T>, Serializable {
        private static final long serialVersionUID = 0;
        public transient Object a = new Object();
        public final qqf<T> b;
        public final long c;

        @tv1
        public volatile transient T d;
        public volatile transient long e;

        public a(qqf<T> delegate, long durationNanos) {
            this.b = delegate;
            this.c = durationNanos;
        }

        @g17
        @i48
        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.a = new Object();
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            long j = this.e;
            long jNanoTime = System.nanoTime();
            if (j == 0 || jNanoTime - j >= 0) {
                synchronized (this.a) {
                    try {
                        if (j == this.e) {
                            T t = this.b.get();
                            this.d = t;
                            long j2 = jNanoTime + this.c;
                            if (j2 == 0) {
                                j2 = 1;
                            }
                            this.e = j2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) y1b.a(this.d);
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.b + ", " + this.c + ", NANOS)";
        }
    }

    @nkh
    public static class b<T> implements qqf<T>, Serializable {
        private static final long serialVersionUID = 0;
        public transient Object a = new Object();
        public final qqf<T> b;
        public volatile transient boolean c;

        @tv1
        public transient T d;

        public b(qqf<T> delegate) {
            this.b = (qqf) bqc.checkNotNull(delegate);
        }

        @g17
        @i48
        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            this.a = new Object();
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            if (!this.c) {
                synchronized (this.a) {
                    try {
                        if (!this.c) {
                            T t = this.b.get();
                            this.d = t;
                            this.c = true;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) y1b.a(this.d);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.c) {
                obj = "<supplier that returned " + this.d + ">";
            } else {
                obj = this.b;
            }
            sb.append(obj);
            sb.append(wja.d);
            return sb.toString();
        }
    }

    @nkh
    public static class c<T> implements qqf<T> {
        public static final qqf<Void> d = new qqf() { // from class: vqf
            @Override // defpackage.qqf
            public final Object get() {
                return uqf.c.lambda$static$0();
            }
        };
        public final Object a = new Object();
        public volatile qqf<T> b;

        @tv1
        public T c;

        public c(qqf<T> delegate) {
            this.b = (qqf) bqc.checkNotNull(delegate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void lambda$static$0() {
            throw new IllegalStateException();
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            qqf<T> qqfVar = this.b;
            qqf<T> qqfVar2 = (qqf<T>) d;
            if (qqfVar != qqfVar2) {
                synchronized (this.a) {
                    try {
                        if (this.b != qqfVar2) {
                            T t = this.b.get();
                            this.c = t;
                            this.b = qqfVar2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) y1b.a(this.c);
        }

        public String toString() {
            Object obj = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == d) {
                obj = "<supplier that returned " + this.c + ">";
            }
            sb.append(obj);
            sb.append(wja.d);
            return sb.toString();
        }
    }

    public static class d<F, T> implements qqf<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final bn6<? super F, T> a;
        public final qqf<F> b;

        public d(bn6<? super F, T> function, qqf<F> supplier) {
            this.a = (bn6) bqc.checkNotNull(function);
            this.b = (qqf) bqc.checkNotNull(supplier);
        }

        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a.equals(dVar.a) && this.b.equals(dVar.b);
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            return this.a.apply(this.b.get());
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return "Suppliers.compose(" + this.a + ", " + this.b + wja.d;
        }
    }

    public interface e<T> extends bn6<qqf<T>, T> {
    }

    public enum f implements e<Object> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // defpackage.bn6
        @tv1
        public Object apply(qqf<Object> input) {
            return input.get();
        }
    }

    public static class g<T> implements qqf<T>, Serializable {
        private static final long serialVersionUID = 0;

        @szb
        public final T a;

        public g(@szb T instance) {
            this.a = instance;
        }

        public boolean equals(@tv1 Object obj) {
            if (obj instanceof g) {
                return v3b.equal(this.a, ((g) obj).a);
            }
            return false;
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            return this.a;
        }

        public int hashCode() {
            return v3b.hashCode(this.a);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.a + wja.d;
        }
    }

    @i48
    public static class h<T> implements qqf<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final qqf<T> a;

        public h(qqf<T> delegate) {
            this.a = (qqf) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.qqf
        @szb
        public T get() {
            T t;
            synchronized (this.a) {
                t = this.a.get();
            }
            return t;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.a + wja.d;
        }
    }

    private uqf() {
    }

    public static <F, T> qqf<T> compose(bn6<? super F, T> function, qqf<F> supplier) {
        return new d(function, supplier);
    }

    public static <T> qqf<T> memoize(qqf<T> delegate) {
        if ((delegate instanceof c) || (delegate instanceof b)) {
            return delegate;
        }
        return delegate instanceof Serializable ? new b(delegate) : new c(delegate);
    }

    public static <T> qqf<T> memoizeWithExpiration(qqf<T> delegate, long duration, TimeUnit unit) {
        bqc.checkNotNull(delegate);
        bqc.checkArgument(duration > 0, "duration (%s %s) must be > 0", duration, unit);
        return new a(delegate, unit.toNanos(duration));
    }

    public static <T> qqf<T> ofInstance(@szb T instance) {
        return new g(instance);
    }

    public static <T> bn6<qqf<T>, T> supplierFunction() {
        return f.INSTANCE;
    }

    @i48
    public static <T> qqf<T> synchronizedSupplier(qqf<T> delegate) {
        return new h(delegate);
    }

    @g17
    @i48
    @df7
    public static <T> qqf<T> memoizeWithExpiration(qqf<T> delegate, Duration duration) {
        bqc.checkNotNull(delegate);
        bqc.checkArgument((duration.isNegative() || duration.isZero()) ? false : true, "duration (%s) must be > 0", duration);
        return new a(delegate, dx7.a(duration));
    }
}
