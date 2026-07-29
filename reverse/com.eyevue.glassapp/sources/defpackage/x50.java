package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class x50 extends hg5 {
    public x50(yg5 yg5Var, fah fahVar) {
        super(yg5Var, hg5.b.ARRAY_CONTAINS, fahVar);
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        fah field = sa4Var.getField(getField());
        return wah.isArray(field) && wah.contains(field.getArrayValue(), getValue());
    }
}
