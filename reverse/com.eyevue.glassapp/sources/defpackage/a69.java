package defpackage;

import android.content.Context;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class a69 {
    public static final String a = "^_^";
    public static final String b = "a69";
    public static final int c = 4000;
    public static boolean d = true;
    public static final String e = "====================================================================================================";
    public static boolean f = true;
    public static boolean g = true;
    public static boolean h = true;
    public static boolean i = true;
    public static boolean j = true;

    public enum a {
        V,
        D,
        I,
        W,
        E
    }

    public static class b {
        public long a = SystemClock.elapsedRealtime();

        public long end() {
            return SystemClock.elapsedRealtime() - this.a;
        }
    }

    private static String buildMessage(String str, Object[] objArr) {
        String strSubstring;
        int lineNumber;
        String methodName;
        String fileName;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    str = String.format(Locale.US, str, objArr);
                }
            } catch (Exception e2) {
                e(e2, b, e2.getMessage(), new Object[0]);
                return "----->ERROR LOG STRING<------";
            }
        }
        if (!d) {
            return str;
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i2 = 2; i2 < stackTrace.length; i2++) {
            if (!stackTrace[i2].getClass().equals(a69.class)) {
                String className = stackTrace[i2].getClassName();
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
                methodName = stackTrace[i2].getMethodName();
                fileName = stackTrace[i2].getFileName();
                lineNumber = stackTrace[i2].getLineNumber();
                Locale locale = Locale.US;
                return String.format(locale, "%s> %s", formatLength(String.format(locale, "[%03d] %s.%s(%s:%d)", Long.valueOf(Thread.currentThread().getId()), strSubstring, methodName, fileName, Integer.valueOf(lineNumber)), 93), str);
            }
        }
        strSubstring = "";
        lineNumber = 0;
        methodName = "";
        fileName = methodName;
        Locale locale2 = Locale.US;
        return String.format(locale2, "%s> %s", formatLength(String.format(locale2, "[%03d] %s.%s(%s:%d)", Long.valueOf(Thread.currentThread().getId()), strSubstring, methodName, fileName, Integer.valueOf(lineNumber)), 93), str);
    }

    private static void cacheLongLog(String str, String str2) {
        cacheLongLog(str, str2, null);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (g) {
            cacheLongLog(formatLength(a + str, 28), buildMessage(str2, objArr));
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (j) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.e(length, strBuildMessage);
            cacheLongLog(length, strBuildMessage);
        }
    }

    private static String formatLength(String str, int i2) {
        StringBuilder sb = new StringBuilder();
        if (str.length() >= i2) {
            sb.append(str);
        } else {
            sb.append(str);
            sb.append(e.substring(0, i2 - str.length()));
        }
        return sb.toString();
    }

    @pxf(19)
    public static File getAvailableExternalCacheDir(Context context) {
        File[] externalCacheDirs = context.getExternalCacheDirs();
        for (int length = externalCacheDirs.length - 1; length >= 0; length--) {
            File file = externalCacheDirs[length];
            if (file != null && "mounted".equals(Environment.getStorageState(file))) {
                return file;
            }
        }
        return null;
    }

    public static void i(String str, String str2, Object... objArr) {
        if (h) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.i(length, strBuildMessage);
            cacheLongLog(length, strBuildMessage);
        }
    }

    public static boolean isFileExists(String str) {
        return isFileExists(new File(str));
    }

    public static void printCaller() {
        if (d) {
            try {
                StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
                StringBuilder sb = new StringBuilder();
                sb.append("print caller info\n==========BEGIN OF CALLER INFO============\n");
                for (int i2 = 2; i2 < stackTrace.length; i2++) {
                    String className = stackTrace[i2].getClassName();
                    sb.append(String.format(Locale.US, "[%03d] %s.%s(%s:%d)", Long.valueOf(Thread.currentThread().getId()), className.substring(className.lastIndexOf(46) + 1), stackTrace[i2].getMethodName(), stackTrace[i2].getFileName(), Integer.valueOf(stackTrace[i2].getLineNumber())));
                    sb.append("\n");
                }
                sb.append("==========END OF CALLER INFO============");
                i(b, sb.toString(), new Object[0]);
            } catch (Exception e2) {
                e(e2, b, e2.getMessage(), new Object[0]);
            }
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (f) {
            cacheLongLog(formatLength(a + str, 28), buildMessage(str2, objArr));
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (i) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.w(length, strBuildMessage);
            cacheLongLog(length, strBuildMessage);
        }
    }

    @pxf(19)
    private static void cacheLongLog(String str, String str2, Throwable th) {
    }

    public static boolean isFileExists(File file) {
        return file != null && file.exists();
    }

    public static void d(Throwable th, String str, String str2, Object... objArr) {
        if (g) {
            cacheLongLog(formatLength(a + str, 28), buildMessage(str2, objArr), th);
        }
    }

    public static void v(Throwable th, String str, String str2, Object... objArr) {
        if (f) {
            cacheLongLog(formatLength(a + str, 28), buildMessage(str2, objArr), th);
        }
    }

    public static void e(Throwable th, String str, String str2, Object... objArr) {
        if (j) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.e(length, strBuildMessage, th);
            cacheLongLog(length, strBuildMessage, th);
        }
    }

    public static void i(Throwable th, String str, String str2, Object... objArr) {
        if (h) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.i(length, strBuildMessage, th);
            cacheLongLog(length, strBuildMessage, th);
        }
    }

    public static void w(Throwable th, String str, String str2, Object... objArr) {
        if (i) {
            String strBuildMessage = buildMessage(str2, objArr);
            String length = formatLength(a + str, 28);
            Log.w(length, strBuildMessage, th);
            cacheLongLog(length, strBuildMessage, th);
        }
    }
}
