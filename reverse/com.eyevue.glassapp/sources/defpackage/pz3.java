package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pz3 implements jz3 {
    public nrh d;
    public int f;
    public int g;
    public jz3 a = null;
    public boolean b = false;
    public boolean c = false;
    public a e = a.UNKNOWN;
    public int h = 1;
    public c64 i = null;
    public boolean j = false;
    public List<jz3> k = new ArrayList();
    public List<pz3> l = new ArrayList();

    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public pz3(nrh nrhVar) {
        this.d = nrhVar;
    }

    public void addDependency(jz3 jz3Var) {
        this.k.add(jz3Var);
        if (this.j) {
            jz3Var.update(jz3Var);
        }
    }

    public void clear() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public String name() {
        String str;
        String debugName = this.d.b.getDebugName();
        a aVar = this.e;
        if (aVar == a.LEFT || aVar == a.RIGHT) {
            str = debugName + "_HORIZONTAL";
        } else {
            str = debugName + "_VERTICAL";
        }
        return str + j9h.c + this.e.name();
    }

    public void resolve(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (jz3 jz3Var : this.k) {
            jz3Var.update(jz3Var);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.getDebugName());
        sb.append(j9h.c);
        sb.append(this.e);
        sb.append(wja.c);
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }

    @Override // defpackage.jz3
    public void update(jz3 jz3Var) {
        Iterator<pz3> it = this.l.iterator();
        while (it.hasNext()) {
            if (!it.next().j) {
                return;
            }
        }
        this.c = true;
        jz3 jz3Var2 = this.a;
        if (jz3Var2 != null) {
            jz3Var2.update(this);
        }
        if (this.b) {
            this.d.update(this);
            return;
        }
        pz3 pz3Var = null;
        int i = 0;
        for (pz3 pz3Var2 : this.l) {
            if (!(pz3Var2 instanceof c64)) {
                i++;
                pz3Var = pz3Var2;
            }
        }
        if (pz3Var != null && i == 1 && pz3Var.j) {
            c64 c64Var = this.i;
            if (c64Var != null) {
                if (!c64Var.j) {
                    return;
                } else {
                    this.f = this.h * c64Var.g;
                }
            }
            resolve(pz3Var.g + this.f);
        }
        jz3 jz3Var3 = this.a;
        if (jz3Var3 != null) {
            jz3Var3.update(this);
        }
    }
}
