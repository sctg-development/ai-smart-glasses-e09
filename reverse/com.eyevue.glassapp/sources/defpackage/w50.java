package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class w50 extends hg5 {
    public w50(yg5 yg5Var, fah fahVar) {
        super(yg5Var, hg5.b.ARRAY_CONTAINS_ANY, fahVar);
        n80.hardAssert(wah.isArray(fahVar), "ArrayContainsAnyFilter expects an ArrayValue", new Object[0]);
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        fah field = sa4Var.getField(getField());
        if (!wah.isArray(field)) {
            return false;
        }
        Iterator<fah> it = field.getArrayValue().getValuesList().iterator();
        while (it.hasNext()) {
            if (wah.contains(getValue().getArrayValue(), it.next())) {
                return true;
            }
        }
        return false;
    }
}
