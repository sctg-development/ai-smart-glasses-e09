package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class r59 {
    public static final String a = "watchfun";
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

    private static void checkAndUpload(String str, String str2, String str3) {
        z49.save(str, str2, str3);
    }

    public static void d(String str, Object obj) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(obj);
            checkAndUpload("DEBUG", str, String.valueOf(obj));
        }
    }

    public static void dOnlyEvent(String str) {
        if (c) {
            o59.uploadEventAsync(str);
        }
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
            String functionName = getFunctionName();
            Log.e(a, str + "->" + functionName + str2 + "\n");
            StringBuilder sb = new StringBuilder();
            sb.append(functionName);
            sb.append(str2);
            checkAndUpload("ERROR", str, sb.toString());
        }
    }

    private static String getFunctionName() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(r59.class.getName())) {
                return "[ Thread: " + Thread.currentThread().getName() + ": (" + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + " ]";
            }
        }
        return null;
    }

    public static void i(String str, Object obj) {
        if (c) {
            Log.i(a, str + "->" + obj);
            checkAndUpload("INFO", str, String.valueOf(obj));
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
            checkAndUpload("VERBOSE", str, String.valueOf(obj));
        }
    }

    public static void w(String str, Object obj) {
        if (c) {
            Log.w(a, str + "->" + obj);
            checkAndUpload("WARN", str, String.valueOf(obj));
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
            checkAndUpload("DEBUG", str, String.valueOf(str2));
        }
    }

    public static void i(String str, String str2) {
        if (c) {
            Log.i(a, str + "->" + str2);
            checkAndUpload("INFO", str, String.valueOf(str2));
        }
    }

    public static void v(String str, String str2) {
        if (c) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("->");
            sb.append(str2);
            checkAndUpload("VERBOSE", str, String.valueOf(str2));
        }
    }

    public static void w(String str, String str2) {
        if (c) {
            Log.w(a, str + "->" + str2);
            checkAndUpload("WARN", str, String.valueOf(str2));
        }
    }
}
