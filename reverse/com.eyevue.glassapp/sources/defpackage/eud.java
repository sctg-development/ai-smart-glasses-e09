package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class eud implements e0g {
    public static final eud b = new eud(Collections.emptyList());
    public List<e0g> a;

    private eud(List<e0g> list) {
        this.a = list;
    }

    public static eud emptyRuleChain() {
        return b;
    }

    public static eud outerRule(e0g e0gVar) {
        return emptyRuleChain().around(e0gVar);
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        Iterator<e0g> it = this.a.iterator();
        while (it.hasNext()) {
            yffVar = it.next().apply(yffVar, j04Var);
        }
        return yffVar;
    }

    public eud around(e0g e0gVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e0gVar);
        arrayList.addAll(this.a);
        return new eud(arrayList);
    }
}
