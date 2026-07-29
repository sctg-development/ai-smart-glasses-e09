package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class yd8 extends hg5 {
    public final List<fb4> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public yd8(yg5 yg5Var, fah fahVar) {
        hg5.b bVar = hg5.b.IN;
        super(yg5Var, bVar, fahVar);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.addAll(b(bVar, fahVar));
    }

    public static List<fb4> b(hg5.b bVar, fah fahVar) {
        n80.hardAssert(bVar == hg5.b.IN || bVar == hg5.b.NOT_IN, "extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", new Object[0]);
        n80.hardAssert(wah.isArray(fahVar), "KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (fah fahVar2 : fahVar.getArrayValue().getValuesList()) {
            n80.hardAssert(wah.isReferenceValue(fahVar2), "Comparing on key with " + bVar.toString() + ", but an array value was not a ReferenceValue", new Object[0]);
            arrayList.add(fb4.fromName(fahVar2.getReferenceValue()));
        }
        return arrayList;
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        return this.d.contains(sa4Var.getKey());
    }
}
