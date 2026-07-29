package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class zf1 implements bg1 {
    public doa a;

    public zf1(doa doaVar) {
        this.a = doaVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zf1) obj).a);
    }

    public doa getDocument() {
        return this.a;
    }

    public fb4 getKey() {
        return this.a.getKey();
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
