package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class oi1 implements tc8<Byte> {

    @dza
    public static final oi1 a = new oi1();

    @dza
    public static final hhe b = new ttc("kotlin.Byte", ptc.b.a);

    private oi1() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).byteValue());
    }

    @Override // defpackage.t04
    @dza
    public Byte deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Byte.valueOf(vj3Var.decodeByte());
    }

    public void serialize(@dza et4 et4Var, byte b2) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeByte(b2);
    }
}
