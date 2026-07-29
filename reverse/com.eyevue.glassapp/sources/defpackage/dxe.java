package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class dxe implements dyc {
    public final Class<?> a;
    public final Set<String> b;
    public final Set<String> c;
    public int d;

    public dxe(String... strArr) {
        this(null, strArr);
    }

    @Override // defpackage.dyc
    public boolean apply(z48 z48Var, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.a;
        if (cls != null && !cls.isInstance(obj)) {
            return true;
        }
        if (this.c.contains(str)) {
            return false;
        }
        if (this.d > 0) {
            int i = 0;
            for (ghe gheVar = z48Var.m; gheVar != null; gheVar = gheVar.a) {
                i++;
                if (i > this.d) {
                    return false;
                }
            }
        }
        return this.b.size() == 0 || this.b.contains(str);
    }

    public Class<?> getClazz() {
        return this.a;
    }

    public Set<String> getExcludes() {
        return this.c;
    }

    public Set<String> getIncludes() {
        return this.b;
    }

    public int getMaxLevel() {
        return this.d;
    }

    public void setMaxLevel(int i) {
        this.d = i;
    }

    public dxe(Class<?> cls, String... strArr) {
        this.b = new HashSet();
        this.c = new HashSet();
        this.d = 0;
        this.a = cls;
        for (String str : strArr) {
            if (str != null) {
                this.b.add(str);
            }
        }
    }
}
