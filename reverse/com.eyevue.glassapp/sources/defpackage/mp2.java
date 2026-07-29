package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n72#2,2:220\n1#3:222\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n*L\n142#1:220,2\n142#1:222\n*E\n"})
public final class mp2<T> implements aje<T> {

    @dza
    public final gm6<wb8<?>, tc8<T>> a;

    @dza
    public final ConcurrentHashMap<Class<?>, pk1<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public mp2(@dza gm6<? super wb8<?>, ? extends tc8<T>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "compute");
        this.a = gm6Var;
        this.b = new ConcurrentHashMap<>();
    }

    @Override // defpackage.aje
    @k1b
    public tc8<T> get(@dza wb8<Object> wb8Var) {
        pk1<T> pk1VarPutIfAbsent;
        t08.checkNotNullParameter(wb8Var, "key");
        ConcurrentHashMap<Class<?>, pk1<T>> concurrentHashMap = this.b;
        Class<?> javaClass = pa8.getJavaClass((wb8) wb8Var);
        pk1<T> pk1Var = concurrentHashMap.get(javaClass);
        if (pk1Var == null && (pk1VarPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (pk1Var = new pk1<>(this.a.invoke(wb8Var))))) != null) {
            pk1Var = pk1VarPutIfAbsent;
        }
        return pk1Var.a;
    }

    @Override // defpackage.aje
    public boolean isStored(@dza wb8<?> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "key");
        return this.b.containsKey(pa8.getJavaClass((wb8) wb8Var));
    }
}
