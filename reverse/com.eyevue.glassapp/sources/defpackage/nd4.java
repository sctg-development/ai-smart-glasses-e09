package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class nd4 implements tc8<Double> {

    @dza
    public static final nd4 a = new nd4();

    @dza
    public static final hhe b = new ttc("kotlin.Double", ptc.d.a);

    private nd4() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).doubleValue());
    }

    @Override // defpackage.t04
    @dza
    public Double deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Double.valueOf(vj3Var.decodeDouble());
    }

    public void serialize(@dza et4 et4Var, double d) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeDouble(d);
    }
}
