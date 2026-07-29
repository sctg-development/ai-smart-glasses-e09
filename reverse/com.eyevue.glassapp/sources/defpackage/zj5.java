package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zj5 extends hld {
    public final hld a;
    public final sj5 b;

    public zj5(hld hldVar, sj5 sj5Var) {
        this.a = hldVar;
        this.b = sj5Var;
    }

    @Override // defpackage.hld
    public ivd getRunner() {
        try {
            ivd runner = this.a.getRunner();
            this.b.apply(runner);
            return runner;
        } catch (gxa unused) {
            return new bx4(sj5.class, new Exception(String.format("No tests found matching %s from %s", this.b.describe(), this.a.toString())));
        }
    }
}
