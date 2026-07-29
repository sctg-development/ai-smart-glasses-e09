package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class fmd extends hs0 {
    public fmd(a7c a7cVar) {
        super(a7cVar);
    }

    @Override // defpackage.tr1
    public void request() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.d.f) {
            if (v8c.isGranted(this.d.a, str)) {
                this.d.k.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            finish();
            return;
        }
        a7c a7cVar = this.d;
        if (!a7cVar.h || (a7cVar.q == null && a7cVar.r == null)) {
            a7cVar.requestNow(a7cVar.f, this);
            return;
        }
        a7cVar.h = false;
        a7cVar.l.addAll(arrayList);
        a7c a7cVar2 = this.d;
        v65 v65Var = a7cVar2.r;
        if (v65Var != null) {
            v65Var.onExplainReason(getExplainScope(), arrayList, true);
        } else {
            a7cVar2.q.onExplainReason(getExplainScope(), arrayList);
        }
    }

    @Override // defpackage.tr1
    public void requestAgain(List<String> list) {
        HashSet hashSet = new HashSet(this.d.k);
        hashSet.addAll(list);
        this.d.requestNow(hashSet, this);
    }
}
