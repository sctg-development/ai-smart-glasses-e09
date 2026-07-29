package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes.dex */
public class awb<F, S> {
    public final F a;
    public final S b;

    public awb(F f, S s) {
        this.a = f;
        this.b = s;
    }

    @kya
    public static <A, B> awb<A, B> create(A a, B b) {
        return new awb<>(a, b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof awb)) {
            return false;
        }
        awb awbVar = (awb) obj;
        return w3b.equals(awbVar.a, this.a) && w3b.equals(awbVar.b, this.b);
    }

    public int hashCode() {
        F f = this.a;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.b;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    @kya
    public String toString() {
        return "Pair{" + this.a + f.z + this.b + qqh.e;
    }
}
