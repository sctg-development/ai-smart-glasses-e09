package defpackage;

import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class zwd {

    @Deprecated
    public static final int a = 2;

    @Deprecated
    public static final int b = 3;

    @Deprecated
    public static final int c = 4;

    @Deprecated
    public static final int d = 5;

    @Deprecated
    public static final int e = 6;

    @Deprecated
    public static final int f = Integer.MAX_VALUE;
    public static final Pattern g = Pattern.compile("\\$\\d+$");
    public static final ThreadLocal<String> h = new ThreadLocal<>();
    public static final c59.b i;
    public static g69 j;

    public class a implements c59.b {
        @Override // c59.b
        public void log(int i, String str, String str2) {
            Log.println(i, str, str2);
        }
    }

    public class b implements c59.b {
        public final /* synthetic */ d a;

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // c59.b
        public void log(int i, String str, String str2) {
            this.a.log(i, str, str2);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public interface d {
        void log(int i, String str, String str2);
    }

    static {
        a aVar = new a();
        i = aVar;
        j = new g69(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, false, true, aVar);
    }

    private zwd() {
    }

    private static String createTag() {
        ThreadLocal<String> threadLocal = h;
        String str = threadLocal.get();
        if (str != null) {
            threadLocal.remove();
            return str;
        }
        List listAsList = Arrays.asList(zwd.class.getName(), h69.class.getName(), i69.class.getName());
        Throwable th = new Throwable();
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i2 = 0;
        while (i2 < stackTrace.length && listAsList.contains(stackTrace[i2].getClassName())) {
            i2++;
        }
        if (stackTrace.length <= i2) {
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?", th);
        }
        String className = stackTrace[i2].getClassName();
        Matcher matcher = g.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll("");
        }
        String strReplace = className.replace("Impl", "").replace("RxBle", "");
        int iIndexOf = strReplace.indexOf(36);
        return "RxBle#" + (iIndexOf <= 0 ? strReplace.substring(strReplace.lastIndexOf(46) + 1) : strReplace.substring(strReplace.lastIndexOf(46) + 1, iIndexOf));
    }

    public static void d(String str, Object... objArr) {
        throwShade(3, null, str, objArr);
    }

    public static void e(String str, Object... objArr) {
        throwShade(6, null, str, objArr);
    }

    private static String formatString(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }

    public static int getMacAddressLogSetting() {
        return j.b;
    }

    public static boolean getShouldLogAttributeValues() {
        return j.d;
    }

    public static boolean getShouldLogScannedPeripherals() {
        return j.e;
    }

    public static int getUuidLogSetting() {
        return j.c;
    }

    public static void i(String str, Object... objArr) {
        throwShade(4, null, str, objArr);
    }

    public static boolean isAtLeast(int i2) {
        return j.a <= i2;
    }

    private static void println(int i2, String str, String str2) {
        if (str2.length() < 4000) {
            j.f.log(i2, str, str2);
            return;
        }
        for (String str3 : str2.split("\n")) {
            j.f.log(i2, str, str3);
        }
    }

    @Deprecated
    public static void setLogLevel(int i2) {
        updateLogOptions(new c59.a().setLogLevel(Integer.valueOf(i2)).build());
    }

    @Deprecated
    public static void setLogger(@l1b d dVar) {
        updateLogOptions(new c59.a().setLogger(dVar == null ? i : new b(dVar)).build());
    }

    private static void throwShade(int i2, Throwable th, String str, Object... objArr) {
        if (i2 < j.a) {
            return;
        }
        String string = formatString(str, objArr);
        if (string == null || string.length() == 0) {
            if (th == null) {
                return;
            } else {
                string = Log.getStackTraceString(th);
            }
        } else if (th != null) {
            string = string + "\n" + Log.getStackTraceString(th);
        }
        println(i2, createTag(), string);
    }

    public static void updateLogOptions(c59 c59Var) {
        g69 g69Var = j;
        g69 g69VarMerge = g69Var.merge(c59Var);
        d("Received new options (%s) and merged with old setup: %s. New setup: %s", c59Var, g69Var, g69VarMerge);
        j = g69VarMerge;
    }

    public static void v(String str, Object... objArr) {
        throwShade(2, null, str, objArr);
    }

    public static void w(String str, Object... objArr) {
        throwShade(5, null, str, objArr);
    }

    public static void d(Throwable th, String str, Object... objArr) {
        throwShade(3, th, str, objArr);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        throwShade(6, th, str, objArr);
    }

    public static void i(Throwable th, String str, Object... objArr) {
        throwShade(4, th, str, objArr);
    }

    public static void v(Throwable th, String str, Object... objArr) {
        throwShade(2, th, str, objArr);
    }

    public static void w(Throwable th, String str, Object... objArr) {
        throwShade(5, th, str, objArr);
    }
}
