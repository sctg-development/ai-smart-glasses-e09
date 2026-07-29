package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@t65
@o1d
public final class w9h implements tc8<p9h> {

    @dza
    public static final w9h a = new w9h();

    @dza
    public static final hhe b = new ttc("kotlin.uuid.Uuid", ptc.i.a);

    private w9h() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public p9h deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return p9h.c.parse(vj3Var.decodeString());
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza p9h p9hVar) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(p9hVar, "value");
        et4Var.encodeString(p9hVar.toString());
    }
}
