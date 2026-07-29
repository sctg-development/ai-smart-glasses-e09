package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class o19 {
    public final int a;
    public final boolean b;
    public final cm7<fb4> c;
    public final cm7<fb4> d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fc4.a.values().length];
            a = iArr;
            try {
                iArr[fc4.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fc4.a.REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public o19(int i, boolean z, cm7<fb4> cm7Var, cm7<fb4> cm7Var2) {
        this.a = i;
        this.b = z;
        this.c = cm7Var;
        this.d = cm7Var2;
    }

    public static o19 fromViewSnapshot(int i, sih sihVar) {
        cm7 cm7Var = new cm7(new ArrayList(), fb4.comparator());
        cm7 cm7Var2 = new cm7(new ArrayList(), fb4.comparator());
        for (fc4 fc4Var : sihVar.getChanges()) {
            int i2 = a.a[fc4Var.getType().ordinal()];
            if (i2 == 1) {
                cm7Var = cm7Var.insert(fc4Var.getDocument().getKey());
            } else if (i2 == 2) {
                cm7Var2 = cm7Var2.insert(fc4Var.getDocument().getKey());
            }
        }
        return new o19(i, sihVar.isFromCache(), cm7Var, cm7Var2);
    }

    public cm7<fb4> getAdded() {
        return this.c;
    }

    public cm7<fb4> getRemoved() {
        return this.d;
    }

    public int getTargetId() {
        return this.a;
    }

    public boolean isFromCache() {
        return this.b;
    }
}
