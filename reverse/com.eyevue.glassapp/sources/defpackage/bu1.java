package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class bu1 implements tc8<Character> {

    @dza
    public static final bu1 a = new bu1();

    @dza
    public static final hhe b = new ttc("kotlin.Char", ptc.c.a);

    private bu1() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Character) obj).charValue());
    }

    @Override // defpackage.t04
    @dza
    public Character deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Character.valueOf(vj3Var.decodeChar());
    }

    public void serialize(@dza et4 et4Var, char c) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeChar(c);
    }
}
