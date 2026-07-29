package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ze4 implements ye4 {

    @kya
    public final ye4[] a;

    public static class a {
        public List<ye4> a = new ArrayList();

        public a append(@l1b ye4 ye4Var) {
            if (ye4Var != null && !this.a.contains(ye4Var)) {
                this.a.add(ye4Var);
            }
            return this;
        }

        public ze4 build() {
            List<ye4> list = this.a;
            return new ze4((ye4[]) list.toArray(new ye4[list.size()]));
        }

        public boolean remove(ye4 ye4Var) {
            return this.a.remove(ye4Var);
        }
    }

    public ze4(@kya ye4[] ye4VarArr) {
        this.a = ye4VarArr;
    }

    @Override // defpackage.ye4
    public void connectEnd(@kya rf4 rf4Var, int i, int i2, @kya Map<String, List<String>> map) {
        for (ye4 ye4Var : this.a) {
            ye4Var.connectEnd(rf4Var, i, i2, map);
        }
    }

    @Override // defpackage.ye4
    public void connectStart(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
        for (ye4 ye4Var : this.a) {
            ye4Var.connectStart(rf4Var, i, map);
        }
    }

    @Override // defpackage.ye4
    public void connectTrialEnd(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
        for (ye4 ye4Var : this.a) {
            ye4Var.connectTrialEnd(rf4Var, i, map);
        }
    }

    @Override // defpackage.ye4
    public void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map) {
        for (ye4 ye4Var : this.a) {
            ye4Var.connectTrialStart(rf4Var, map);
        }
    }

    public boolean contain(ye4 ye4Var) {
        for (ye4 ye4Var2 : this.a) {
            if (ye4Var2 == ye4Var) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ye4
    public void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
        for (ye4 ye4Var : this.a) {
            ye4Var.downloadFromBeginning(rf4Var, kb1Var, spdVar);
        }
    }

    @Override // defpackage.ye4
    public void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        for (ye4 ye4Var : this.a) {
            ye4Var.downloadFromBreakpoint(rf4Var, kb1Var);
        }
    }

    @Override // defpackage.ye4
    public void fetchEnd(@kya rf4 rf4Var, int i, long j) {
        for (ye4 ye4Var : this.a) {
            ye4Var.fetchEnd(rf4Var, i, j);
        }
    }

    @Override // defpackage.ye4
    public void fetchProgress(@kya rf4 rf4Var, int i, long j) {
        for (ye4 ye4Var : this.a) {
            ye4Var.fetchProgress(rf4Var, i, j);
        }
    }

    @Override // defpackage.ye4
    public void fetchStart(@kya rf4 rf4Var, int i, long j) {
        for (ye4 ye4Var : this.a) {
            ye4Var.fetchStart(rf4Var, i, j);
        }
    }

    public int indexOf(ye4 ye4Var) {
        int i = 0;
        while (true) {
            ye4[] ye4VarArr = this.a;
            if (i >= ye4VarArr.length) {
                return -1;
            }
            if (ye4VarArr[i] == ye4Var) {
                return i;
            }
            i++;
        }
    }

    @Override // defpackage.ye4
    public void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
        for (ye4 ye4Var : this.a) {
            ye4Var.taskEnd(rf4Var, pt4Var, exc);
        }
    }

    @Override // defpackage.ye4
    public void taskStart(@kya rf4 rf4Var) {
        for (ye4 ye4Var : this.a) {
            ye4Var.taskStart(rf4Var);
        }
    }
}
