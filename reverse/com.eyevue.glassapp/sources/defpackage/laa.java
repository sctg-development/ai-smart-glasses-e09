package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class laa implements kdd {
    public odd a;
    public final taa b;
    public Set<fb4> c;

    public laa(taa taaVar) {
        this.b = taaVar;
    }

    private boolean isReferenced(fb4 fb4Var) {
        if (this.b.h().containsKey(fb4Var) || mutationQueuesContainKey(fb4Var)) {
            return true;
        }
        odd oddVar = this.a;
        return oddVar != null && oddVar.containsKey(fb4Var);
    }

    private boolean mutationQueuesContainKey(fb4 fb4Var) {
        Iterator<raa> it = this.b.l().iterator();
        while (it.hasNext()) {
            if (it.next().a(fb4Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kdd
    public void addReference(fb4 fb4Var) {
        this.c.remove(fb4Var);
    }

    @Override // defpackage.kdd
    public long getCurrentSequenceNumber() {
        return -1L;
    }

    @Override // defpackage.kdd
    public void onTransactionCommitted() {
        uaa uaaVarG = this.b.g();
        ArrayList arrayList = new ArrayList();
        for (fb4 fb4Var : this.c) {
            if (!isReferenced(fb4Var)) {
                arrayList.add(fb4Var);
            }
        }
        uaaVarG.removeAll(arrayList);
        this.c = null;
    }

    @Override // defpackage.kdd
    public void onTransactionStarted() {
        this.c = new HashSet();
    }

    @Override // defpackage.kdd
    public void removeMutationReference(fb4 fb4Var) {
        this.c.add(fb4Var);
    }

    @Override // defpackage.kdd
    public void removeReference(fb4 fb4Var) {
        this.c.add(fb4Var);
    }

    @Override // defpackage.kdd
    public void removeTarget(wxf wxfVar) {
        waa waaVarH = this.b.h();
        Iterator<fb4> it = waaVarH.getMatchingKeysForTargetId(wxfVar.getTargetId()).iterator();
        while (it.hasNext()) {
            this.c.add(it.next());
        }
        waaVarH.removeTargetData(wxfVar);
    }

    @Override // defpackage.kdd
    public void setInMemoryPins(odd oddVar) {
        this.a = oddVar;
    }

    @Override // defpackage.kdd
    public void updateLimboDocument(fb4 fb4Var) {
        if (isReferenced(fb4Var)) {
            this.c.remove(fb4Var);
        } else {
            this.c.add(fb4Var);
        }
    }
}
