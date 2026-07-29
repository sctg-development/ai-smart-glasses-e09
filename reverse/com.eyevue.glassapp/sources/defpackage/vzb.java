package defpackage;

import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vzb {

    @smd(29)
    public static class a {
        private a() {
        }

        @la4
        public static <T extends Parcelable> List<T> a(@kya Parcel parcel, @kya List<T> list, @l1b ClassLoader classLoader) {
            return parcel.readParcelableList(list, classLoader);
        }
    }

    @smd(30)
    public static class b {
        private b() {
        }

        @la4
        public static Parcelable.Creator<?> a(@kya Parcel parcel, @l1b ClassLoader classLoader) {
            return parcel.readParcelableCreator(classLoader);
        }
    }

    @smd(33)
    public static class c {
        private c() {
        }

        @la4
        public static <T> T[] a(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return (T[]) parcel.readArray(classLoader, cls);
        }

        @la4
        public static <T> ArrayList<T> b(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readArrayList(classLoader, cls);
        }

        @la4
        public static <V, K> HashMap<K, V> c(Parcel parcel, ClassLoader classLoader, Class<? extends K> cls, Class<? extends V> cls2) {
            return parcel.readHashMap(classLoader, cls, cls2);
        }

        @la4
        public static <T> void d(@kya Parcel parcel, @kya List<? super T> list, @l1b ClassLoader classLoader, @kya Class<T> cls) {
            parcel.readList(list, classLoader, cls);
        }

        @la4
        public static <K, V> void e(Parcel parcel, Map<? super K, ? super V> map, ClassLoader classLoader, Class<K> cls, Class<V> cls2) {
            parcel.readMap(map, classLoader, cls, cls2);
        }

        @la4
        public static <T extends Parcelable> T f(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
            return (T) parcel.readParcelable(classLoader, cls);
        }

        @la4
        public static <T> T[] g(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
            return (T[]) parcel.readParcelableArray(classLoader, cls);
        }

        @la4
        public static <T> Parcelable.Creator<T> h(Parcel parcel, ClassLoader classLoader, Class<T> cls) {
            return parcel.readParcelableCreator(classLoader, cls);
        }

        @la4
        public static <T> List<T> i(@kya Parcel parcel, @kya List<T> list, @l1b ClassLoader classLoader, @kya Class<T> cls) {
            return parcel.readParcelableList(list, classLoader, cls);
        }

        @la4
        public static <T extends Serializable> T j(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
            return (T) parcel.readSerializable(classLoader, cls);
        }

        @la4
        public static <T> SparseArray<T> k(Parcel parcel, ClassLoader classLoader, Class<? extends T> cls) {
            return parcel.readSparseArray(classLoader, cls);
        }
    }

    private vzb() {
    }

    @l1b
    @nrf({"ArrayReturn", "NullableCollection"})
    public static <T> Object[] readArray(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? c.a(parcel, classLoader, cls) : parcel.readArray(classLoader);
    }

    @l1b
    @nrf({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> readArrayList(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? c.b(parcel, classLoader, cls) : parcel.readArrayList(classLoader);
    }

    public static boolean readBoolean(@kya Parcel parcel) {
        return parcel.readInt() != 0;
    }

    @l1b
    @nrf({"ConcreteCollection", "NullableCollection"})
    public static <K, V> HashMap<K, V> readHashMap(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<? extends K> cls, @kya Class<? extends V> cls2) {
        return Build.VERSION.SDK_INT >= 34 ? c.c(parcel, classLoader, cls, cls2) : parcel.readHashMap(classLoader);
    }

    public static <T> void readList(@kya Parcel parcel, @kya List<? super T> list, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.d(parcel, list, classLoader, cls);
        } else {
            parcel.readList(list, classLoader);
        }
    }

    public static <K, V> void readMap(@kya Parcel parcel, @kya Map<? super K, ? super V> map, @l1b ClassLoader classLoader, @kya Class<K> cls, @kya Class<V> cls2) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.e(parcel, map, classLoader, cls, cls2);
        } else {
            parcel.readMap(map, classLoader);
        }
    }

    @l1b
    public static <T extends Parcelable> T readParcelable(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) c.f(parcel, classLoader, cls);
        }
        T t = (T) parcel.readParcelable(classLoader);
        if (t == null || cls.isInstance(t)) {
            return t;
        }
        throw new BadParcelableException("Parcelable " + t.getClass() + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l1b
    @Deprecated
    @nrf({"ArrayReturn", "NullableCollection"})
    public static <T> T[] readParcelableArray(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T[]) c.g(parcel, classLoader, cls);
        }
        T[] tArr = (T[]) parcel.readParcelableArray(classLoader);
        if (cls.isAssignableFrom(Parcelable.class)) {
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, tArr.length));
        for (int i = 0; i < tArr.length; i++) {
            try {
                tArr2[i] = cls.cast(tArr[i]);
            } catch (ClassCastException unused) {
                throw new BadParcelableException("Parcelable at index " + i + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
            }
        }
        return tArr2;
    }

    @l1b
    @nrf({"ArrayReturn", "NullableCollection"})
    public static <T> Parcelable[] readParcelableArrayTyped(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) c.g(parcel, classLoader, cls) : parcel.readParcelableArray(classLoader);
    }

    @smd(30)
    @l1b
    public static <T> Parcelable.Creator<T> readParcelableCreator(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? c.h(parcel, classLoader, cls) : (Parcelable.Creator<T>) b.a(parcel, classLoader);
    }

    @kya
    @smd(api = 29)
    public static <T> List<T> readParcelableList(@kya Parcel parcel, @kya List<T> list, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? c.i(parcel, list, classLoader, cls) : a.a(parcel, list, classLoader);
    }

    @l1b
    public static <T extends Serializable> T readSerializable(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<T> cls) {
        return Build.VERSION.SDK_INT >= 33 ? (T) c.j(parcel, classLoader, cls) : (T) parcel.readSerializable();
    }

    @l1b
    public static <T> SparseArray<T> readSparseArray(@kya Parcel parcel, @l1b ClassLoader classLoader, @kya Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? c.k(parcel, classLoader, cls) : parcel.readSparseArray(classLoader);
    }

    public static void writeBoolean(@kya Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }
}
