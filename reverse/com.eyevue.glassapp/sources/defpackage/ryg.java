package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ryg implements tc8<iyg> {

    @dza
    public static final ryg a = new ryg();

    @dza
    public static final hhe b = mp7.InlinePrimitiveDescriptor("kotlin.ULong", qf1.serializer(n79.a));

    private ryg() {
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        return iyg.m2341boximpl(m4252deserializeI7RO_PI(vj3Var));
    }

    /* JADX INFO: renamed from: deserialize-I7RO_PI, reason: not valid java name */
    public long m4252deserializeI7RO_PI(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return iyg.m2347constructorimpl(vj3Var.decodeInline(getDescriptor()).decodeLong());
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        m4253serialize2TYgG_w(et4Var, ((iyg) obj).m2399unboximpl());
    }

    /* JADX INFO: renamed from: serialize-2TYgG_w, reason: not valid java name */
    public void m4253serialize2TYgG_w(@dza et4 et4Var, long j) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeInline(getDescriptor()).encodeLong(j);
    }
}
