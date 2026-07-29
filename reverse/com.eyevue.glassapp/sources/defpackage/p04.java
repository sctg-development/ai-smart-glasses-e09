package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSchemaCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaCache.kt\nkotlinx/serialization/json/internal/DescriptorSchemaCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n381#2,7:54\n1#3:61\n*S KotlinDebug\n*F\n+ 1 SchemaCache.kt\nkotlinx/serialization/json/internal/DescriptorSchemaCache\n*L\n25#1:54,7\n*E\n"})
public final class p04 {

    @dza
    public final Map<hhe, Map<a<Object>, Object>> a = s53.createMapForCache(16);

    public static final class a<T> {
    }

    @k1b
    public final <T> T get(@dza hhe hheVar, @dza a<T> aVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(aVar, "key");
        Map<a<Object>, Object> map = this.a.get(hheVar);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }

    @dza
    public final <T> T getOrPut(@dza hhe hheVar, @dza a<T> aVar, @dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(aVar, "key");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        T t = (T) get(hheVar, aVar);
        if (t != null) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        set(hheVar, aVar, tInvoke);
        return tInvoke;
    }

    public final <T> void set(@dza hhe hheVar, @dza a<T> aVar, @dza T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(aVar, "key");
        t08.checkNotNullParameter(t, "value");
        Map<hhe, Map<a<Object>, Object>> map = this.a;
        Map<a<Object>, Object> mapCreateMapForCache = map.get(hheVar);
        if (mapCreateMapForCache == null) {
            mapCreateMapForCache = s53.createMapForCache(2);
            map.put(hheVar, mapCreateMapForCache);
        }
        mapCreateMapForCache.put(aVar, t);
    }
}
