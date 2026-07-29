package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class hyg implements tc8<qxg> {

    @dza
    public static final hyg a = new hyg();

    @dza
    public static final hhe b = mp7.InlinePrimitiveDescriptor("kotlin.UInt", qf1.serializer(lt7.a));

    private hyg() {
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        return qxg.m4023boximpl(m2242deserializeOGnWXxg(vj3Var));
    }

    /* JADX INFO: renamed from: deserialize-OGnWXxg, reason: not valid java name */
    public int m2242deserializeOGnWXxg(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return qxg.m4029constructorimpl(vj3Var.decodeInline(getDescriptor()).decodeInt());
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        m2243serializeQn1smSk(et4Var, ((qxg) obj).m4081unboximpl());
    }

    /* JADX INFO: renamed from: serialize-Qn1smSk, reason: not valid java name */
    public void m2243serializeQn1smSk(@dza et4 et4Var, int i) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeInline(getDescriptor()).encodeInt(i);
    }
}
