package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class ola {
    public Class<?> a;
    public Class<?> b;
    public Class<?> c;

    public ola() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ola olaVar = (ola) obj;
        return this.a.equals(olaVar.a) && this.b.equals(olaVar.b) && z8h.bothNullOrEqual(this.c, olaVar.c);
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Class<?> cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public void set(@kya Class<?> cls, @kya Class<?> cls2) {
        set(cls, cls2, null);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.a + ", second=" + this.b + '}';
    }

    public ola(@kya Class<?> cls, @kya Class<?> cls2) {
        set(cls, cls2);
    }

    public void set(@kya Class<?> cls, @kya Class<?> cls2, @l1b Class<?> cls3) {
        this.a = cls;
        this.b = cls2;
        this.c = cls3;
    }

    public ola(@kya Class<?> cls, @kya Class<?> cls2, @l1b Class<?> cls3) {
        set(cls, cls2, cls3);
    }
}
