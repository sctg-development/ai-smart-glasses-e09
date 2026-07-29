package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class h9f extends hld {
    public final hld a;
    public final Comparator<j04> b;

    public h9f(hld hldVar, Comparator<j04> comparator) {
        this.a = hldVar;
        this.b = comparator;
    }

    @Override // defpackage.hld
    public ivd getRunner() {
        ivd runner = this.a.getRunner();
        new e9f(this.b).apply(runner);
        return runner;
    }
}
