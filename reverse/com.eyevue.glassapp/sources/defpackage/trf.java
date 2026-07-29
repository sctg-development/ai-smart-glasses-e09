package defpackage;

import android.graphics.Canvas;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class trf {

    @dza
    public static final trf a = new trf();

    @k1b
    public static Method b;
    public static boolean c;

    private trf() {
    }

    @nrf({"BanUncheckedReflection"})
    private final Canvas lockCanvasFallback(Surface surface) throws IllegalAccessException, InvocationTargetException {
        Method methodResolveLockHardwareCanvasMethod = resolveLockHardwareCanvasMethod();
        if (methodResolveLockHardwareCanvasMethod == null) {
            return surface.lockCanvas(null);
        }
        Object objInvoke = methodResolveLockHardwareCanvasMethod.invoke(surface, null);
        t08.checkNotNull(objInvoke, "null cannot be cast to non-null type android.graphics.Canvas");
        return (Canvas) objInvoke;
    }

    @nrf({"BanUncheckedReflection"})
    private final Method resolveLockHardwareCanvasMethod() {
        Method method;
        synchronized (this) {
            method = null;
            try {
                Method method2 = b;
                if (c) {
                    method = method2;
                } else {
                    c = true;
                    Method declaredMethod = Surface.class.getDeclaredMethod("lockHardwareCanvas", null);
                    declaredMethod.setAccessible(true);
                    b = declaredMethod;
                    method = declaredMethod;
                }
            } catch (Throwable unused) {
                b = null;
            }
        }
        return method;
    }

    public final boolean isLockHardwareCanvasAvailable() {
        return true;
    }

    @smd(22)
    @dza
    public final Canvas lockCanvas(@dza Surface surface) {
        return urf.a.lockHardwareCanvas(surface);
    }
}
