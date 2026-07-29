package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class na1 {
    public final boolean a;
    public final List<fah> b;

    public na1(List<fah> list, boolean z) {
        this.b = list;
        this.a = z;
    }

    private int compareToDocument(List<rqb> list, sa4 sa4Var) {
        int iCompare;
        n80.hardAssert(this.b.size() <= list.size(), "Bound has more components than query's orderBy", new Object[0]);
        int i = 0;
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            rqb rqbVar = list.get(i2);
            fah fahVar = this.b.get(i2);
            if (rqbVar.b.equals(yg5.b)) {
                n80.hardAssert(wah.isReferenceValue(fahVar), "Bound has a non-key value where the key path is being used %s", fahVar);
                iCompare = fb4.fromName(fahVar.getReferenceValue()).compareTo(sa4Var.getKey());
            } else {
                fah field = sa4Var.getField(rqbVar.getField());
                n80.hardAssert(field != null, "Field should exist since document matched the orderBy already.", new Object[0]);
                iCompare = wah.compare(fahVar, field);
            }
            if (rqbVar.getDirection().equals(rqb.a.DESCENDING)) {
                iCompare *= -1;
            }
            i = iCompare;
            if (i != 0) {
                break;
            }
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || na1.class != obj.getClass()) {
            return false;
        }
        na1 na1Var = (na1) obj;
        return this.a == na1Var.a && this.b.equals(na1Var.b);
    }

    public List<fah> getPosition() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) * 31) + this.b.hashCode();
    }

    public boolean isInclusive() {
        return this.a;
    }

    public String positionString() {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (fah fahVar : this.b) {
            if (!z) {
                sb.append(",");
            }
            sb.append(wah.canonicalId(fahVar));
            z = false;
        }
        return sb.toString();
    }

    public boolean sortsAfterDocument(List<rqb> list, sa4 sa4Var) {
        int iCompareToDocument = compareToDocument(list, sa4Var);
        if (this.a) {
            if (iCompareToDocument < 0) {
                return false;
            }
        } else if (iCompareToDocument <= 0) {
            return false;
        }
        return true;
    }

    public boolean sortsBeforeDocument(List<rqb> list, sa4 sa4Var) {
        int iCompareToDocument = compareToDocument(list, sa4Var);
        if (this.a) {
            if (iCompareToDocument > 0) {
                return false;
            }
        } else if (iCompareToDocument >= 0) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Bound(inclusive=");
        sb.append(this.a);
        sb.append(", position=");
        for (int i = 0; i < this.b.size(); i++) {
            if (i > 0) {
                sb.append(" and ");
            }
            sb.append(wah.canonicalId(this.b.get(i)));
        }
        sb.append(wja.d);
        return sb.toString();
    }
}
