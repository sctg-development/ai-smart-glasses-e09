package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xd6 {
    public static final void forEachOneBit(int i, @dza wm6<? super Integer, ? super Integer, u1h> wm6Var) {
        int i2 = 0;
        while (i != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i);
            wm6Var.invoke(Integer.valueOf(iLowestOneBit), Integer.valueOf(i2));
            i2++;
            i ^= iLowestOneBit;
        }
    }
}
