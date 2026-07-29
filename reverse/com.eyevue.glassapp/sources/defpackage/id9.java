package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mmkv.MMKV;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMMKVUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMKVUtils.kt\ncom/eyevue/common/utils/MMKVUtils\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n216#2,2:212\n1863#3,2:214\n1863#3,2:216\n*S KotlinDebug\n*F\n+ 1 MMKVUtils.kt\ncom/eyevue/common/utils/MMKVUtils\n*L\n118#1:212,2\n136#1:214,2\n163#1:216,2\n*E\n"})
public final class id9 {
    public static MMKV b;

    @dza
    public static final id9 a = new id9();
    public static final int c = 8;

    @ddf(parameters = 1)
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final String b = "video_stabilization";

        @dza
        public static final String c = "image_up_scale";
        public static final int d = 0;

        private a() {
        }
    }

    private id9() {
    }

    public static /* synthetic */ boolean getBoolean$default(id9 id9Var, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return id9Var.getBoolean(str, z);
    }

    public static /* synthetic */ float getFloat$default(id9 id9Var, String str, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return id9Var.getFloat(str, f);
    }

    public static /* synthetic */ int getInt$default(id9 id9Var, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return id9Var.getInt(str, i);
    }

    public static /* synthetic */ long getLong$default(id9 id9Var, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return id9Var.getLong(str, j);
    }

    public static /* synthetic */ String getString$default(id9 id9Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return id9Var.getString(str, str2);
    }

    private final Object getValueByKey(String str) {
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        if (!mmkv.contains(str)) {
            return null;
        }
        MMKV mmkv2 = b;
        if (mmkv2 == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv2 = null;
        }
        if (mmkv2.decodeString(str, null) != null) {
            return getString$default(this, str, null, 2, null);
        }
        MMKV mmkv3 = b;
        if (mmkv3 == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv3 = null;
        }
        if (mmkv3.decodeInt(str, Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            return Integer.valueOf(getInt$default(this, str, 0, 2, null));
        }
        MMKV mmkv4 = b;
        if (mmkv4 == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv4 = null;
        }
        return mmkv4.decodeLong(str, Long.MIN_VALUE) != Long.MIN_VALUE ? Long.valueOf(getLong$default(this, str, 0L, 2, null)) : Float.valueOf(getFloat$default(this, str, 0.0f, 2, null));
    }

    public final void clearAll() {
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.clearAll();
    }

    public final boolean contains(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        return mmkv.contains(str);
    }

    @dza
    public final Map<String, Object> getAll(@dza List<String> list) {
        t08.checkNotNullParameter(list, "keys");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : list) {
            linkedHashMap.put(str, a.getValueByKey(str));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final Set<String> getAllKeys() {
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        String[] strArrAllKeys = mmkv.allKeys();
        t08.checkNotNull(strArrAllKeys, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        return (Set) strArrAllKeys;
    }

    public final boolean getBoolean(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        return mmkv.decodeBool(str, z);
    }

    public final int getCount() {
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        String[] strArrAllKeys = mmkv.allKeys();
        if (strArrAllKeys != null) {
            return strArrAllKeys.length;
        }
        return 0;
    }

    public final float getFloat(@dza String str, float f) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        return mmkv.decodeFloat(str, f);
    }

    public final int getInt(@dza String str, int i) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        return mmkv.decodeInt(str, i);
    }

    public final long getLong(@dza String str, long j) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        return mmkv.decodeLong(str, j);
    }

    @dza
    public final String getString(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "defaultValue");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        String strDecodeString = mmkv.decodeString(str, str2);
        return strDecodeString == null ? str2 : strDecodeString;
    }

    public final void init(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        System.out.println((Object) ("MMKV root: " + MMKV.initialize(context)));
        b = MMKV.defaultMMKV();
    }

    public final void initWithId(@dza Context context, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "mmkvId");
        MMKV.initialize(context);
        b = MMKV.mmkvWithID(str, 2);
    }

    public final void putAll(@dza Map<String, ? extends Object> map) {
        t08.checkNotNullParameter(map, "data");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        SharedPreferences.Editor editorEdit = mmkv.edit();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Number) value).floatValue());
            } else {
                if (!(value instanceof Long)) {
                    throw new IllegalArgumentException("Unsupported type: " + value.getClass().getSimpleName());
                }
                editorEdit.putLong(key, ((Number) value).longValue());
            }
        }
        editorEdit.apply();
    }

    public final void putBoolean(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.encode(str, z);
    }

    public final void putFloat(@dza String str, float f) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.encode(str, f);
    }

    public final void putInt(@dza String str, int i) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.encode(str, i);
    }

    public final void putLong(@dza String str, long j) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.encode(str, j);
    }

    public final void putString(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(str2, "value");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.encode(str, str2);
    }

    public final void remove(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        mmkv.removeValueForKey(str);
    }

    public final void removeKeys(@dza List<String> list) {
        t08.checkNotNullParameter(list, "keys");
        MMKV mmkv = b;
        if (mmkv == null) {
            t08.throwUninitializedPropertyAccessException("mmkv");
            mmkv = null;
        }
        SharedPreferences.Editor editorEdit = mmkv.edit();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }
}
