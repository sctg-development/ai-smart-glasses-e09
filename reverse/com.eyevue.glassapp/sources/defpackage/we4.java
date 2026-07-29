package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class we4 implements ye4, px8.b, sx8 {
    public final px8 a;

    public static class a implements ux8.b<px8.c> {
        @Override // ux8.b
        public px8.c create(int i) {
            return new px8.c(i);
        }
    }

    public we4(px8 px8Var) {
        this.a = px8Var;
        px8Var.setCallback(this);
    }

    @Override // defpackage.ye4
    public void connectTrialEnd(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
    }

    @Override // defpackage.ye4
    public void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map) {
    }

    @Override // defpackage.ye4
    public final void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
        this.a.infoReady(rf4Var, kb1Var, false);
    }

    @Override // defpackage.ye4
    public final void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        this.a.infoReady(rf4Var, kb1Var, true);
    }

    @Override // defpackage.ye4
    public void fetchEnd(@kya rf4 rf4Var, int i, long j) {
        this.a.fetchEnd(rf4Var, i);
    }

    @Override // defpackage.ye4
    public final void fetchProgress(@kya rf4 rf4Var, int i, long j) {
        this.a.fetchProgress(rf4Var, i, j);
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

    public void setAssistExtend(@kya px8.a aVar) {
        this.a.setAssistExtend(aVar);
    }

    @Override // defpackage.ye4
    public final void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
        this.a.taskEnd(rf4Var, pt4Var, exc);
    }

    public we4() {
        this(new px8(new a()));
    }
}
