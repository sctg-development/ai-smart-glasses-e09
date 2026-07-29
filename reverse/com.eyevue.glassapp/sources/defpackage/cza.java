package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class cza extends hg5 {
    public cza(yg5 yg5Var, fah fahVar) {
        super(yg5Var, hg5.b.NOT_IN, fahVar);
        n80.hardAssert(wah.isArray(fahVar), "NotInFilter expects an ArrayValue", new Object[0]);
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        fah field;
        return (wah.contains(getValue().getArrayValue(), wah.c) || (field = sa4Var.getField(getField())) == null || field.hasNullValue() || wah.contains(getValue().getArrayValue(), field)) ? false : true;
    }
}
