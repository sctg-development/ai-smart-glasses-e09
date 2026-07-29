package defpackage;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@g17
@i48
@vp4
public final class iw4 {

    @g17
    public static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> a = new WeakHashMap();

    @g17
    public static final class a<T extends Enum<T>> extends rz2<String, T> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Class<T> c;

        public a(Class<T> enumClass) {
            this.c = (Class) bqc.checkNotNull(enumClass);
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (object instanceof a) {
                return this.c.equals(((a) object).c);
            }
            return false;
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(T enumValue) {
            return enumValue.name();
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T e(String str) {
            return (T) Enum.valueOf(this.c, str);
        }

        public int hashCode() {
            return this.c.hashCode();
        }

        public String toString() {
            return "Enums.stringConverter(" + this.c.getName() + ".class)";
        }
    }

    private iw4() {
    }

    @g17
    public static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> a(Class<T> enumClass) {
        Map<String, WeakReference<? extends Enum<?>>> mapPopulateCache;
        Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> map = a;
        synchronized (map) {
            try {
                mapPopulateCache = map.get(enumClass);
                if (mapPopulateCache == null) {
                    mapPopulateCache = populateCache(enumClass);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapPopulateCache;
    }

    @g17
    public static Field getField(Enum<?> enumValue) {
        try {
            return enumValue.getDeclaringClass().getDeclaredField(enumValue.name());
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    public static <T extends Enum<T>> cqb<T> getIfPresent(Class<T> enumClass, String value) {
        bqc.checkNotNull(enumClass);
        bqc.checkNotNull(value);
        return pfc.d(enumClass, value);
    }

    @g17
    private static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> populateCache(Class<T> enumClass) {
        HashMap map = new HashMap();
        for (Enum r2 : EnumSet.allOf(enumClass)) {
            map.put(r2.name(), new WeakReference(r2));
        }
        a.put(enumClass, map);
        return map;
    }

    @g17
    public static <T extends Enum<T>> rz2<String, T> stringConverter(Class<T> enumClass) {
        return new a(enumClass);
    }
}
