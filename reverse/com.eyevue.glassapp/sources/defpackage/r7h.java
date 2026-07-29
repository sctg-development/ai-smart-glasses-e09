package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class r7h extends wqb<Object> implements Serializable {
    public static final r7h c = new r7h();
    private static final long serialVersionUID = 0;

    private r7h() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(Object left, Object right) {
        return left.toString().compareTo(right.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
