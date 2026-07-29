package defpackage;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class r80 {
    private r80() {
    }

    @r1d
    public static void checkArgument(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    @r1d
    public static int checkIndex(int i, int i2, int i3) {
        if (i < i2 || i >= i3) {
            throw new IndexOutOfBoundsException();
        }
        return i;
    }

    @r1d
    public static void checkMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Not in applications main thread");
        }
    }

    @r1d
    @su4({"#1"})
    public static String checkNotEmpty(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    @r1d
    @su4({"#1"})
    public static <T> T checkNotNull(@l1b T t) {
        t.getClass();
        return t;
    }

    @r1d
    public static void checkState(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    @r1d
    @su4({"#1"})
    public static <T> T checkStateNotNull(@l1b T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException();
    }

    @r1d
    public static void checkArgument(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @r1d
    @su4({"#1"})
    public static <T> T checkNotNull(@l1b T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @r1d
    public static void checkState(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    @r1d
    @su4({"#1"})
    public static <T> T checkStateNotNull(@l1b T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    @r1d
    @su4({"#1"})
    public static String checkNotEmpty(@l1b String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }
}
