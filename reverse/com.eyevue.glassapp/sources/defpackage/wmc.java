package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wmc {

    public interface a<T> {
        @k1b
        T acquire();

        boolean release(@dza T t);
    }

    @p9f({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SimplePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
    public static class b<T> implements a<T> {

        @dza
        public final Object[] a;
        public int b;

        public b(@nu7(from = 1) int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.a = new Object[i];
        }

        private final boolean isInPool(T t) {
            int i = this.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (this.a[i2] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // wmc.a
        @k1b
        public T acquire() {
            int i = this.b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            T t = (T) this.a[i2];
            t08.checkNotNull(t, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.a[i2] = null;
            this.b--;
            return t;
        }

        @Override // wmc.a
        public boolean release(@dza T t) {
            t08.checkNotNullParameter(t, "instance");
            if (isInPool(t)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i = this.b;
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.b = i + 1;
            return true;
        }
    }

    @p9f({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SynchronizedPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
    public static class c<T> extends b<T> {

        @dza
        public final Object c;

        public c(int i) {
            super(i);
            this.c = new Object();
        }

        @Override // wmc.b, wmc.a
        @k1b
        public T acquire() {
            T t;
            synchronized (this.c) {
                t = (T) super.acquire();
            }
            return t;
        }

        @Override // wmc.b, wmc.a
        public boolean release(@dza T t) {
            boolean zRelease;
            t08.checkNotNullParameter(t, "instance");
            synchronized (this.c) {
                zRelease = super.release(t);
            }
            return zRelease;
        }
    }

    private wmc() {
    }
}
