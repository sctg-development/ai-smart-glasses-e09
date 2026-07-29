package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class io {
    public static boolean a;
    public static final Class<?> b = getClassForName("libcore.io.Memory");
    public static final boolean c;

    static {
        c = (a || getClassForName("org.robolectric.Robolectric") == null) ? false : true;
    }

    private io() {
    }

    public static Class<?> a() {
        return b;
    }

    public static boolean b() {
        return a || !(b == null || c);
    }

    private static <T> Class<T> getClassForName(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
