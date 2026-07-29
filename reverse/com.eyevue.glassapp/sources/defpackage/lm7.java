package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class lm7 extends hg5 {
    public lm7(yg5 yg5Var, fah fahVar) {
        super(yg5Var, hg5.b.IN, fahVar);
        n80.hardAssert(wah.isArray(fahVar), "InFilter expects an ArrayValue", new Object[0]);
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        fah field = sa4Var.getField(getField());
        return field != null && wah.contains(getValue().getArrayValue(), field);
    }
}
