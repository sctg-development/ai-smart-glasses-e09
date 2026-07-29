package defpackage;

import androidx.lifecycle.j;

/* JADX INFO: loaded from: classes3.dex */
public final class fs8 {
    @dza
    @rk2
    public static final bff<j.b> currentStateAsState(@dza j jVar, @k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceableGroup(-1892357376);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1892357376, i, -1, "androidx.lifecycle.compose.currentStateAsState (LifecycleExt.kt:31)");
        }
        bff<j.b> bffVarCollectAsState = j7f.collectAsState(jVar.getCurrentStateFlow(), null, jm2Var, 0, 1);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return bffVarCollectAsState;
    }
}
