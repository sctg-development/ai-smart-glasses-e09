package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bc4 implements Iterable<sa4> {
    public final tl7<fb4, sa4> a;
    public final cm7<sa4> b;

    private bc4(tl7<fb4, sa4> tl7Var, cm7<sa4> cm7Var) {
        this.a = tl7Var;
        this.b = cm7Var;
    }

    public static bc4 emptySet(final Comparator<sa4> comparator) {
        return new bc4(xa4.emptyDocumentMap(), new cm7(Collections.emptyList(), new Comparator() { // from class: ac4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return bc4.lambda$emptySet$0(comparator, (sa4) obj, (sa4) obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$emptySet$0(Comparator comparator, sa4 sa4Var, sa4 sa4Var2) {
        int iCompare = comparator.compare(sa4Var, sa4Var2);
        return iCompare == 0 ? sa4.a.compare(sa4Var, sa4Var2) : iCompare;
    }

    public bc4 add(sa4 sa4Var) {
        bc4 bc4VarRemove = remove(sa4Var.getKey());
        return new bc4(bc4VarRemove.a.insert(sa4Var.getKey(), sa4Var), bc4VarRemove.b.insert(sa4Var));
    }

    public boolean contains(fb4 fb4Var) {
        return this.a.containsKey(fb4Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bc4.class != obj.getClass()) {
            return false;
        }
        bc4 bc4Var = (bc4) obj;
        if (size() != bc4Var.size()) {
            return false;
        }
        Iterator<sa4> it = iterator();
        Iterator<sa4> it2 = bc4Var.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @l1b
    public sa4 getDocument(fb4 fb4Var) {
        return this.a.get(fb4Var);
    }

    @l1b
    public sa4 getFirstDocument() {
        return this.b.getMinEntry();
    }

    @l1b
    public sa4 getLastDocument() {
        return this.b.getMaxEntry();
    }

    @l1b
    public sa4 getPredecessor(fb4 fb4Var) {
        sa4 sa4Var = this.a.get(fb4Var);
        if (sa4Var != null) {
            return this.b.getPredecessorEntry(sa4Var);
        }
        throw new IllegalArgumentException("Key not contained in DocumentSet: " + fb4Var);
    }

    public int hashCode() {
        int iHashCode = 0;
        for (sa4 sa4Var : this) {
            iHashCode = (((iHashCode * 31) + sa4Var.getKey().hashCode()) * 31) + sa4Var.getData().hashCode();
        }
        return iHashCode;
    }

    public int indexOf(fb4 fb4Var) {
        sa4 sa4Var = this.a.get(fb4Var);
        if (sa4Var == null) {
            return -1;
        }
        return this.b.indexOf(sa4Var);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.lang.Iterable
    @kya
    public Iterator<sa4> iterator() {
        return this.b.iterator();
    }

    public bc4 remove(fb4 fb4Var) {
        sa4 sa4Var = this.a.get(fb4Var);
        return sa4Var == null ? this : new bc4(this.a.remove(fb4Var), this.b.remove(sa4Var));
    }

    public int size() {
        return this.a.size();
    }

    public List<sa4> toList() {
        ArrayList arrayList = new ArrayList(size());
        Iterator<sa4> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        for (sa4 sa4Var : this) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(sa4Var);
        }
        sb.append("]");
        return sb.toString();
    }
}
