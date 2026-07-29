package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class tt0 implements vg9 {
    public static String c = "[ ";
    public static String d = " ]";
    public static String e = ", ";
    private static final long serialVersionUID = -2849567615646933777L;
    public final String a;
    public List<vg9> b = new CopyOnWriteArrayList();

    public tt0(String str) {
        if (str == null) {
            throw new IllegalArgumentException("A marker name cannot be null");
        }
        this.a = str;
    }

    @Override // defpackage.vg9
    public void add(vg9 vg9Var) {
        if (vg9Var == null) {
            throw new IllegalArgumentException("A null value cannot be added to a Marker as reference.");
        }
        if (contains(vg9Var) || vg9Var.contains(this)) {
            return;
        }
        this.b.add(vg9Var);
    }

    @Override // defpackage.vg9
    public boolean contains(vg9 vg9Var) {
        if (vg9Var == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }
        if (equals(vg9Var)) {
            return true;
        }
        if (!hasReferences()) {
            return false;
        }
        Iterator<vg9> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().contains(vg9Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.vg9
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof vg9)) {
            return this.a.equals(((vg9) obj).getName());
        }
        return false;
    }

    @Override // defpackage.vg9
    public String getName() {
        return this.a;
    }

    @Override // defpackage.vg9
    public boolean hasChildren() {
        return hasReferences();
    }

    @Override // defpackage.vg9
    public boolean hasReferences() {
        return this.b.size() > 0;
    }

    @Override // defpackage.vg9
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.vg9
    public Iterator<vg9> iterator() {
        return this.b.iterator();
    }

    @Override // defpackage.vg9
    public boolean remove(vg9 vg9Var) {
        return this.b.remove(vg9Var);
    }

    public String toString() {
        if (!hasReferences()) {
            return getName();
        }
        Iterator<vg9> it = iterator();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ');
        sb.append(c);
        while (it.hasNext()) {
            sb.append(it.next().getName());
            if (it.hasNext()) {
                sb.append(e);
            }
        }
        sb.append(d);
        return sb.toString();
    }

    @Override // defpackage.vg9
    public boolean contains(String str) {
        if (str != null) {
            if (this.a.equals(str)) {
                return true;
            }
            if (!hasReferences()) {
                return false;
            }
            Iterator<vg9> it = this.b.iterator();
            while (it.hasNext()) {
                if (it.next().contains(str)) {
                    return true;
                }
            }
            return false;
        }
        throw new IllegalArgumentException("Other cannot be null");
    }
}
