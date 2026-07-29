package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class kt5 implements tc8<Float> {

    @dza
    public static final kt5 a = new kt5();

    @dza
    public static final hhe b = new ttc("kotlin.Float", ptc.e.a);

    private kt5() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).floatValue());
    }

    @Override // defpackage.t04
    @dza
    public Float deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Float.valueOf(vj3Var.decodeFloat());
    }

    public void serialize(@dza et4 et4Var, float f) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeFloat(f);
    }
}
