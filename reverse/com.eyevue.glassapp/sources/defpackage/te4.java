package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class te4 implements ye4, ox8.a, sx8 {
    public final ox8 a;

    public te4(ox8 ox8Var) {
        this.a = ox8Var;
        ox8Var.setCallback(this);
    }

    @Override // defpackage.ye4
    public void connectEnd(@kya rf4 rf4Var, int i, int i2, @kya Map<String, List<String>> map) {
        this.a.connectEnd(rf4Var);
    }

    @Override // defpackage.ye4
    public void connectStart(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
    }

    @Override // defpackage.ye4
    public void connectTrialEnd(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
    }

    @Override // defpackage.ye4
    public void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map) {
    }

    @Override // defpackage.ye4
    public void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
        this.a.downloadFromBeginning(rf4Var, kb1Var, spdVar);
    }

    @Override // defpackage.ye4
    public void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        this.a.downloadFromBreakpoint(rf4Var, kb1Var);
    }

    @Override // defpackage.ye4
    public void fetchEnd(@kya rf4 rf4Var, int i, long j) {
    }

    @Override // defpackage.ye4
    public void fetchProgress(@kya rf4 rf4Var, int i, long j) {
        this.a.fetchProgress(rf4Var, j);
    }

    @Override // defpackage.ye4
    public void fetchStart(@kya rf4 rf4Var, int i, long j) {
    }

    @Override // defpackage.sx8
    public boolean isAlwaysRecoverAssistModel() {
        return this.a.isAlwaysRecoverAssistModel();
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.a.setAlwaysRecoverAssistModel(z);
    }

    @Override // defpackage.sx8
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.a.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    @Override // defpackage.ye4
    public final void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
        this.a.taskEnd(rf4Var, pt4Var, exc);
    }

    @Override // defpackage.ye4
    public final void taskStart(@kya rf4 rf4Var) {
        this.a.taskStart(rf4Var);
    }

    public te4() {
        this(new ox8());
    }
}
