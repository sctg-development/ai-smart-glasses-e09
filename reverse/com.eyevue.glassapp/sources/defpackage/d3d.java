package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public final class d3d {
    public static final rqb l;
    public static final rqb m;
    public final List<rqb> a;
    public List<rqb> b;

    @l1b
    public lxf c;

    @l1b
    public lxf d;
    public final List<tj5> e;
    public final iod f;

    @l1b
    public final String g;
    public final long h;
    public final a i;

    @l1b
    public final na1 j;

    @l1b
    public final na1 k;

    public enum a {
        LIMIT_TO_FIRST,
        LIMIT_TO_LAST
    }

    public static class b implements Comparator<sa4> {
        public final List<rqb> a;

        public b(List<rqb> list) {
            boolean z;
            Iterator<rqb> it = list.iterator();
            loop0: while (true) {
                z = false;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    } else {
                        z = (z || it.next().getField().equals(yg5.b)) ? true : z;
                    }
                }
            }
            if (!z) {
                throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
            }
            this.a = list;
        }

        @Override // java.util.Comparator
        public int compare(sa4 sa4Var, sa4 sa4Var2) {
            Iterator<rqb> it = this.a.iterator();
            while (it.hasNext()) {
                int iA = it.next().a(sa4Var, sa4Var2);
                if (iA != 0) {
                    return iA;
                }
            }
            return 0;
        }
    }

    static {
        rqb.a aVar = rqb.a.ASCENDING;
        yg5 yg5Var = yg5.b;
        l = rqb.getInstance(aVar, yg5Var);
        m = rqb.getInstance(rqb.a.DESCENDING, yg5Var);
    }

    public d3d(iod iodVar, @l1b String str, List<tj5> list, List<rqb> list2, long j, a aVar, @l1b na1 na1Var, @l1b na1 na1Var2) {
        this.f = iodVar;
        this.g = str;
        this.a = list2;
        this.e = list;
        this.h = j;
        this.i = aVar;
        this.j = na1Var;
        this.k = na1Var2;
    }

    public static d3d atPath(iod iodVar) {
        return new d3d(iodVar, null);
    }

    private boolean matchesBounds(sa4 sa4Var) {
        na1 na1Var = this.j;
        if (na1Var != null && !na1Var.sortsBeforeDocument(getNormalizedOrderBy(), sa4Var)) {
            return false;
        }
        na1 na1Var2 = this.k;
        return na1Var2 == null || na1Var2.sortsAfterDocument(getNormalizedOrderBy(), sa4Var);
    }

    private boolean matchesFilters(sa4 sa4Var) {
        Iterator<tj5> it = this.e.iterator();
        while (it.hasNext()) {
            if (!it.next().matches(sa4Var)) {
                return false;
            }
        }
        return true;
    }

    private boolean matchesOrderBy(sa4 sa4Var) {
        for (rqb rqbVar : getNormalizedOrderBy()) {
            if (!rqbVar.getField().equals(yg5.b) && sa4Var.getField(rqbVar.b) == null) {
                return false;
            }
        }
        return true;
    }

    private boolean matchesPathAndCollectionGroup(sa4 sa4Var) {
        iod path = sa4Var.getKey().getPath();
        if (this.g != null) {
            return sa4Var.getKey().hasCollectionId(this.g) && this.f.isPrefixOf(path);
        }
        if (fb4.isDocumentKey(this.f)) {
            return this.f.equals(path);
        }
        return this.f.isPrefixOf(path) && this.f.length() == path.length() - 1;
    }

    public d3d asCollectionQueryAtPath(iod iodVar) {
        return new d3d(iodVar, null, this.e, this.a, this.h, this.i, this.j, this.k);
    }

    public Comparator<sa4> comparator() {
        return new b(getNormalizedOrderBy());
    }

    public d3d endAt(na1 na1Var) {
        return new d3d(this.f, this.g, this.e, this.a, this.h, this.i, this.j, na1Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d3d.class != obj.getClass()) {
            return false;
        }
        d3d d3dVar = (d3d) obj;
        if (this.i != d3dVar.i) {
            return false;
        }
        return toTarget().equals(d3dVar.toTarget());
    }

    public d3d filter(tj5 tj5Var) {
        n80.hardAssert(!isDocumentQuery(), "No filter is allowed for document query", new Object[0]);
        ArrayList arrayList = new ArrayList(this.e);
        arrayList.add(tj5Var);
        return new d3d(this.f, this.g, arrayList, this.a, this.h, this.i, this.j, this.k);
    }

    public String getCanonicalId() {
        return toTarget().getCanonicalId() + "|lt:" + this.i;
    }

    @l1b
    public String getCollectionGroup() {
        return this.g;
    }

    @l1b
    public na1 getEndAt() {
        return this.k;
    }

    public List<rqb> getExplicitOrderBy() {
        return this.a;
    }

    public List<tj5> getFilters() {
        return this.e;
    }

    public SortedSet<yg5> getInequalityFilterFields() {
        TreeSet treeSet = new TreeSet();
        Iterator<tj5> it = getFilters().iterator();
        while (it.hasNext()) {
            for (hg5 hg5Var : it.next().getFlattenedFilters()) {
                if (hg5Var.isInequality()) {
                    treeSet.add(hg5Var.getField());
                }
            }
        }
        return treeSet;
    }

    public long getLimit() {
        return this.h;
    }

    public a getLimitType() {
        return this.i;
    }

    public synchronized List<rqb> getNormalizedOrderBy() {
        rqb.a direction;
        try {
            if (this.b == null) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (rqb rqbVar : this.a) {
                    arrayList.add(rqbVar);
                    hashSet.add(rqbVar.b.canonicalString());
                }
                if (this.a.size() > 0) {
                    List<rqb> list = this.a;
                    direction = list.get(list.size() - 1).getDirection();
                } else {
                    direction = rqb.a.ASCENDING;
                }
                for (yg5 yg5Var : getInequalityFilterFields()) {
                    if (!hashSet.contains(yg5Var.canonicalString()) && !yg5Var.isKeyField()) {
                        arrayList.add(rqb.getInstance(direction, yg5Var));
                    }
                }
                if (!hashSet.contains(yg5.b.canonicalString())) {
                    arrayList.add(direction.equals(rqb.a.ASCENDING) ? l : m);
                }
                this.b = Collections.unmodifiableList(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public iod getPath() {
        return this.f;
    }

    @l1b
    public na1 getStartAt() {
        return this.j;
    }

    public boolean hasLimit() {
        return this.h != -1;
    }

    public int hashCode() {
        return (toTarget().hashCode() * 31) + this.i.hashCode();
    }

    public boolean isCollectionGroupQuery() {
        return this.g != null;
    }

    public boolean isDocumentQuery() {
        return fb4.isDocumentKey(this.f) && this.g == null && this.e.isEmpty();
    }

    public d3d limitToFirst(long j) {
        return new d3d(this.f, this.g, this.e, this.a, j, a.LIMIT_TO_FIRST, this.j, this.k);
    }

    public d3d limitToLast(long j) {
        return new d3d(this.f, this.g, this.e, this.a, j, a.LIMIT_TO_LAST, this.j, this.k);
    }

    public boolean matches(sa4 sa4Var) {
        return sa4Var.isFoundDocument() && matchesPathAndCollectionGroup(sa4Var) && matchesOrderBy(sa4Var) && matchesFilters(sa4Var) && matchesBounds(sa4Var);
    }

    public boolean matchesAllDocuments() {
        if (this.e.isEmpty() && this.h == -1 && this.j == null && this.k == null) {
            return getExplicitOrderBy().isEmpty() || (getExplicitOrderBy().size() == 1 && getExplicitOrderBy().get(0).b.isKeyField());
        }
        return false;
    }

    public d3d orderBy(rqb rqbVar) {
        n80.hardAssert(!isDocumentQuery(), "No ordering is allowed for document query", new Object[0]);
        ArrayList arrayList = new ArrayList(this.a);
        arrayList.add(rqbVar);
        return new d3d(this.f, this.g, this.e, arrayList, this.h, this.i, this.j, this.k);
    }

    public d3d startAt(na1 na1Var) {
        return new d3d(this.f, this.g, this.e, this.a, this.h, this.i, na1Var, this.k);
    }

    public synchronized lxf toAggregateTarget() {
        try {
            if (this.d == null) {
                this.d = toTarget(this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public String toString() {
        return "Query(target=" + toTarget().toString() + ";limitType=" + this.i.toString() + wja.d;
    }

    public synchronized lxf toTarget() {
        try {
            if (this.c == null) {
                this.c = toTarget(getNormalizedOrderBy());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    private synchronized lxf toTarget(List<rqb> list) {
        if (this.i == a.LIMIT_TO_FIRST) {
            return new lxf(getPath(), getCollectionGroup(), getFilters(), list, this.h, getStartAt(), getEndAt());
        }
        ArrayList arrayList = new ArrayList();
        for (rqb rqbVar : list) {
            rqb.a direction = rqbVar.getDirection();
            rqb.a aVar = rqb.a.DESCENDING;
            if (direction == aVar) {
                aVar = rqb.a.ASCENDING;
            }
            arrayList.add(rqb.getInstance(aVar, rqbVar.getField()));
        }
        na1 na1Var = this.k;
        na1 na1Var2 = na1Var != null ? new na1(na1Var.getPosition(), this.k.isInclusive()) : null;
        na1 na1Var3 = this.j;
        return new lxf(getPath(), getCollectionGroup(), getFilters(), arrayList, this.h, na1Var2, na1Var3 != null ? new na1(na1Var3.getPosition(), this.j.isInclusive()) : null);
    }

    public d3d(iod iodVar, @l1b String str) {
        this(iodVar, str, Collections.emptyList(), Collections.emptyList(), -1L, a.LIMIT_TO_FIRST, null, null);
    }
}
