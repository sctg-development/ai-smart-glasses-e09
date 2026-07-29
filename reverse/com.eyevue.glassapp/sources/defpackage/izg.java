package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class izg implements tc8<czg> {

    @dza
    public static final izg a = new izg();

    @dza
    public static final hhe b = mp7.InlinePrimitiveDescriptor("kotlin.UShort", qf1.serializer(wre.a));

    private izg() {
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        return czg.m1148boximpl(m2402deserializeBwKQO78(vj3Var));
    }

    /* JADX INFO: renamed from: deserialize-BwKQO78, reason: not valid java name */
    public short m2402deserializeBwKQO78(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return czg.m1154constructorimpl(vj3Var.decodeInline(getDescriptor()).decodeShort());
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        m2403serializei8woANY(et4Var, ((czg) obj).m1204unboximpl());
    }

    /* JADX INFO: renamed from: serialize-i8woANY, reason: not valid java name */
    public void m2403serializei8woANY(@dza et4 et4Var, short s) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeInline(getDescriptor()).encodeShort(s);
    }
}
