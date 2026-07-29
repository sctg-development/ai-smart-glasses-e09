package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ah8<R> implements xn6<R>, Serializable {
    private final int arity;

    public ah8(int i) {
        this.arity = i;
    }

    @Override // defpackage.xn6
    public int getArity() {
        return this.arity;
    }

    @dza
    public String toString() {
        String strRenderLambdaToString = sdd.renderLambdaToString((ah8) this);
        t08.checkNotNullExpressionValue(strRenderLambdaToString, "renderLambdaToString(...)");
        return strRenderLambdaToString;
    }
}
