package defpackage;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/MutableSoftReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
public final class hqa<T> {

    @dza
    @cb8
    public volatile SoftReference<T> a = new SoftReference<>(null);

    public final synchronized T getOrSetWithLock(@dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "factory");
        T t = this.a.get();
        if (t != null) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        this.a = new SoftReference<>(tInvoke);
        return tInvoke;
    }
}
