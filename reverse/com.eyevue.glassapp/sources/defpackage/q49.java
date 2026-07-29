package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class q49 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = Integer.MAX_VALUE;

    @k07("lock")
    public static int g = 0;

    @k07("lock")
    public static boolean h = true;
    public static final Object f = new Object();

    @k07("lock")
    public static b i = b.a;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public interface b {
        public static final b a = new a();

        public class a implements b {
            @Override // q49.b
            public void d(String str, String str2, @l1b Throwable th) {
                q49.appendThrowableString(str2, th);
            }

            @Override // q49.b
            public void e(String str, String str2, @l1b Throwable th) {
                Log.e(str, q49.appendThrowableString(str2, th));
            }

            @Override // q49.b
            public void i(String str, String str2, @l1b Throwable th) {
                Log.i(str, q49.appendThrowableString(str2, th));
            }

            @Override // q49.b
            public void w(String str, String str2, @l1b Throwable th) {
                Log.w(str, q49.appendThrowableString(str2, th));
            }
        }

        void d(String str, String str2, @l1b Throwable th);

        void e(String str, String str2, @l1b Throwable th);

        void i(String str, String str2, @l1b Throwable th);

        void w(String str, String str2, @l1b Throwable th);
    }

    private q49() {
    }

    @r1d
    public static String appendThrowableString(String str, @l1b Throwable th) {
        String throwableString = getThrowableString(th);
        if (TextUtils.isEmpty(throwableString)) {
            return str;
        }
        return str + "\n  " + throwableString.replace("\n", "\n  ") + '\n';
    }

    @r1d
    public static void d(@x3f(max = 23) String str, String str2) {
        synchronized (f) {
            try {
                if (g == 0) {
                    i.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @r1d
    public static void e(@x3f(max = 23) String str, String str2) {
        synchronized (f) {
            try {
                if (g <= 3) {
                    i.e(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @r1d
    public static int getLogLevel() {
        int i2;
        synchronized (f) {
            i2 = g;
        }
        return i2;
    }

    @r1d
    @l1b
    public static String getThrowableString(@l1b Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f) {
            try {
                if (isCausedByUnknownHostException(th)) {
                    return "UnknownHostException (no network)";
                }
                if (h) {
                    return Log.getStackTraceString(th).trim().replace("\t", x88.a);
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @r1d
    public static void i(@x3f(max = 23) String str, String str2) {
        synchronized (f) {
            try {
                if (g <= 1) {
                    i.i(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @r1d
    private static boolean isCausedByUnknownHostException(@l1b Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void setLogLevel(int i2) {
        synchronized (f) {
            g = i2;
        }
    }

    public static void setLogStackTraces(boolean z) {
        synchronized (f) {
            h = z;
        }
    }

    public static void setLogger(b bVar) {
        synchronized (f) {
            i = bVar;
        }
    }

    @r1d
    public static void w(@x3f(max = 23) String str, String str2) {
        synchronized (f) {
            try {
                if (g <= 2) {
                    i.w(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @r1d
    public static void d(@x3f(max = 23) String str, String str2, @l1b Throwable th) {
        synchronized (f) {
            try {
                if (g == 0) {
                    i.d(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @r1d
    public static void e(@x3f(max = 23) String str, String str2, @l1b Throwable th) {
        synchronized (f) {
            try {
                if (g <= 3) {
                    i.e(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @r1d
    public static void i(@x3f(max = 23) String str, String str2, @l1b Throwable th) {
        synchronized (f) {
            try {
                if (g <= 1) {
                    i.i(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @r1d
    public static void w(@x3f(max = 23) String str, String str2, @l1b Throwable th) {
        synchronized (f) {
            try {
                if (g <= 2) {
                    i.w(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
