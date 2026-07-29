package defpackage;

import androidx.compose.foundation.g;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface do7 {
    @qz3(level = uz3.ERROR, message = g.b)
    @dza
    @rk2
    default eo7 rememberUpdatedInstance(@dza ww7 ww7Var, @k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceGroup(1257603829);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1257603829, i, -1, "androidx.compose.foundation.Indication.rememberUpdatedInstance (Indication.kt:75)");
        }
        rwa rwaVar = rwa.a;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceGroup();
        return rwaVar;
    }
}
