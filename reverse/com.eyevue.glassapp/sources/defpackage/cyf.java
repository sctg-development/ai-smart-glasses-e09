package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class cyf {
    public final String a;
    public final SortedSet<hg5> b;
    public final List<hg5> c;
    public final List<rqb> d;

    public cyf(lxf lxfVar) {
        this.a = lxfVar.getCollectionGroup() != null ? lxfVar.getCollectionGroup() : lxfVar.getPath().getLastSegment();
        this.d = lxfVar.getOrderBy();
        this.b = new TreeSet(new Comparator() { // from class: byf
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return cyf.lambda$new$0((hg5) obj, (hg5) obj2);
            }
        });
        this.c = new ArrayList();
        Iterator<tj5> it = lxfVar.getFilters().iterator();
        while (it.hasNext()) {
            hg5 hg5Var = (hg5) it.next();
            if (hg5Var.isInequality()) {
                this.b.add(hg5Var);
            } else {
                this.c.add(hg5Var);
            }
        }
    }

    private boolean hasMatchingEqualityFilter(kg5.c cVar) {
        Iterator<hg5> it = this.c.iterator();
        while (it.hasNext()) {
            if (matchesFilter(it.next(), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(hg5 hg5Var, hg5 hg5Var2) {
        return hg5Var.getField().compareTo(hg5Var2.getField());
    }

    private boolean matchesFilter(@l1b hg5 hg5Var, kg5.c cVar) {
        if (hg5Var == null || !hg5Var.getField().equals(cVar.getFieldPath())) {
            return false;
        }
        return cVar.getKind().equals(kg5.c.a.CONTAINS) == (hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS) || hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS_ANY));
    }

    private boolean matchesOrderBy(rqb rqbVar, kg5.c cVar) {
        if (rqbVar.getField().equals(cVar.getFieldPath())) {
            return (cVar.getKind().equals(kg5.c.a.ASCENDING) && rqbVar.getDirection().equals(rqb.a.ASCENDING)) || (cVar.getKind().equals(kg5.c.a.DESCENDING) && rqbVar.getDirection().equals(rqb.a.DESCENDING));
        }
        return false;
    }

    @l1b
    public kg5 buildTargetIndex() {
        if (hasMultipleInequality()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (hg5 hg5Var : this.c) {
            if (!hg5Var.getField().isKeyField()) {
                if (hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS) || hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS_ANY)) {
                    arrayList.add(kg5.c.create(hg5Var.getField(), kg5.c.a.CONTAINS));
                } else if (!hashSet.contains(hg5Var.getField())) {
                    hashSet.add(hg5Var.getField());
                    arrayList.add(kg5.c.create(hg5Var.getField(), kg5.c.a.ASCENDING));
                }
            }
        }
        for (rqb rqbVar : this.d) {
            if (!rqbVar.getField().isKeyField() && !hashSet.contains(rqbVar.getField())) {
                hashSet.add(rqbVar.getField());
                arrayList.add(kg5.c.create(rqbVar.getField(), rqbVar.getDirection() == rqb.a.ASCENDING ? kg5.c.a.ASCENDING : kg5.c.a.DESCENDING));
            }
        }
        return kg5.create(-1, this.a, arrayList, kg5.d);
    }

    public boolean hasMultipleInequality() {
        return this.b.size() > 1;
    }

    public boolean servedByIndex(kg5 kg5Var) {
        n80.hardAssert(kg5Var.getCollectionGroup().equals(this.a), "Collection IDs do not match", new Object[0]);
        if (hasMultipleInequality()) {
            return false;
        }
        kg5.c arraySegment = kg5Var.getArraySegment();
        if (arraySegment != null && !hasMatchingEqualityFilter(arraySegment)) {
            return false;
        }
        Iterator<rqb> it = this.d.iterator();
        List<kg5.c> directionalSegments = kg5Var.getDirectionalSegments();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (i < directionalSegments.size() && hasMatchingEqualityFilter(directionalSegments.get(i))) {
            hashSet.add(directionalSegments.get(i).getFieldPath().canonicalString());
            i++;
        }
        if (i == directionalSegments.size()) {
            return true;
        }
        if (this.b.size() > 0) {
            hg5 hg5VarFirst = this.b.first();
            if (!hashSet.contains(hg5VarFirst.getField().canonicalString())) {
                kg5.c cVar = directionalSegments.get(i);
                if (!matchesFilter(hg5VarFirst, cVar) || !matchesOrderBy(it.next(), cVar)) {
                    return false;
                }
            }
            i++;
        }
        while (i < directionalSegments.size()) {
            kg5.c cVar2 = directionalSegments.get(i);
            if (!it.hasNext() || !matchesOrderBy(it.next(), cVar2)) {
                return false;
            }
            i++;
        }
        return true;
    }
}
