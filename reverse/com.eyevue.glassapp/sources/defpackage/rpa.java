package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class rpa<T> {

    @l1b
    public T a;

    @l1b
    public T b;

    private static boolean objectsEqual(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof awb)) {
            return false;
        }
        awb awbVar = (awb) obj;
        return objectsEqual(awbVar.a, this.a) && objectsEqual(awbVar.b, this.b);
    }

    public int hashCode() {
        T t = this.a;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.b;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public void set(T t, T t2) {
        this.a = t;
        this.b = t2;
    }

    public String toString() {
        return "Pair{" + this.a + f.z + this.b + qqh.e;
    }
}
