package okhttp3.internal.platform.android;

import defpackage.dza;
import defpackage.itg;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public final class CloseGuard {

    @dza
    public static final Companion Companion = new Companion(null);

    @k1b
    private final Method getMethod;

    @k1b
    private final Method openMethod;

    @k1b
    private final Method warnIfOpenMethod;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final CloseGuard get() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod(itg.C0, String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new CloseGuard(method3, method2, method);
        }

        private Companion() {
        }
    }

    public CloseGuard(@k1b Method method, @k1b Method method2, @k1b Method method3) {
        this.getMethod = method;
        this.openMethod = method2;
        this.warnIfOpenMethod = method3;
    }

    @k1b
    public final Object createAndOpen(@dza String str) {
        t08.checkNotNullParameter(str, "closer");
        Method method = this.getMethod;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = this.openMethod;
                t08.checkNotNull(method2);
                method2.invoke(objInvoke, str);
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean warnIfOpen(@k1b Object obj) {
        if (obj != null) {
            try {
                Method method = this.warnIfOpenMethod;
                t08.checkNotNull(method);
                method.invoke(obj, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
