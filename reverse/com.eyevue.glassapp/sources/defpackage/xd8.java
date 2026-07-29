package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class xd8 extends hg5 {
    public final fb4 d;

    public xd8(yg5 yg5Var, hg5.b bVar, fah fahVar) {
        super(yg5Var, bVar, fahVar);
        n80.hardAssert(wah.isReferenceValue(fahVar), "KeyFieldFilter expects a ReferenceValue", new Object[0]);
        this.d = fb4.fromName(getValue().getReferenceValue());
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        return a(sa4Var.getKey().compareTo(this.d));
    }
}
