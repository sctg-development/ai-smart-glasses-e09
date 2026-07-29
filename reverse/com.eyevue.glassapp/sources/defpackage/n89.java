package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class n89 implements tc8<Long> {

    @dza
    public static final n89 a = new n89();

    @dza
    public static final hhe b = new ttc("kotlin.Long", ptc.g.a);

    private n89() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).longValue());
    }

    @Override // defpackage.t04
    @dza
    public Long deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Long.valueOf(vj3Var.decodeLong());
    }

    public void serialize(@dza et4 et4Var, long j) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeLong(j);
    }
}
