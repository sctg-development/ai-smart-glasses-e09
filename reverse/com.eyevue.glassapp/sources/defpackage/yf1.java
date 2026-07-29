package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yf1 {

    @smd(33)
    public static class a {
        private a() {
        }

        @la4
        public static <T> T a(@kya Bundle bundle, @l1b String str, @kya Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }

        @la4
        public static <T> T[] b(@kya Bundle bundle, @l1b String str, @kya Class<T> cls) {
            return (T[]) bundle.getParcelableArray(str, cls);
        }

        @la4
        public static <T> ArrayList<T> c(@kya Bundle bundle, @l1b String str, @kya Class<? extends T> cls) {
            return bundle.getParcelableArrayList(str, cls);
        }

        @la4
        public static <T extends Serializable> T d(@kya Bundle bundle, @l1b String str, @kya Class<T> cls) {
            return (T) bundle.getSerializable(str, cls);
        }

        @la4
        public static <T> SparseArray<T> e(@kya Bundle bundle, @l1b String str, @kya Class<? extends T> cls) {
            return bundle.getSparseParcelableArray(str, cls);
        }
    }

    private yf1() {
    }

    @l1b
    @Deprecated
    public static IBinder getBinder(@kya Bundle bundle, @l1b String str) {
        return bundle.getBinder(str);
    }

    @l1b
    public static <T> T getParcelable(@kya Bundle bundle, @l1b String str, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.a(bundle, str, cls);
        }
        T t = (T) bundle.getParcelable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @l1b
    @nrf({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArray(@kya Bundle bundle, @l1b String str, @kya Class<? extends Parcelable> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) a.b(bundle, str, cls) : bundle.getParcelableArray(str);
    }

    @l1b
    @nrf({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> getParcelableArrayList(@kya Bundle bundle, @l1b String str, @kya Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? a.c(bundle, str, cls) : bundle.getParcelableArrayList(str);
    }

    @l1b
    public static <T extends Serializable> T getSerializable(@kya Bundle bundle, @l1b String str, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.d(bundle, str, cls);
        }
        T t = (T) bundle.getSerializable(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @l1b
    public static <T> SparseArray<T> getSparseParcelableArray(@kya Bundle bundle, @l1b String str, @kya Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? a.e(bundle, str, cls) : bundle.getSparseParcelableArray(str);
    }

    @Deprecated
    public static void putBinder(@kya Bundle bundle, @l1b String str, @l1b IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
