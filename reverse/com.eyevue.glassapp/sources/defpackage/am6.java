package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.7")
public class am6 extends do6 implements Serializable {
    public final Class a;

    public am6(Class cls) {
        super(1);
        this.a = cls;
    }

    @Override // defpackage.do6
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof am6) {
            return this.a.equals(((am6) obj).a);
        }
        return false;
    }

    @Override // defpackage.do6
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.do6
    public String toString() {
        return "fun interface " + this.a.getName();
    }

    @Override // defpackage.do6, defpackage.hm1
    public bc8 getReflected() {
        throw new UnsupportedOperationException("Functional interface constructor does not support reflection");
    }
}
