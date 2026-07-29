package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rj8 extends tm {
    public static final int k = 0;

    public rj8(@dza um umVar) {
        super(umVar, null);
    }

    @Override // defpackage.tm
    public long a(@dza nxa nxaVar, long j) {
        return nxa.m3505toParentPosition8S9VItk$default(nxaVar, j, false, 2, null);
    }

    @Override // defpackage.tm
    @dza
    public Map<pm, Integer> b(@dza nxa nxaVar) {
        return nxaVar.getMeasureResult$ui_release().getAlignmentLines();
    }

    @Override // defpackage.tm
    public int c(@dza nxa nxaVar, @dza pm pmVar) {
        return nxaVar.get(pmVar);
    }
}
