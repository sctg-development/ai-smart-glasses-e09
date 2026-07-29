package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preferences.kt\nandroidx/datastore/preferences/core/MutablePreferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,361:1\n1#2:362\n1179#3,2:363\n1253#3,4:365\n13579#4,2:369\n167#5,3:371\n*S KotlinDebug\n*F\n+ 1 Preferences.kt\nandroidx/datastore/preferences/core/MutablePreferences\n*L\n158#1:363,2\n158#1:365,4\n250#1:369,2\n283#1:371,3\n*E\n"})
public final class spa extends jrc {

    @dza
    public final Map<jrc.a<?>, Object> a;

    @dza
    public final za0 b;

    public static final class a extends ah8 implements gm6<Map.Entry<jrc.a<?>, Object>, CharSequence> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(@dza Map.Entry<jrc.a<?>, Object> entry) {
            t08.checkNotNullParameter(entry, "entry");
            Object value = entry.getValue();
            return ou6.a.d + entry.getKey().getName() + " = " + (value instanceof byte[] ? a80.joinToString$default((byte[]) value, (CharSequence) ", ", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (gm6) null, 56, (Object) null) : String.valueOf(entry.getValue()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public spa() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @Override // defpackage.jrc
    @dza
    public Map<jrc.a<?>, Object> asMap() {
        zvb zvbVar;
        Set<Map.Entry<jrc.a<?>, Object>> setEntrySet = this.a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                zvbVar = new zvb(key, bArrCopyOf);
            } else {
                zvbVar = new zvb(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
        }
        return je.immutableMap(linkedHashMap);
    }

    public final void checkNotFrozen$datastore_preferences_core_release() {
        if (this.b.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void clear() {
        checkNotFrozen$datastore_preferences_core_release();
        this.a.clear();
    }

    @Override // defpackage.jrc
    public <T> boolean contains(@dza jrc.a<T> aVar) {
        t08.checkNotNullParameter(aVar, "key");
        return this.a.containsKey(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    public boolean equals(@k1b Object obj) {
        boolean zAreEqual;
        if (!(obj instanceof spa)) {
            return false;
        }
        spa spaVar = (spa) obj;
        Map<jrc.a<?>, Object> map = spaVar.a;
        if (map == this.a) {
            return true;
        }
        if (map.size() != this.a.size()) {
            return false;
        }
        Map<jrc.a<?>, Object> map2 = spaVar.a;
        if (!map2.isEmpty()) {
            for (Map.Entry<jrc.a<?>, Object> entry : map2.entrySet()) {
                Object obj2 = this.a.get(entry.getKey());
                if (obj2 != null) {
                    Object value = entry.getValue();
                    if (!(value instanceof byte[])) {
                        zAreEqual = t08.areEqual(value, obj2);
                    } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                        zAreEqual = true;
                    } else {
                        zAreEqual = false;
                    }
                } else {
                    zAreEqual = false;
                }
                if (!zAreEqual) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void freeze$datastore_preferences_core_release() {
        this.b.set(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jrc
    @k1b
    public <T> T get(@dza jrc.a<T> aVar) {
        t08.checkNotNullParameter(aVar, "key");
        T t = (T) this.a.get(aVar);
        if (!(t instanceof byte[])) {
            return t;
        }
        byte[] bArr = (byte[]) t;
        T t2 = (T) Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(t2, "copyOf(this, size)");
        return t2;
    }

    @dza
    public final Map<jrc.a<?>, Object> getPreferencesMap$datastore_preferences_core_release() {
        return this.a;
    }

    public int hashCode() {
        Iterator<T> it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final void minusAssign(@dza jrc.a<?> aVar) {
        t08.checkNotNullParameter(aVar, "key");
        checkNotFrozen$datastore_preferences_core_release();
        remove(aVar);
    }

    public final void plusAssign(@dza jrc jrcVar) {
        t08.checkNotNullParameter(jrcVar, "prefs");
        checkNotFrozen$datastore_preferences_core_release();
        this.a.putAll(jrcVar.asMap());
    }

    public final void putAll(@dza jrc.b<?>... bVarArr) {
        t08.checkNotNullParameter(bVarArr, "pairs");
        checkNotFrozen$datastore_preferences_core_release();
        for (jrc.b<?> bVar : bVarArr) {
            setUnchecked$datastore_preferences_core_release(bVar.getKey$datastore_preferences_core_release(), bVar.getValue$datastore_preferences_core_release());
        }
    }

    public final <T> T remove(@dza jrc.a<T> aVar) {
        t08.checkNotNullParameter(aVar, "key");
        checkNotFrozen$datastore_preferences_core_release();
        return (T) this.a.remove(aVar);
    }

    public final <T> void set(@dza jrc.a<T> aVar, T t) {
        t08.checkNotNullParameter(aVar, "key");
        setUnchecked$datastore_preferences_core_release(aVar, t);
    }

    public final void setUnchecked$datastore_preferences_core_release(@dza jrc.a<?> aVar, @k1b Object obj) {
        t08.checkNotNullParameter(aVar, "key");
        checkNotFrozen$datastore_preferences_core_release();
        if (obj == null) {
            remove(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.a.put(aVar, je.immutableCopyOfSet((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.a.put(aVar, obj);
            return;
        }
        Map<jrc.a<?>, Object> map = this.a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        map.put(aVar, bArrCopyOf);
    }

    @dza
    public String toString() {
        return d92.joinToString$default(this.a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.a, 24, null);
    }

    public /* synthetic */ spa(Map map, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new LinkedHashMap() : map, (i & 2) != 0 ? true : z);
    }

    public final void plusAssign(@dza jrc.b<?> bVar) {
        t08.checkNotNullParameter(bVar, "pair");
        checkNotFrozen$datastore_preferences_core_release();
        putAll(bVar);
    }

    public spa(@dza Map<jrc.a<?>, Object> map, boolean z) {
        t08.checkNotNullParameter(map, "preferencesMap");
        this.a = map;
        this.b = new za0(z);
    }
}
