package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fu7 {

    @dza
    public static final soa a = new soa(0);

    @dza
    public static final <V> eu7<V> emptyIntObjectMap() {
        soa soaVar = a;
        t08.checkNotNull(soaVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return soaVar;
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf() {
        soa soaVar = a;
        t08.checkNotNull(soaVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf() {
        return new soa<>(0, 1, null);
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf(int i, V v) {
        soa soaVar = new soa(0, 1, null);
        soaVar.set(i, v);
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf(int i, V v) {
        soa<V> soaVar = new soa<>(0, 1, null);
        soaVar.set(i, v);
        return soaVar;
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf(int i, V v, int i2, V v2) {
        soa soaVar = new soa(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf(int i, V v, int i2, V v2) {
        soa<V> soaVar = new soa<>(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        return soaVar;
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf(int i, V v, int i2, V v2, int i3, V v3) {
        soa soaVar = new soa(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf(int i, V v, int i2, V v2, int i3, V v3) {
        soa<V> soaVar = new soa<>(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        return soaVar;
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf(int i, V v, int i2, V v2, int i3, V v3, int i4, V v4) {
        soa soaVar = new soa(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        soaVar.set(i4, v4);
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf(int i, V v, int i2, V v2, int i3, V v3, int i4, V v4) {
        soa<V> soaVar = new soa<>(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        soaVar.set(i4, v4);
        return soaVar;
    }

    @dza
    public static final <V> eu7<V> intObjectMapOf(int i, V v, int i2, V v2, int i3, V v3, int i4, V v4, int i5, V v5) {
        soa soaVar = new soa(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        soaVar.set(i4, v4);
        soaVar.set(i5, v5);
        return soaVar;
    }

    @dza
    public static final <V> soa<V> mutableIntObjectMapOf(int i, V v, int i2, V v2, int i3, V v3, int i4, V v4, int i5, V v5) {
        soa<V> soaVar = new soa<>(0, 1, null);
        soaVar.set(i, v);
        soaVar.set(i2, v2);
        soaVar.set(i3, v3);
        soaVar.set(i4, v4);
        soaVar.set(i5, v5);
        return soaVar;
    }
}
