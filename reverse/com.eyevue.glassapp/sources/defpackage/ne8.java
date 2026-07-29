package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ne8 {
    public static final ne8 c = new ne8("COMPOSITION");
    public final List<String> a;

    @l1b
    public oe8 b;

    public ne8(String... strArr) {
        this.a = Arrays.asList(strArr);
    }

    private boolean endsWithGlobstar() {
        List<String> list = this.a;
        return list.get(list.size() - 1).equals("**");
    }

    private boolean isContainer(String str) {
        return "__container".equals(str);
    }

    @vv1
    @fpd({fpd.a.LIBRARY})
    public ne8 addKey(String str) {
        ne8 ne8Var = new ne8(this);
        ne8Var.a.add(str);
        return ne8Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ne8 ne8Var = (ne8) obj;
        if (!this.a.equals(ne8Var.a)) {
            return false;
        }
        oe8 oe8Var = this.b;
        oe8 oe8Var2 = ne8Var.b;
        if (oe8Var != null) {
            return oe8Var.equals(oe8Var2);
        }
        return oe8Var2 == null;
    }

    @fpd({fpd.a.LIBRARY})
    public boolean fullyResolvesTo(String str, int i) {
        if (i >= this.a.size()) {
            return false;
        }
        boolean z = i == this.a.size() - 1;
        String str2 = this.a.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.a.size() + (-2) && endsWithGlobstar())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && this.a.get(i + 1).equals(str)) {
            return i == this.a.size() + (-2) || (i == this.a.size() + (-3) && endsWithGlobstar());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.a.size() - 1) {
            return false;
        }
        return this.a.get(i2).equals(str);
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public oe8 getResolvedElement() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        oe8 oe8Var = this.b;
        return iHashCode + (oe8Var != null ? oe8Var.hashCode() : 0);
    }

    @fpd({fpd.a.LIBRARY})
    public int incrementDepthBy(String str, int i) {
        if (isContainer(str)) {
            return 0;
        }
        if (this.a.get(i).equals("**")) {
            return (i != this.a.size() - 1 && this.a.get(i + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String keysToString() {
        return this.a.toString();
    }

    @fpd({fpd.a.LIBRARY})
    public boolean matches(String str, int i) {
        if (isContainer(str)) {
            return true;
        }
        if (i >= this.a.size()) {
            return false;
        }
        return this.a.get(i).equals(str) || this.a.get(i).equals("**") || this.a.get(i).equals("*");
    }

    @fpd({fpd.a.LIBRARY})
    public boolean propagateToChildren(String str, int i) {
        return "__container".equals(str) || i < this.a.size() - 1 || this.a.get(i).equals("**");
    }

    @fpd({fpd.a.LIBRARY})
    public ne8 resolve(oe8 oe8Var) {
        ne8 ne8Var = new ne8(this);
        ne8Var.b = oe8Var;
        return ne8Var;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        sb.append(this.b != null);
        sb.append('}');
        return sb.toString();
    }

    private ne8(ne8 ne8Var) {
        this.a = new ArrayList(ne8Var.a);
        this.b = ne8Var.b;
    }
}
