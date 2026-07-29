package defpackage;

import android.util.Log;
import com.google.firebase.firestore.BuildConfig;

/* JADX INFO: loaded from: classes5.dex */
public class x59 {
    public static b a = b.WARN;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        DEBUG,
        WARN,
        NONE
    }

    public static void debug(String str, String str2, Object... objArr) {
        doLog(b.DEBUG, str, str2, objArr);
    }

    private static void doLog(b bVar, String str, String str2, Object... objArr) {
        if (bVar.ordinal() >= a.ordinal()) {
            String str3 = String.format("(%s) [%s]: ", BuildConfig.VERSION_NAME, str) + String.format(str2, objArr);
            int i = a.a[bVar.ordinal()];
            if (i == 1) {
                Log.i("Firestore", str3);
            } else if (i == 2) {
                Log.w("Firestore", str3);
            } else if (i == 3) {
                throw new IllegalStateException("Trying to log something on level NONE");
            }
        }
    }

    public static boolean isDebugEnabled() {
        return a.ordinal() >= b.DEBUG.ordinal();
    }

    public static void setLogLevel(b bVar) {
        a = bVar;
    }

    public static void warn(String str, String str2, Object... objArr) {
        doLog(b.WARN, str, str2, objArr);
    }
}
