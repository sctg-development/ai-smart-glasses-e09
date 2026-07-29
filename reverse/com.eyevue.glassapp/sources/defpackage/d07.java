package defpackage;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class d07 {
    public static final String a = "defaultGson";
    public static final String b = "delegateGson";
    public static final String c = "logUtilsGson";
    public static final Map<String, Gson> d = new ConcurrentHashMap();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends TypeToken<List<T>> {
    }

    private d07() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Gson a() {
        Map<String, Gson> map = d;
        Gson gson = map.get("logUtilsGson");
        if (gson != null) {
            return gson;
        }
        Gson gsonCreate = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
        map.put("logUtilsGson", gsonCreate);
        return gsonCreate;
    }

    private static Gson createGson() {
        return new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    }

    public static <T> T fromJson(String str, @kya Class<T> cls) {
        return (T) fromJson(getGson(), str, (Class) cls);
    }

    public static Type getArrayType(@kya Type type) {
        return TypeToken.getArray(type).getType();
    }

    public static Gson getGson(String str) {
        return d.get(str);
    }

    public static Type getListType(@kya Type type) {
        return TypeToken.getParameterized(List.class, type).getType();
    }

    public static Type getMapType(@kya Type type, @kya Type type2) {
        return TypeToken.getParameterized(Map.class, type, type2).getType();
    }

    public static Type getSetType(@kya Type type) {
        return TypeToken.getParameterized(Set.class, type).getType();
    }

    public static Type getType(@kya Type type, @kya Type... typeArr) {
        return TypeToken.getParameterized(type, typeArr).getType();
    }

    public static <T> List<T> jsonToList(String str) {
        return (List) getGson().fromJson(str, new a().getType());
    }

    public static void setGson(String str, Gson gson) {
        if (TextUtils.isEmpty(str) || gson == null) {
            return;
        }
        d.put(str, gson);
    }

    public static void setGsonDelegate(Gson gson) {
        if (gson == null) {
            return;
        }
        d.put("delegateGson", gson);
    }

    public static String toJson(Object obj) {
        return toJson(getGson(), obj);
    }

    public static <T> T fromJson(String str, @kya Type type) {
        return (T) fromJson(getGson(), str, type);
    }

    public static Gson getGson() {
        Map<String, Gson> map = d;
        Gson gson = map.get("delegateGson");
        if (gson != null) {
            return gson;
        }
        Gson gson2 = map.get("defaultGson");
        if (gson2 != null) {
            return gson2;
        }
        Gson gsonCreateGson = createGson();
        map.put("defaultGson", gsonCreateGson);
        return gsonCreateGson;
    }

    public static String toJson(Object obj, @kya Type type) {
        return toJson(getGson(), obj, type);
    }

    public static <T> T fromJson(@kya Reader reader, @kya Class<T> cls) {
        return (T) fromJson(getGson(), reader, (Class) cls);
    }

    public static String toJson(@kya Gson gson, Object obj) {
        return gson.toJson(obj);
    }

    public static <T> T fromJson(@kya Reader reader, @kya Type type) {
        return (T) fromJson(getGson(), reader, type);
    }

    public static String toJson(@kya Gson gson, Object obj, @kya Type type) {
        return gson.toJson(obj, type);
    }

    public static <T> T fromJson(@kya Gson gson, String str, @kya Class<T> cls) {
        return (T) gson.fromJson(str, (Class) cls);
    }

    public static <T> T fromJson(@kya Gson gson, String str, @kya Type type) {
        return (T) gson.fromJson(str, type);
    }

    public static <T> T fromJson(@kya Gson gson, Reader reader, @kya Class<T> cls) {
        return (T) gson.fromJson(reader, (Class) cls);
    }

    public static <T> T fromJson(@kya Gson gson, Reader reader, @kya Type type) {
        return (T) gson.fromJson(reader, type);
    }
}
