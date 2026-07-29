package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class xb4 {
    public static final Comparator<xb4> c = new Comparator() { // from class: mb4
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return xb4.lambda$static$0((xb4) obj, (xb4) obj2);
        }
    };
    public static final Comparator<xb4> d = new Comparator() { // from class: ob4
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return xb4.lambda$static$1((xb4) obj, (xb4) obj2);
        }
    };
    public final fb4 a;
    public final int b;

    public xb4(fb4 fb4Var, int i) {
        this.a = fb4Var;
        this.b = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(xb4 xb4Var, xb4 xb4Var2) {
        int iCompareTo = xb4Var.a.compareTo(xb4Var2.a);
        return iCompareTo != 0 ? iCompareTo : Integer.compare(xb4Var.b, xb4Var2.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$1(xb4 xb4Var, xb4 xb4Var2) {
        int iCompare = Integer.compare(xb4Var.b, xb4Var2.b);
        return iCompare != 0 ? iCompare : xb4Var.a.compareTo(xb4Var2.a);
    }

    public int c() {
        return this.b;
    }

    public fb4 d() {
        return this.a;
    }
}
