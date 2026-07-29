package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public final class bob {
    public static final <E> void callUndeliveredElement(@dza gm6<? super E, u1h> gm6Var, E e, @dza y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        o0h o0hVarCallUndeliveredElementCatchingException = callUndeliveredElementCatchingException(gm6Var, e, null);
        if (o0hVarCallUndeliveredElementCatchingException != null) {
            k13.handleCoroutineException(y03Var, o0hVarCallUndeliveredElementCatchingException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public static final <E> o0h callUndeliveredElementCatchingException(@dza gm6<? super E, u1h> gm6Var, E e, @k1b o0h o0hVar) throws IllegalAccessException, InvocationTargetException {
        try {
            gm6Var.invoke(e);
        } catch (Throwable th) {
            if (o0hVar == null || o0hVar.getCause() == th) {
                return new o0h("Exception in undelivered element handler for " + e, th);
            }
            rz4.addSuppressed(o0hVar, th);
        }
        return o0hVar;
    }

    public static /* synthetic */ o0h callUndeliveredElementCatchingException$default(gm6 gm6Var, Object obj, o0h o0hVar, int i, Object obj2) {
        if ((i & 2) != 0) {
            o0hVar = null;
        }
        return callUndeliveredElementCatchingException(gm6Var, obj, o0hVar);
    }
}
