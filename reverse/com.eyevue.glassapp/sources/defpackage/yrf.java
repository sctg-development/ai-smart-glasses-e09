package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public abstract class yrf extends xy2 implements xn6<Object>, wrf {
    private final int arity;

    public yrf(int i, @k1b uy2<Object> uy2Var) {
        super(uy2Var);
        this.arity = i;
    }

    @Override // defpackage.xn6
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.wo0
    @dza
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strRenderLambdaToString = sdd.renderLambdaToString(this);
        t08.checkNotNullExpressionValue(strRenderLambdaToString, "renderLambdaToString(...)");
        return strRenderLambdaToString;
    }

    public yrf(int i) {
        this(i, null);
    }
}
