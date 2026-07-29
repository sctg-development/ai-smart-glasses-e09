package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class u6c {
    public static final im7 a;

    static {
        Object obj;
        Class<?> cls;
        im7 im7Var;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                im7Var = (im7) cls.asSubclass(im7.class).getConstructor(rwf.class).newInstance(im7.d);
            } catch (Throwable th2) {
                obj = th2;
                im7Var = null;
            }
        } else {
            im7Var = null;
        }
        if (im7Var != null) {
            a = im7Var;
        } else {
            a = new im7(im7.d);
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, u6c.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private u6c() {
    }

    public static void attachTag(rwf rwfVar) {
        a.a(rwfVar);
    }

    public static rwf createTag() {
        return im7.d;
    }

    public static void event(String str, rwf rwfVar) {
        a.h(str, rwfVar);
    }

    @ka4
    @Deprecated
    public static du8 link() {
        return im7.e;
    }

    public static void linkIn(du8 du8Var) {
        a.j(du8Var);
    }

    public static du8 linkOut() {
        return a.k();
    }

    @vn1
    public static boolean setEnabled(boolean z) {
        return a.o(z, false);
    }

    public static void startTask(String str, rwf rwfVar) {
        a.r(str, rwfVar);
    }

    public static void stopTask() {
        a.t();
    }

    @sna
    public static oyf traceTask(String str) {
        a.q(str);
        return oyf.a;
    }

    public static void attachTag(String str, String str2) {
        a.e(str, str2);
    }

    public static rwf createTag(long j) {
        return a.f("", j);
    }

    public static void event(String str) {
        a.g(str);
    }

    public static void startTask(String str) {
        a.q(str);
    }

    public static void stopTask(String str, rwf rwfVar) {
        a.v(str, rwfVar);
    }

    public static void attachTag(String str, long j) {
        a.b(str, j);
    }

    public static rwf createTag(String str) {
        return a.f(str, Long.MIN_VALUE);
    }

    public static void event(String str, String str2) {
        a.i(str, str2);
    }

    public static <T> void startTask(T t, fkf<? super T> fkfVar) {
        a.p(t, fkfVar);
    }

    public static void stopTask(String str) {
        a.u(str);
    }

    @sna
    public static <T> oyf traceTask(T t, fkf<? super T> fkfVar) {
        a.p(t, fkfVar);
        return oyf.a;
    }

    public static void attachTag(String str, long j, long j2) {
        a.c(str, j, j2);
    }

    public static rwf createTag(String str, long j) {
        return a.f(str, j);
    }

    public static void startTask(String str, String str2) {
        a.s(str, str2);
    }

    public static void stopTask(String str, String str2) {
        a.w(str, str2);
    }

    public static <T> void attachTag(String str, T t, fkf<? super T> fkfVar) {
        a.d(str, t, fkfVar);
    }
}
