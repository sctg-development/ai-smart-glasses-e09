package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class t57 {
    public double a;
    public double b;
    public double c;
    public int d;

    private t57(int i) {
        setInternalState(i);
    }

    public static t57 from(double d, double d2, double d3) {
        return new t57(u57.solveToInt(d, d2, d3));
    }

    public static t57 fromInt(int i) {
        return new t57(i);
    }

    private void setInternalState(int i) {
        this.d = i;
        gn1 gn1VarFromInt = gn1.fromInt(i);
        this.a = gn1VarFromInt.getHue();
        this.b = gn1VarFromInt.getChroma();
        this.c = cb2.lstarFromArgb(i);
    }

    public double getChroma() {
        return this.b;
    }

    public double getHue() {
        return this.a;
    }

    public double getTone() {
        return this.c;
    }

    public t57 inViewingConditions(zjh zjhVar) {
        double[] dArrF = gn1.fromInt(toInt()).f(zjhVar, null);
        gn1 gn1VarD = gn1.d(dArrF[0], dArrF[1], dArrF[2], zjh.k);
        return from(gn1VarD.getHue(), gn1VarD.getChroma(), cb2.lstarFromY(dArrF[1]));
    }

    public void setChroma(double d) {
        setInternalState(u57.solveToInt(this.a, d, this.c));
    }

    public void setHue(double d) {
        setInternalState(u57.solveToInt(d, this.b, this.c));
    }

    public void setTone(double d) {
        setInternalState(u57.solveToInt(this.a, this.b, d));
    }

    public int toInt() {
        return this.d;
    }
}
