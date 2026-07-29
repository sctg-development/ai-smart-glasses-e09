package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class bn2 extends tj5 {
    public final List<tj5> a;
    public final a b;
    public List<hg5> c;

    public enum a {
        AND("and"),
        OR("or");

        public final String a;

        a(String str) {
            this.a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }
    }

    public bn2(List<tj5> list, a aVar) {
        this.a = new ArrayList(list);
        this.b = aVar;
    }

    @l1b
    private hg5 findFirstMatchingFilter(fn6<hg5, Boolean> fn6Var) {
        for (hg5 hg5Var : getFlattenedFilters()) {
            if (fn6Var.apply(hg5Var).booleanValue()) {
                return hg5Var;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof bn2)) {
            return false;
        }
        bn2 bn2Var = (bn2) obj;
        return this.b == bn2Var.b && this.a.equals(bn2Var.a);
    }

    @Override // defpackage.tj5
    public String getCanonicalId() {
        StringBuilder sb = new StringBuilder();
        if (isFlatConjunction()) {
            Iterator<tj5> it = this.a.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getCanonicalId());
            }
            return sb.toString();
        }
        sb.append(this.b.toString() + wja.c);
        sb.append(TextUtils.join(",", this.a));
        sb.append(wja.d);
        return sb.toString();
    }

    @Override // defpackage.tj5
    public List<tj5> getFilters() {
        return Collections.unmodifiableList(this.a);
    }

    @Override // defpackage.tj5
    public List<hg5> getFlattenedFilters() {
        List<hg5> list = this.c;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        this.c = new ArrayList();
        Iterator<tj5> it = this.a.iterator();
        while (it.hasNext()) {
            this.c.addAll(it.next().getFlattenedFilters());
        }
        return Collections.unmodifiableList(this.c);
    }

    public a getOperator() {
        return this.b;
    }

    public int hashCode() {
        return ((1147 + this.b.hashCode()) * 31) + this.a.hashCode();
    }

    public boolean isConjunction() {
        return this.b == a.AND;
    }

    public boolean isDisjunction() {
        return this.b == a.OR;
    }

    public boolean isFlat() {
        Iterator<tj5> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof bn2) {
                return false;
            }
        }
        return true;
    }

    public boolean isFlatConjunction() {
        return isFlat() && isConjunction();
    }

    @Override // defpackage.tj5
    public boolean matches(sa4 sa4Var) {
        if (isConjunction()) {
            Iterator<tj5> it = this.a.iterator();
            while (it.hasNext()) {
                if (!it.next().matches(sa4Var)) {
                    return false;
                }
            }
            return true;
        }
        Iterator<tj5> it2 = this.a.iterator();
        while (it2.hasNext()) {
            if (it2.next().matches(sa4Var)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return getCanonicalId();
    }

    public bn2 withAddedFilters(List<tj5> list) {
        ArrayList arrayList = new ArrayList(this.a);
        arrayList.addAll(list);
        return new bn2(arrayList, this.b);
    }
}
