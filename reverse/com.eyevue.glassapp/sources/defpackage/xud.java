package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class xud extends yff {
    public final yff a;

    public xud(yff yffVar, Iterable<e0g> iterable, j04 j04Var) {
        this.a = applyAll(yffVar, iterable, j04Var);
    }

    private static yff applyAll(yff yffVar, Iterable<e0g> iterable, j04 j04Var) {
        Iterator<e0g> it = iterable.iterator();
        while (it.hasNext()) {
            yffVar = it.next().apply(yffVar, j04Var);
        }
        return yffVar;
    }

    @Override // defpackage.yff
    public void evaluate() throws Throwable {
        this.a.evaluate();
    }
}
