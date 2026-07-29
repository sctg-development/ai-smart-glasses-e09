package defpackage;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class dgg {
    public static final String a = "TraceCompat";
    public static long b;
    public static Method c;
    public static Method d;
    public static Method e;
    public static Method f;

    @smd(29)
    public static class a {
        private a() {
        }

        @la4
        public static void a(String str, int i) {
            Trace.beginAsyncSection(str, i);
        }

        @la4
        public static void b(String str, int i) {
            Trace.endAsyncSection(str, i);
        }

        @la4
        public static boolean c() {
            return Trace.isEnabled();
        }

        @la4
        public static void d(String str, long j) {
            Trace.setCounter(str, j);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                c = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                d = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                e = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e2) {
                Log.i(a, "Unable to initialize via reflection.", e2);
            }
        }
    }

    private dgg() {
    }

    public static void beginAsyncSection(@kya String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(str, i);
        } else {
            try {
                d.invoke(null, Long.valueOf(b), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    public static void beginSection(@kya String str) {
        Trace.beginSection(str);
    }

    public static void endAsyncSection(@kya String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.b(str, i);
        } else {
            try {
                e.invoke(null, Long.valueOf(b), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static boolean isEnabled() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.c();
        }
        try {
            return ((Boolean) c.invoke(null, Long.valueOf(b))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void setCounter(@kya String str, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.d(str, i);
        } else {
            try {
                f.invoke(null, Long.valueOf(b), str, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }
}
