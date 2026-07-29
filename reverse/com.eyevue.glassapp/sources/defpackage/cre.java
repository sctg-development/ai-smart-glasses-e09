package defpackage;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSharedPreferencesMigration.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/migrations/SharedPreferencesView\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n515#2:324\n500#2,6:325\n442#2:331\n392#2:332\n1238#3,4:333\n1#4:337\n*S KotlinDebug\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/migrations/SharedPreferencesView\n*L\n303#1:324\n303#1:325,6\n305#1:331\n305#1:332\n305#1:333,4\n*E\n"})
public final class cre {

    @dza
    public final SharedPreferences a;

    @k1b
    public final Set<String> b;

    public cre(@dza SharedPreferences sharedPreferences, @k1b Set<String> set) {
        t08.checkNotNullParameter(sharedPreferences, "prefs");
        this.a = sharedPreferences;
        this.b = set;
    }

    private final String checkKey(String str) {
        Set<String> set = this.b;
        if (set == null || set.contains(str)) {
            return str;
        }
        throw new IllegalStateException(("Can't access key outside migration: " + str).toString());
    }

    public static /* synthetic */ String getString$default(cre creVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return creVar.getString(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Set getStringSet$default(cre creVar, String str, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = null;
        }
        return creVar.getStringSet(str, set);
    }

    public final boolean contains(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        return this.a.contains(checkKey(str));
    }

    @dza
    public final Map<String, Object> getAll() {
        Map<String, ?> all = this.a.getAll();
        t08.checkNotNullExpressionValue(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set<String> set = this.b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(og9.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = d92.toSet((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        return linkedHashMap2;
    }

    public final boolean getBoolean(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "key");
        return this.a.getBoolean(checkKey(str), z);
    }

    public final float getFloat(@dza String str, float f) {
        t08.checkNotNullParameter(str, "key");
        return this.a.getFloat(checkKey(str), f);
    }

    public final int getInt(@dza String str, int i) {
        t08.checkNotNullParameter(str, "key");
        return this.a.getInt(checkKey(str), i);
    }

    public final long getLong(@dza String str, long j) {
        t08.checkNotNullParameter(str, "key");
        return this.a.getLong(checkKey(str), j);
    }

    @k1b
    public final String getString(@dza String str, @k1b String str2) {
        t08.checkNotNullParameter(str, "key");
        return this.a.getString(checkKey(str), str2);
    }

    @k1b
    public final Set<String> getStringSet(@dza String str, @k1b Set<String> set) {
        t08.checkNotNullParameter(str, "key");
        Set<String> stringSet = this.a.getStringSet(checkKey(str), set);
        if (stringSet != null) {
            return d92.toMutableSet(stringSet);
        }
        return null;
    }
}
