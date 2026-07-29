package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class q59 {
    public static final String a = "watchfun_log";
    public static final String b = "->";
    public static boolean c = true;
    public static final int d = 4;

    private static String buildLogString(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        StackTraceElement stackTraceElement = new Throwable().fillInStackTrace().getStackTrace()[2];
        return wja.c + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ")." + stackTraceElement.getMethodName() + "():" + str;
    }

    public static void d(String str, Object obj) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(obj);
        }
    }

    public static void dOnlyEvent(String str) {
    }

    public static void dStackTrace(String str, Object obj) {
        if (c) {
            String functionName = getFunctionName();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(functionName);
            sb.append("\n");
            sb.append(obj);
        }
    }

    public static void e(String str, String str2) {
        if (c) {
            Log.e(a, str + "->" + getFunctionName() + str2 + "\n");
        }
    }

    private static String getFunctionName() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(q59.class.getName())) {
                return "[ Thread: " + Thread.currentThread().getName() + ": (" + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + " ]";
            }
        }
        return null;
    }

    public static void i(String str, Object obj) {
        if (c) {
            Log.i(a, str + "->" + obj);
        }
    }

    public static void setLogFlag(boolean z) {
        c = z;
    }

    public static void v(String str, Object obj) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(obj);
        }
    }

    public static void w(String str, Object obj) {
        if (c) {
            Log.w(a, str + "->" + obj);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(buildLogString(str2, objArr));
        }
    }

    public static void i(String str, String str2, Object... objArr) {
        if (c) {
            Log.i(a, str + "->" + buildLogString(str2, objArr));
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(buildLogString(str2, objArr));
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (c) {
            Log.w(a, str + "->" + buildLogString(str2, objArr));
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (c) {
            Log.e(a, str + "->" + str2, th);
        }
    }

    public static void d(String str, String str2) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(str2);
        }
    }

    public static void i(String str, String str2) {
        if (c) {
            Log.i(a, str + "->" + str2);
        }
    }

    public static void v(String str, String str2) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(str2);
        }
    }

    public static void w(String str, String str2) {
        if (c) {
            Log.w(a, str + "->" + str2);
        }
    }
}
