package defpackage;

import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class odd {
    public cm7<xb4> a = new cm7<>(Collections.emptyList(), xb4.c);
    public cm7<xb4> b = new cm7<>(Collections.emptyList(), xb4.d);

    public void addReference(fb4 fb4Var, int i) {
        xb4 xb4Var = new xb4(fb4Var, i);
        this.a = this.a.insert(xb4Var);
        this.b = this.b.insert(xb4Var);
    }

    public void addReferences(cm7<fb4> cm7Var, int i) {
        Iterator<fb4> it = cm7Var.iterator();
        while (it.hasNext()) {
            addReference(it.next(), i);
        }
    }

    public boolean containsKey(fb4 fb4Var) {
        Iterator<xb4> itIteratorFrom = this.a.iteratorFrom(new xb4(fb4Var, 0));
        if (itIteratorFrom.hasNext()) {
            return itIteratorFrom.next().d().equals(fb4Var);
        }
        return false;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public cm7<fb4> referencesForId(int i) {
        Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(new xb4(fb4.empty(), i));
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        while (itIteratorFrom.hasNext()) {
            xb4 next = itIteratorFrom.next();
            if (next.c() != i) {
                break;
            }
            cm7VarEmptyKeySet = cm7VarEmptyKeySet.insert(next.d());
        }
        return cm7VarEmptyKeySet;
    }

    public void removeAllReferences() {
        Iterator<xb4> it = this.a.iterator();
        while (it.hasNext()) {
            removeReference(it.next());
        }
    }

    public void removeReference(fb4 fb4Var, int i) {
        removeReference(new xb4(fb4Var, i));
    }

    public void removeReferences(cm7<fb4> cm7Var, int i) {
        Iterator<fb4> it = cm7Var.iterator();
        while (it.hasNext()) {
            removeReference(it.next(), i);
        }
    }

    public cm7<fb4> removeReferencesForId(int i) {
        Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(new xb4(fb4.empty(), i));
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        while (itIteratorFrom.hasNext()) {
            xb4 next = itIteratorFrom.next();
            if (next.c() != i) {
                break;
            }
            cm7VarEmptyKeySet = cm7VarEmptyKeySet.insert(next.d());
            removeReference(next);
        }
        return cm7VarEmptyKeySet;
    }

    private void removeReference(xb4 xb4Var) {
        this.a = this.a.remove(xb4Var);
        this.b = this.b.remove(xb4Var);
    }
}
