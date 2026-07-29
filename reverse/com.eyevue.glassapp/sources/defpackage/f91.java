package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class f91 implements tc8<Boolean> {

    @dza
    public static final f91 a = new f91();

    @dza
    public static final hhe b = new ttc("kotlin.Boolean", ptc.a.a);

    private f91() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Boolean) obj).booleanValue());
    }

    @Override // defpackage.t04
    @dza
    public Boolean deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Boolean.valueOf(vj3Var.decodeBoolean());
    }

    public void serialize(@dza et4 et4Var, boolean z) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeBoolean(z);
    }
}
