package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class wpb {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;
    public static final int f = 16;
    public static final int g = 32;
    public static final int h = 64;
    public static final int i = 128;
    public static final int j = 256;
    public static final int k = 512;
    public static final int l = 1024;
    public static final int m = 257;
    public static boolean[] n = new boolean[3];
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 2;

    public static void a(ju2 ju2Var, yt8 yt8Var, iu2 iu2Var) {
        iu2Var.t = -1;
        iu2Var.u = -1;
        iu2.b bVar = ju2Var.b0[0];
        iu2.b bVar2 = iu2.b.WRAP_CONTENT;
        if (bVar != bVar2 && iu2Var.b0[0] == iu2.b.MATCH_PARENT) {
            int i2 = iu2Var.Q.g;
            int width = ju2Var.getWidth() - iu2Var.S.g;
            cu2 cu2Var = iu2Var.Q;
            cu2Var.i = yt8Var.createObjectVariable(cu2Var);
            cu2 cu2Var2 = iu2Var.S;
            cu2Var2.i = yt8Var.createObjectVariable(cu2Var2);
            yt8Var.addEquality(iu2Var.Q.i, i2);
            yt8Var.addEquality(iu2Var.S.i, width);
            iu2Var.t = 2;
            iu2Var.setHorizontalDimension(i2, width);
        }
        if (ju2Var.b0[1] == bVar2 || iu2Var.b0[1] != iu2.b.MATCH_PARENT) {
            return;
        }
        int i3 = iu2Var.R.g;
        int height = ju2Var.getHeight() - iu2Var.T.g;
        cu2 cu2Var3 = iu2Var.R;
        cu2Var3.i = yt8Var.createObjectVariable(cu2Var3);
        cu2 cu2Var4 = iu2Var.T;
        cu2Var4.i = yt8Var.createObjectVariable(cu2Var4);
        yt8Var.addEquality(iu2Var.R.i, i3);
        yt8Var.addEquality(iu2Var.T.i, height);
        if (iu2Var.n0 > 0 || iu2Var.getVisibility() == 8) {
            cu2 cu2Var5 = iu2Var.U;
            cu2Var5.i = yt8Var.createObjectVariable(cu2Var5);
            yt8Var.addEquality(iu2Var.U.i, iu2Var.n0 + i3);
        }
        iu2Var.u = 2;
        iu2Var.setVerticalDimension(i3, height);
    }

    public static final boolean enabled(int i2, int i3) {
        return (i2 & i3) == i3;
    }
}
