package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class yre implements tc8<Short> {

    @dza
    public static final yre a = new yre();

    @dza
    public static final hhe b = new ttc("kotlin.Short", ptc.h.a);

    private yre() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).shortValue());
    }

    @Override // defpackage.t04
    @dza
    public Short deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Short.valueOf(vj3Var.decodeShort());
    }

    public void serialize(@dza et4 et4Var, short s) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeShort(s);
    }
}
