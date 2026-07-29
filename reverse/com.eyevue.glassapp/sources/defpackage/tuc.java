package defpackage;

import android.os.Process;
import android.os.UserHandle;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class tuc {

    public static class a {
        public static final Object a = new Object();
        public static Method b;
        public static boolean c;

        private a() {
        }

        @nrf({"DiscouragedPrivateApi"})
        public static boolean a(int i) {
            try {
                synchronized (a) {
                    try {
                        if (!c) {
                            c = true;
                            b = UserHandle.class.getDeclaredMethod("isApp", Integer.TYPE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Method method = b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i));
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        public static boolean a(int i) {
            return Process.isApplicationUid(i);
        }
    }

    private tuc() {
    }

    public static boolean isApplicationUid(int i) {
        return b.a(i);
    }
}
