package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class qne {
    public static final qne c = new qne(false, null);
    public static final qne d = new qne(true, null);
    public final boolean a;

    @l1b
    public final qg5 b;

    private qne(boolean z, @l1b qg5 qg5Var) {
        dqc.checkArgument(qg5Var == null || z, "Cannot specify a fieldMask for non-merge sets()", new Object[0]);
        this.a = z;
        this.b = qg5Var;
    }

    @kya
    public static qne merge() {
        return d;
    }

    @kya
    public static qne mergeFieldPaths(@kya List<zg5> list) {
        HashSet hashSet = new HashSet();
        Iterator<zg5> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().b());
        }
        return new qne(true, qg5.fromSet(hashSet));
    }

    @kya
    public static qne mergeFields(@kya List<String> list) {
        HashSet hashSet = new HashSet();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(zg5.a(it.next()).b());
        }
        return new qne(true, qg5.fromSet(hashSet));
    }

    public boolean a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qne.class != obj.getClass()) {
            return false;
        }
        qne qneVar = (qne) obj;
        if (this.a != qneVar.a) {
            return false;
        }
        qg5 qg5Var = this.b;
        qg5 qg5Var2 = qneVar.b;
        if (qg5Var != null) {
            return qg5Var.equals(qg5Var2);
        }
        return qg5Var2 == null;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public qg5 getFieldMask() {
        return this.b;
    }

    public int hashCode() {
        int i = (this.a ? 1 : 0) * 31;
        qg5 qg5Var = this.b;
        return i + (qg5Var != null ? qg5Var.hashCode() : 0);
    }

    @kya
    public static qne mergeFields(String... strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(zg5.a(str).b());
        }
        return new qne(true, qg5.fromSet(hashSet));
    }
}
