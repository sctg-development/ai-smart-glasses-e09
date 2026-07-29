package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class qg5 {
    public static qg5 b = fromSet(new HashSet());
    public final Set<yg5> a;

    private qg5(Set<yg5> set) {
        this.a = set;
    }

    public static qg5 fromSet(Set<yg5> set) {
        return new qg5(set);
    }

    public boolean covers(yg5 yg5Var) {
        Iterator<yg5> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().isPrefixOf(yg5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qg5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qg5) obj).a);
    }

    public Set<yg5> getMask() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "FieldMask{mask=" + this.a.toString() + qqh.e;
    }
}
