package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ml4 implements tc8<dl4> {

    @dza
    public static final ml4 a = new ml4();

    @dza
    public static final hhe b = new ttc("kotlin.time.Duration", ptc.i.a);

    private ml4() {
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        return dl4.m1357boximpl(m3293deserialize5sfh64U(vj3Var));
    }

    /* JADX INFO: renamed from: deserialize-5sfh64U, reason: not valid java name */
    public long m3293deserialize5sfh64U(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return dl4.b.m1452parseIsoStringUwyO8pc(vj3Var.decodeString());
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        m3294serializeHG0u8IE(et4Var, ((dl4) obj).m1405unboximpl());
    }

    /* JADX INFO: renamed from: serialize-HG0u8IE, reason: not valid java name */
    public void m3294serializeHG0u8IE(@dza et4 et4Var, long j) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeString(dl4.m1397toIsoStringimpl(j));
    }
}
