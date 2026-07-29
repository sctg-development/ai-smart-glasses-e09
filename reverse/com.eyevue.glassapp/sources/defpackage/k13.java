package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public final class k13 {

    public static final class a extends x0 implements h13 {
        public final /* synthetic */ wm6<y03, Throwable, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super y03, ? super Throwable, u1h> wm6Var, h13.b bVar) {
            super(bVar);
            this.b = wm6Var;
        }

        @Override // defpackage.h13
        public void handleException(y03 y03Var, Throwable th) {
            this.b.invoke(y03Var, th);
        }
    }

    @dza
    public static final h13 CoroutineExceptionHandler(@dza wm6<? super y03, ? super Throwable, u1h> wm6Var) {
        return new a(wm6Var, h13.t);
    }

    @sx7
    public static final void handleCoroutineException(@dza y03 y03Var, @dza Throwable th) {
        try {
            h13 h13Var = (h13) y03Var.get(h13.t);
            if (h13Var != null) {
                h13Var.handleException(y03Var, th);
            } else {
                j13.handleUncaughtCoroutineException(y03Var, th);
            }
        } catch (Throwable th2) {
            j13.handleUncaughtCoroutineException(y03Var, handlerException(th, th2));
        }
    }

    @dza
    public static final Throwable handlerException(@dza Throwable th, @dza Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        rz4.addSuppressed(runtimeException, th);
        return runtimeException;
    }
}
