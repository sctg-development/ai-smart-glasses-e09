package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.4")
public class ih implements xn6, Serializable {
    public final Object a;
    public final Class b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;
    public final int m;

    public ih(int i, Class cls, String str, String str2, int i2) {
        this(i, hm1.NO_RECEIVER, cls, str, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) obj;
        return this.e == ihVar.e && this.f == ihVar.f && this.m == ihVar.m && t08.areEqual(this.a, ihVar.a) && t08.areEqual(this.b, ihVar.b) && this.c.equals(ihVar.c) && this.d.equals(ihVar.d);
    }

    @Override // defpackage.xn6
    public int getArity() {
        return this.f;
    }

    public ac8 getOwner() {
        Class cls = this.b;
        if (cls == null) {
            return null;
        }
        return this.e ? sdd.getOrCreateKotlinPackage(cls) : sdd.getOrCreateKotlinClass(cls);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.b;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + (this.e ? 1231 : 1237)) * 31) + this.f) * 31) + this.m;
    }

    public String toString() {
        return sdd.renderLambdaToString(this);
    }

    public ih(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.a = obj;
        this.b = cls;
        this.c = str;
        this.d = str2;
        this.e = (i2 & 1) == 1;
        this.f = i;
        this.m = i2 >> 1;
    }
}
