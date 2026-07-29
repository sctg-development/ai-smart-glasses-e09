package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public abstract class wo0 implements uy2<Object>, u13, Serializable {

    @k1b
    private final uy2<Object> completion;

    public wo0(@k1b uy2<Object> uy2Var) {
        this.completion = uy2Var;
    }

    @dza
    public uy2<u1h> create(@dza uy2<?> uy2Var) {
        t08.checkNotNullParameter(uy2Var, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<Object> uy2Var = this.completion;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @k1b
    public final uy2<Object> getCompletion() {
        return this.completion;
    }

    @Override // defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return ti3.getStackTraceElement(this);
    }

    @k1b
    public abstract Object invokeSuspend(@dza Object obj);

    public void releaseIntercepted() {
    }

    @Override // defpackage.uy2
    public final void resumeWith(@dza Object obj) {
        uy2<Object> uy2Var = this;
        while (true) {
            zi3.probeCoroutineResumed(uy2Var);
            wo0 wo0Var = (wo0) uy2Var;
            uy2<Object> uy2Var2 = wo0Var.completion;
            t08.checkNotNull(uy2Var2);
            try {
                Object objInvokeSuspend = wo0Var.invokeSuspend(obj);
                if (objInvokeSuspend == w08.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                lpd.a aVar = lpd.b;
                obj = lpd.m3125constructorimpl(objInvokeSuspend);
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                obj = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            wo0Var.releaseIntercepted();
            if (!(uy2Var2 instanceof wo0)) {
                uy2Var2.resumeWith(obj);
                return;
            }
            uy2Var = uy2Var2;
        }
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    @dza
    public uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
        t08.checkNotNullParameter(uy2Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
