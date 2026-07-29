package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class j13 {
    public static final void handleUncaughtCoroutineException(@dza y03 y03Var, @dza Throwable th) {
        Iterator<h13> it = i13.getPlatformExceptionHandlers().iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(y03Var, th);
            } catch (dz4 unused) {
                return;
            } catch (Throwable th2) {
                i13.propagateExceptionFinalResort(k13.handlerException(th, th2));
            }
        }
        try {
            rz4.addSuppressed(th, new v24(y03Var));
        } catch (Throwable unused2) {
        }
        i13.propagateExceptionFinalResort(th);
    }
}
