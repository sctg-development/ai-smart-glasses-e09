package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class zd8 extends hg5 {
    public final List<fb4> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public zd8(yg5 yg5Var, fah fahVar) {
        hg5.b bVar = hg5.b.NOT_IN;
        super(yg5Var, bVar, fahVar);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.addAll(yd8.b(bVar, fahVar));
    }

    @Override // defpackage.hg5, defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        return !this.d.contains(sa4Var.getKey());
    }
}
