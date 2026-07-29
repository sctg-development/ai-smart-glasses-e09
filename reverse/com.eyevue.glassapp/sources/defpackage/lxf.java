package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class lxf {
    public static final long i = -1;

    @l1b
    public String a;
    public final List<rqb> b;
    public final List<tj5> c;
    public final iod d;

    @l1b
    public final String e;
    public final long f;

    @l1b
    public final na1 g;

    @l1b
    public final na1 h;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hg5.b.values().length];
            a = iArr;
            try {
                iArr[hg5.b.ARRAY_CONTAINS_ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[hg5.b.ARRAY_CONTAINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[hg5.b.EQUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[hg5.b.IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[hg5.b.NOT_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[hg5.b.NOT_EQUAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[hg5.b.LESS_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[hg5.b.LESS_THAN_OR_EQUAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[hg5.b.GREATER_THAN_OR_EQUAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[hg5.b.GREATER_THAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public lxf(iod iodVar, @l1b String str, List<tj5> list, List<rqb> list2, long j, @l1b na1 na1Var, @l1b na1 na1Var2) {
        this.d = iodVar;
        this.e = str;
        this.b = list2;
        this.c = list;
        this.f = j;
        this.g = na1Var;
        this.h = na1Var2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Pair<fah, Boolean> getAscendingBound(kg5.c cVar, @l1b na1 na1Var) {
        fah fahVar = wah.d;
        Iterator<hg5> it = getFieldFiltersForPath(cVar.getFieldPath()).iterator();
        boolean zIsInclusive = true;
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                if (na1Var != null) {
                    for (int i2 = 0; i2 < this.b.size(); i2++) {
                        if (this.b.get(i2).getField().equals(cVar.getFieldPath())) {
                            fah fahVar2 = na1Var.getPosition().get(i2);
                            if (wah.lowerBoundCompare(fahVar, zIsInclusive, fahVar2, na1Var.isInclusive()) < 0) {
                                zIsInclusive = na1Var.isInclusive();
                                fahVar = fahVar2;
                            }
                        }
                    }
                }
                return new Pair<>(fahVar, Boolean.valueOf(zIsInclusive));
            }
            hg5 next = it.next();
            fah value = wah.d;
            switch (a.a[next.getOperator().ordinal()]) {
                case 3:
                case 4:
                case 9:
                    value = next.getValue();
                    z = true;
                    break;
                case 5:
                case 6:
                default:
                    z = true;
                    break;
                case 7:
                case 8:
                    value = wah.getLowerBound(next.getValue());
                    z = true;
                    break;
                case 10:
                    value = next.getValue();
                    break;
            }
            if (wah.lowerBoundCompare(fahVar, zIsInclusive, value, z) < 0) {
                zIsInclusive = z;
                fahVar = value;
            }
        }
    }

    private Pair<fah, Boolean> getDescendingBound(kg5.c cVar, @l1b na1 na1Var) {
        fah fahVar = wah.f;
        Iterator<hg5> it = getFieldFiltersForPath(cVar.getFieldPath()).iterator();
        boolean zIsInclusive = true;
        while (true) {
            z = false;
            boolean z = false;
            if (!it.hasNext()) {
                if (na1Var != null) {
                    for (int i2 = 0; i2 < this.b.size(); i2++) {
                        if (this.b.get(i2).getField().equals(cVar.getFieldPath())) {
                            fah fahVar2 = na1Var.getPosition().get(i2);
                            if (wah.upperBoundCompare(fahVar, zIsInclusive, fahVar2, na1Var.isInclusive()) > 0) {
                                zIsInclusive = na1Var.isInclusive();
                                fahVar = fahVar2;
                            }
                        }
                    }
                }
                return new Pair<>(fahVar, Boolean.valueOf(zIsInclusive));
            }
            hg5 next = it.next();
            fah value = wah.f;
            switch (a.a[next.getOperator().ordinal()]) {
                case 3:
                case 4:
                case 8:
                    value = next.getValue();
                case 5:
                case 6:
                default:
                    z = true;
                    break;
                case 7:
                    value = next.getValue();
                    break;
                case 9:
                case 10:
                    value = wah.getUpperBound(next.getValue());
                    break;
            }
            if (wah.upperBoundCompare(fahVar, zIsInclusive, value, z) > 0) {
                zIsInclusive = z;
                fahVar = value;
            }
        }
    }

    private List<hg5> getFieldFiltersForPath(yg5 yg5Var) {
        ArrayList arrayList = new ArrayList();
        for (tj5 tj5Var : this.c) {
            if (tj5Var instanceof hg5) {
                hg5 hg5Var = (hg5) tj5Var;
                if (hg5Var.getField().equals(yg5Var)) {
                    arrayList.add(hg5Var);
                }
            }
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lxf.class != obj.getClass()) {
            return false;
        }
        lxf lxfVar = (lxf) obj;
        String str = this.e;
        if (str == null ? lxfVar.e != null : !str.equals(lxfVar.e)) {
            return false;
        }
        if (this.f != lxfVar.f || !this.b.equals(lxfVar.b) || !this.c.equals(lxfVar.c) || !this.d.equals(lxfVar.d)) {
            return false;
        }
        na1 na1Var = this.g;
        if (na1Var == null ? lxfVar.g != null : !na1Var.equals(lxfVar.g)) {
            return false;
        }
        na1 na1Var2 = this.h;
        na1 na1Var3 = lxfVar.h;
        if (na1Var2 != null) {
            return na1Var2.equals(na1Var3);
        }
        return na1Var3 == null;
    }

    @l1b
    public List<fah> getArrayValues(kg5 kg5Var) {
        kg5.c arraySegment = kg5Var.getArraySegment();
        if (arraySegment == null) {
            return null;
        }
        for (hg5 hg5Var : getFieldFiltersForPath(arraySegment.getFieldPath())) {
            int i2 = a.a[hg5Var.getOperator().ordinal()];
            if (i2 == 1) {
                return hg5Var.getValue().getArrayValue().getValuesList();
            }
            if (i2 == 2) {
                return Collections.singletonList(hg5Var.getValue());
            }
        }
        return null;
    }

    public String getCanonicalId() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getPath().canonicalString());
        if (this.e != null) {
            sb.append("|cg:");
            sb.append(this.e);
        }
        sb.append("|f:");
        Iterator<tj5> it = getFilters().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getCanonicalId());
        }
        sb.append("|ob:");
        for (rqb rqbVar : getOrderBy()) {
            sb.append(rqbVar.getField().canonicalString());
            sb.append(rqbVar.getDirection().equals(rqb.a.ASCENDING) ? "asc" : ax4.g);
        }
        if (hasLimit()) {
            sb.append("|l:");
            sb.append(getLimit());
        }
        na1 na1Var = this.g;
        String str2 = ln5.F;
        if (na1Var != null) {
            sb.append("|lb:");
            sb.append(this.g.isInclusive() ? "b:" : ln5.F);
            sb.append(this.g.positionString());
        }
        if (this.h != null) {
            sb.append("|ub:");
            if (!this.h.isInclusive()) {
                str2 = "b:";
            }
            sb.append(str2);
            sb.append(this.h.positionString());
        }
        String string = sb.toString();
        this.a = string;
        return string;
    }

    @l1b
    public String getCollectionGroup() {
        return this.e;
    }

    @l1b
    public na1 getEndAt() {
        return this.h;
    }

    public List<tj5> getFilters() {
        return this.c;
    }

    public rqb.a getKeyOrder() {
        List<rqb> list = this.b;
        return list.get(list.size() - 1).getDirection();
    }

    public long getLimit() {
        return this.f;
    }

    public na1 getLowerBound(kg5 kg5Var) {
        ArrayList arrayList = new ArrayList();
        boolean zBooleanValue = true;
        for (kg5.c cVar : kg5Var.getDirectionalSegments()) {
            Pair<fah, Boolean> ascendingBound = cVar.getKind().equals(kg5.c.a.ASCENDING) ? getAscendingBound(cVar, this.g) : getDescendingBound(cVar, this.g);
            arrayList.add((fah) ascendingBound.first);
            zBooleanValue &= ((Boolean) ascendingBound.second).booleanValue();
        }
        return new na1(arrayList, zBooleanValue);
    }

    @l1b
    public Collection<fah> getNotInValues(kg5 kg5Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (kg5.c cVar : kg5Var.getDirectionalSegments()) {
            for (hg5 hg5Var : getFieldFiltersForPath(cVar.getFieldPath())) {
                int i2 = a.a[hg5Var.getOperator().ordinal()];
                if (i2 == 3 || i2 == 4) {
                    linkedHashMap.put(cVar.getFieldPath(), hg5Var.getValue());
                } else if (i2 == 5 || i2 == 6) {
                    linkedHashMap.put(cVar.getFieldPath(), hg5Var.getValue());
                    return linkedHashMap.values();
                }
            }
        }
        return null;
    }

    public List<rqb> getOrderBy() {
        return this.b;
    }

    public iod getPath() {
        return this.d;
    }

    public int getSegmentCount() {
        HashSet hashSet = new HashSet();
        Iterator<tj5> it = this.c.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            for (hg5 hg5Var : it.next().getFlattenedFilters()) {
                if (!hg5Var.getField().isKeyField()) {
                    if (hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS) || hg5Var.getOperator().equals(hg5.b.ARRAY_CONTAINS_ANY)) {
                        i2 = 1;
                    } else {
                        hashSet.add(hg5Var.getField());
                    }
                }
            }
        }
        for (rqb rqbVar : this.b) {
            if (!rqbVar.getField().isKeyField()) {
                hashSet.add(rqbVar.getField());
            }
        }
        return hashSet.size() + i2;
    }

    @l1b
    public na1 getStartAt() {
        return this.g;
    }

    public na1 getUpperBound(kg5 kg5Var) {
        ArrayList arrayList = new ArrayList();
        boolean zBooleanValue = true;
        for (kg5.c cVar : kg5Var.getDirectionalSegments()) {
            Pair<fah, Boolean> descendingBound = cVar.getKind().equals(kg5.c.a.ASCENDING) ? getDescendingBound(cVar, this.h) : getAscendingBound(cVar, this.h);
            arrayList.add((fah) descendingBound.first);
            zBooleanValue &= ((Boolean) descendingBound.second).booleanValue();
        }
        return new na1(arrayList, zBooleanValue);
    }

    public boolean hasLimit() {
        return this.f != -1;
    }

    public int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.e;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        long j = this.f;
        int i2 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        na1 na1Var = this.g;
        int iHashCode3 = (i2 + (na1Var != null ? na1Var.hashCode() : 0)) * 31;
        na1 na1Var2 = this.h;
        return iHashCode3 + (na1Var2 != null ? na1Var2.hashCode() : 0);
    }

    public boolean isDocumentQuery() {
        return fb4.isDocumentKey(this.d) && this.e == null && this.c.isEmpty();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Query(");
        sb.append(this.d.canonicalString());
        if (this.e != null) {
            sb.append(" collectionGroup=");
            sb.append(this.e);
        }
        if (!this.c.isEmpty()) {
            sb.append(" where ");
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                if (i2 > 0) {
                    sb.append(" and ");
                }
                sb.append(this.c.get(i2));
            }
        }
        if (!this.b.isEmpty()) {
            sb.append(" order by ");
            for (int i3 = 0; i3 < this.b.size(); i3++) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(this.b.get(i3));
            }
        }
        sb.append(wja.d);
        return sb.toString();
    }
}
