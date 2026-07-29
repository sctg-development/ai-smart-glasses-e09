package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lq9 {
    public static final int addExactOrElse(int i, int i2, @dza dm6<Integer> dm6Var) {
        int i3 = i + i2;
        return ((i ^ i3) & (i2 ^ i3)) < 0 ? dm6Var.invoke().intValue() : i3;
    }

    public static final int subtractExactOrElse(int i, int i2, @dza dm6<Integer> dm6Var) {
        int i3 = i - i2;
        return ((i ^ i3) & (i2 ^ i)) < 0 ? dm6Var.invoke().intValue() : i3;
    }
}
