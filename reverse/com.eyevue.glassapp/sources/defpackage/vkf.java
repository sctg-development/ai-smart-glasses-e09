package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class vkf implements tc8<String> {

    @dza
    public static final vkf a = new vkf();

    @dza
    public static final hhe b = new ttc("kotlin.String", ptc.i.a);

    private vkf() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public String deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return vj3Var.decodeString();
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza String str) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(str, "value");
        et4Var.encodeString(str);
    }
}
