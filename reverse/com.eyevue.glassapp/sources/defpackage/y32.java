package defpackage;

import defpackage.sb2;

/* JADX INFO: loaded from: classes5.dex */
public class y32<T, C extends sb2<? extends ar0, ? extends nc2>> implements vb2<C> {
    public final String a;
    public final qc7<T> b;
    public final ed7<T, C> c;

    public y32(String str, qc7<T> qc7Var, ed7<T, C> ed7Var) {
        if (ed7Var == null) {
            throw new NullPointerException("IHandleResult is null.");
        }
        this.a = str;
        this.b = qc7Var;
        this.c = ed7Var;
    }

    @Override // defpackage.vb2
    public void onCommandResponse(C c) {
        if (c == null) {
            return;
        }
        if (c.getStatus() != 0) {
            onErrCode(q2b.buildError(pw4.p, c.getStatus(), "status = " + cff.printStatusCode(c.getStatus())).setOpCode(c.getId()).setCmdSn(c.getOpCodeSn()));
            return;
        }
        int iHasResult = this.c.hasResult(c);
        if (iHasResult != 0) {
            onErrCode(q2b.buildError(pw4.q, iHasResult, "result = " + iHasResult).setOpCode(c.getId()).setCmdSn(c.getOpCodeSn()));
            return;
        }
        T tHandleResult = this.c.handleResult(c);
        qc7<T> qc7Var = this.b;
        if (qc7Var != null) {
            qc7Var.onSuccess(tHandleResult);
        }
    }

    @Override // defpackage.vb2
    public void onErrCode(ep0 ep0Var) {
        oc2.callbackError(getClass().getSimpleName(), this.a, this.b, ep0Var);
    }
}
