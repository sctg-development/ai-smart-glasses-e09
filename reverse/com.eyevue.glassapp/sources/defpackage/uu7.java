package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class uu7 implements tc8<Integer> {

    @dza
    public static final uu7 a = new uu7();

    @dza
    public static final hhe b = new ttc("kotlin.Int", ptc.f.a);

    private uu7() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).intValue());
    }

    @Override // defpackage.t04
    @dza
    public Integer deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Integer.valueOf(vj3Var.decodeInt());
    }

    public void serialize(@dza et4 et4Var, int i) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeInt(i);
    }
}
